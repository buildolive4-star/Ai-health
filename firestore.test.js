const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_123";
const BOB_UID = "bob_456";

const [emulatorHost, emulatorPortStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Unauthenticated user: cannot read or write any user profile or subcollections", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  const past = new Date(Date.now() - 2000);

  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).collection("tasks").get());
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Alex",
      onboardingCompleted: true,
      aiPersonalizationConsent: true,
      createdAt: past,
      updatedAt: past,
    })
  );
});

test("Authenticated owner: valid profile create and partial update succeed, shadow fields & immutable fields rejected", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const created = new Date(Date.now() - 10000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Alex Rivera",
      email: "alex@example.com",
      ageGroup: "25-34",
      preferredLanguage: "English",
      dailyRoutine: "Structured Morning",
      activityLevel: "Moderate",
      sleepSchedule: "11:00 PM - 6:45 AM",
      goals: ["Fitness", "Wellness", "Productivity"],
      foodPreferences: ["Mediterranean", "High Protein"],
      exercisePreferences: ["Walking", "Strength", "Mobility"],
      learningStyle: "Visual & Interactive",
      interests: ["Neuroscience", "Longevity"],
      aiProfileSummary: "Balanced achiever prioritizing morning focus and restorative sleep.",
      aiPersonalizationConsent: true,
      onboardingCompleted: true,
      darkModeEnabled: true,
      notificationsEnabled: true,
      waterTargetMl: 2500,
      waterIntakeMl: 1250,
      createdAt: created,
      updatedAt: created,
    })
  );

  // Partial update on allowed mutable fields
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      waterIntakeMl: 1500,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject ghost field injection
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      isAdmin: true,
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Reject createdAt mutation
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      createdAt: new Date(Date.now() - 500),
      updatedAt: new Date(Date.now() - 500),
    })
  );
});

test("Cross-user isolation: Bob cannot read, write, or list Alice's profile or subcollections", async () => {
  await testEnv.withSecurityRulesDisabled(async (context) => {
    const past = new Date(Date.now() - 10000);
    await context.firestore().collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Alex",
      onboardingCompleted: true,
      aiPersonalizationConsent: true,
      createdAt: past,
      updatedAt: past,
    });
    await context.firestore().collection("users").doc(ALICE_UID).collection("tasks").doc("t1").set({
      userId: ALICE_UID,
      title: "Morning Walk",
      timeSlot: "07:30 AM",
      period: "Morning",
      category: "Movement",
      completed: false,
      durationMin: 20,
      createdAt: past,
      updatedAt: past,
    });
  });

  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  await assertFails(bobDb.collection("users").doc(ALICE_UID).get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("tasks").get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("tasks").doc("t1").update({
    completed: true,
    updatedAt: new Date(Date.now() - 1000),
  }));
});

test("Authenticated owner: subcollection tasks, mood_logs, activity_logs, and chat_messages CRUD works & rejects invalid payloads", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const past = new Date(Date.now() - 5000);

  // Task create + update + list
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("tasks").doc("task_1").set({
      userId: ALICE_UID,
      title: "Deep Focus Sprint",
      timeSlot: "09:00 AM",
      period: "Morning",
      category: "Productivity",
      completed: false,
      durationMin: 45,
      createdAt: past,
      updatedAt: past,
    })
  );
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("tasks").doc("task_1").update({
      completed: true,
      updatedAt: new Date(Date.now() - 1000),
    })
  );
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).collection("tasks").get());

  // Reject @DocumentId `id` leaked into task payload
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("tasks").doc("task_2").set({
      id: "task_2",
      userId: ALICE_UID,
      title: "Bad Task",
      timeSlot: "10:00 AM",
      period: "Morning",
      category: "Learning",
      completed: false,
      durationMin: 30,
      createdAt: past,
      updatedAt: past,
    })
  );

  // Mood log create + list
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("mood_logs").doc("mood_1").set({
      userId: ALICE_UID,
      mood: "Focused",
      stressLevel: 3,
      energyLevel: 8,
      journalNote: "Clear morning energy after 7h45m sleep.",
      dateLabel: "Nov 30",
      createdAt: past,
      updatedAt: past,
    })
  );
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).collection("mood_logs").get());

  // Activity log create + update + list
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("activity_logs").doc("act_1").set({
      userId: ALICE_UID,
      title: "Zone 2 Brisk Walk",
      category: "Walking",
      durationMin: 25,
      difficulty: "Moderate",
      completed: true,
      createdAt: past,
      updatedAt: past,
    })
  );
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).collection("activity_logs").get());

  // Chat message create + list (immutable)
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("chat_messages").doc("msg_1").set({
      userId: ALICE_UID,
      sender: "user",
      text: "Analyze my lifestyle.",
      createdAt: past,
      updatedAt: past,
    })
  );
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).collection("chat_messages").get());
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("chat_messages").doc("msg_1").update({
      text: "Edited",
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Future timestamp rejected
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("tasks").doc("task_future").set({
      userId: ALICE_UID,
      title: "Future Task",
      timeSlot: "11:00 AM",
      period: "Morning",
      category: "Learning",
      completed: false,
      durationMin: 30,
      createdAt: new Date(Date.now() + 60000),
      updatedAt: new Date(Date.now() + 60000),
    })
  );
});
