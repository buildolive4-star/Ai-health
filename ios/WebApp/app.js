(function () {
  const STORAGE_KEY = 'personal_ai_ios_state_v1';

  function defaultState() {
    return {
      tab: 'home',
      subScreen: null,
      insightCategory: 'personality',
      profile: {
        name: 'Alex Rivera',
        email: 'alex.rivera@personalai.app',
        ageGroup: '25-34',
        language: 'English',
        routine: 'Structured Morning Focus',
        activityLevel: 'Moderate (3-4x/wk)',
        sleepSchedule: '11:00 PM - 6:45 AM',
        goals: ['Fitness', 'Wellness', 'Productivity', 'Learning'],
        foodPrefs: ['Mediterranean', 'High Protein'],
        exercisePrefs: ['Walking', 'Strength', 'Mobility'],
        learningStyle: 'Visual & Interactive',
        aiSummary: 'Structured morning achiever balancing cognitive focus blocks with restorative movement, steady hydration, and consistent sleep.',
        darkMode: false,
        notifications: true,
        waterTargetMl: 2500,
        waterIntakeMl: 1750
      },
      tasks: [
        { id: 't1', title: 'Morning Activity: 20m Sunlight Walk', time: '07:30 AM', period: 'Morning', category: 'Movement', done: true, min: 20 },
        { id: 't2', title: 'Learning Session: Deep Focus Block', time: '10:00 AM', period: 'Morning', category: 'Learning', done: true, min: 30 },
        { id: 't3', title: 'Movement Break: Thoracic Mobility', time: '02:30 PM', period: 'Afternoon', category: 'Wellness', done: false, min: 15 },
        { id: 't4', title: 'Evening Reflection & Wind-Down', time: '09:15 PM', period: 'Evening', category: 'Mindfulness', done: false, min: 15 }
      ],
      moods: [
        { id: 'm1', mood: 'Focused', stress: 3, energy: 8, note: 'Steady morning energy after consistent sleep.', date: 'Today' },
        { id: 'm2', mood: 'Calm', stress: 4, energy: 7, note: 'Evening walk helped clear mental clutter.', date: 'Yesterday' }
      ],
      activities: [
        { id: 'a1', title: 'Zone 2 Sunlight Brisk Walk', category: 'Walking', min: 25, diff: 'Beginner' },
        { id: 'a2', title: 'Thoracic & Hip Mobility Flow', category: 'Mobility', min: 15, diff: 'Beginner' }
      ],
      messages: [
        {
          id: 'c1',
          sender: 'ai',
          text: 'Welcome back, Alex! I am your Personal AI Coach. Ask me to analyze your lifestyle, optimize your daily routine, explain personality trends, or plan sleep and nutrition.'
        }
      ],
      onboardingStep: 1
    };
  }

  function loadState() {
    try {
      const raw = window.localStorage.getItem(STORAGE_KEY);
      if (raw) {
        const parsed = JSON.parse(raw);
        return Object.assign(defaultState(), parsed);
      }
    } catch (_) {}
    return defaultState();
  }

  function saveState() {
    try {
      window.localStorage.setItem(STORAGE_KEY, JSON.stringify(state));
    } catch (_) {}
  }

  let state = loadState();
  const root = document.getElementById('screen-root');
  const modalRoot = document.getElementById('modal-root');
  const toastEl = document.getElementById('toast');
  let toastTimer = null;

  const EXERCISES = [
    { name: 'Zone 2 Sunlight Brisk Walk', cat: 'Walking', min: 25, diff: 'Beginner', desc: 'Aerobic foundation & circadian reset.' },
    { name: 'Core & Posture Sculpt', cat: 'Strength', min: 20, diff: 'Moderate', desc: 'Spinal stability & posterior chain endurance.' },
    { name: 'Thoracic & Hip Mobility Flow', cat: 'Mobility', min: 15, diff: 'Beginner', desc: 'Desk recovery & joint decompression.' },
    { name: 'HIIT Metabolic Spark', cat: 'Cardio', min: 18, diff: 'Advanced', desc: 'Short intervals for VO2 max boost.' }
  ];

  const MEALS = [
    { type: 'Breakfast', name: 'Greek Yogurt Berry Protein Bowl', kcal: 420, p: 32, c: 46, f: 11, alt: 'Chia oat bowl with almond butter' },
    { type: 'Lunch', name: 'Mediterranean Grilled Salmon Quinoa', kcal: 610, p: 44, c: 52, f: 22, alt: 'Herb tofu quinoa tahini bowl' },
    { type: 'Dinner', name: 'Lemon Herb Chicken & Roasted Greens', kcal: 540, p: 46, c: 34, f: 18, alt: 'Lentil spinach warm harvest skillet' },
    { type: 'Snack', name: 'Walnuts, Apple & Dark Cacao', kcal: 240, p: 8, c: 24, f: 14, alt: 'Roasted edamame & citrus' }
  ];

  const TRAITS = [
    { label: 'Focus', score: 88, summary: 'Strong deep-work discipline in morning blocks.' },
    { label: 'Adaptability', score: 82, summary: 'Recovers smoothly from schedule shifts.' },
    { label: 'Empathy', score: 85, summary: 'High emotional clarity & collaborative instinct.' },
    { label: 'Curiosity', score: 91, summary: 'Driven by visual learning & systems thinking.' },
    { label: 'Resilience', score: 79, summary: 'Maintains steady calm under moderate load.' }
  ];

  function esc(str) {
    return String(str).replace(/[&<>"']/g, (m) => ({ '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;', "'": '&#39;' }[m]));
  }

  function showToast(msg) {
    toastEl.textContent = msg;
    toastEl.classList.remove('hidden');
    clearTimeout(toastTimer);
    toastTimer = setTimeout(() => toastEl.classList.add('hidden'), 2200);
  }

  function computeWellnessScore() {
    const doneTasks = state.tasks.filter((t) => t.done).length;
    const taskScore = state.tasks.length ? (doneTasks / state.tasks.length) * 35 : 25;
    const waterScore = Math.min(1, state.profile.waterIntakeMl / state.profile.waterTargetMl) * 25;
    const energy = state.moods[0] ? state.moods[0].energy : 8;
    const moodScore = (energy / 10) * 20;
    const actScore = Math.min(20, state.activities.length * 8 + 4);
    return Math.round(Math.min(99, Math.max(58, taskScore + waterScore + moodScore + actScore)));
  }

  function applyTheme() {
    document.body.classList.toggle('dark', !!state.profile.darkMode);
    const meta = document.querySelector('meta[name="theme-color"]');
    if (meta) meta.setAttribute('content', state.profile.darkMode ? '#060B19' : '#2563EB');
  }

  function renderArcGauge(score) {
    const r = 46;
    const circ = 2 * Math.PI * r;
    const offset = circ * (1 - score / 100);
    return `
      <svg width="112" height="112" viewBox="0 0 112 112" aria-label="Wellness score ${score}">
        <defs>
          <linearGradient id="gaugeGrad" x1="0%" y1="0%" x2="100%" y2="100%">
            <stop offset="0%" stop-color="#2563EB"/>
            <stop offset="55%" stop-color="#06B6D4"/>
            <stop offset="100%" stop-color="#7C3AED"/>
          </linearGradient>
        </defs>
        <circle cx="56" cy="56" r="${r}" fill="none" stroke="var(--card-elev)" stroke-width="11"/>
        <circle cx="56" cy="56" r="${r}" fill="none" stroke="url(#gaugeGrad)" stroke-width="11"
          stroke-linecap="round" stroke-dasharray="${circ}" stroke-dashoffset="${offset}"
          transform="rotate(-90 56 56)"/>
        <text x="56" y="54" text-anchor="middle" font-size="25" font-weight="800" fill="var(--text)">${score}</text>
        <text x="56" y="70" text-anchor="middle" font-size="10" font-weight="700" fill="var(--text-sec)">AI INDEX</text>
      </svg>
    `;
  }

  function renderRadarSvg() {
    const cx = 130, cy = 118, maxR = 80;
    const pts = TRAITS.map((t, i) => {
      const angle = (-Math.PI / 2) + (i * 2 * Math.PI) / TRAITS.length;
      const r = (t.score / 100) * maxR;
      return {
        x: cx + r * Math.cos(angle),
        y: cy + r * Math.sin(angle),
        lx: cx + (maxR + 24) * Math.cos(angle),
        ly: cy + (maxR + 20) * Math.sin(angle),
        label: t.label
      };
    });
    const poly = pts.map((p) => `${p.x.toFixed(1)},${p.y.toFixed(1)}`).join(' ');
    const rings = [0.35, 0.68, 1].map((scale) => {
      const rp = TRAITS.map((_, i) => {
        const a = (-Math.PI / 2) + (i * 2 * Math.PI) / TRAITS.length;
        return `${(cx + maxR * scale * Math.cos(a)).toFixed(1)},${(cy + maxR * scale * Math.sin(a)).toFixed(1)}`;
      }).join(' ');
      return `<polygon points="${rp}" fill="none" stroke="var(--border)" stroke-width="1.2"/>`;
    }).join('');
    return `
      <svg class="svg-chart" viewBox="0 0 260 236">
        ${rings}
        <polygon points="${poly}" fill="rgba(37,99,235,0.22)" stroke="#2563EB" stroke-width="2.5"/>
        ${pts.map((p) => `<circle cx="${p.x.toFixed(1)}" cy="${p.y.toFixed(1)}" r="4.5" fill="#7C3AED"/>`).join('')}
        ${pts.map((p) => `<text x="${p.lx.toFixed(1)}" y="${p.ly.toFixed(1)}" text-anchor="middle" font-size="10.5" font-weight="700" fill="var(--text-sec)">${p.label}</text>`).join('')}
      </svg>
    `;
  }

  function renderWeeklyBarsSvg() {
    const days = ['Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat', 'Sun'];
    const vals = [74, 81, 78, 86, 84, 89, computeWellnessScore()];
    return `
      <svg class="svg-chart" viewBox="0 0 320 150">
        <defs>
          <linearGradient id="barG" x1="0%" y1="0%" x2="0%" y2="100%">
            <stop offset="0%" stop-color="#2563EB"/>
            <stop offset="100%" stop-color="#7C3AED"/>
          </linearGradient>
        </defs>
        ${vals.map((v, i) => {
          const x = 16 + i * 43;
          const h = Math.round((v / 100) * 96);
          const y = 114 - h;
          return `
            <rect x="${x}" y="18" width="24" height="96" rx="8" fill="var(--card-elev)"/>
            <rect x="${x}" y="${y}" width="24" height="${h}" rx="8" fill="url(#barG)"/>
            <text x="${x + 12}" y="${y - 4}" text-anchor="middle" font-size="9.5" font-weight="700" fill="var(--text-sec)">${v}</text>
            <text x="${x + 12}" y="134" text-anchor="middle" font-size="10" font-weight="700" fill="var(--text-muted)">${days[i]}</text>
          `;
        }).join('')}
      </svg>
    `;
  }

  function renderHome() {
    const score = computeWellnessScore();
    const firstName = state.profile.name.split(' ')[0] || 'Alex';
    const initials = state.profile.name.split(' ').map((w) => w[0]).join('').slice(0, 2).toUpperCase();
    const doneCount = state.tasks.filter((t) => t.done).length;
    const waterPct = Math.min(100, Math.round((state.profile.waterIntakeMl / state.profile.waterTargetMl) * 100));

    return `
      <div class="top-bar">
        <div>
          <div class="greeting-sub">Personal AI Intelligence</div>
          <h1 class="greeting-title">Good Morning, ${esc(firstName)}</h1>
        </div>
        <div style="display:flex;gap:8px;">
          <button class="icon-pill" data-action="notify" aria-label="Notifications">🔔</button>
          <button class="avatar-pill" data-goto-tab="profile" aria-label="Profile">${esc(initials)}</button>
        </div>
      </div>

      <section class="card-3d hero-card">
        <div class="hero-row">
          <div class="orb-stage compact">
            <div class="orb-ring outer" style="border-color:rgba(255,255,255,0.55)"></div>
            <div class="orb-ring inner" style="border-color:rgba(103,232,249,0.8) transparent rgba(255,255,255,0.5) transparent"></div>
            <div class="orb-core"></div>
          </div>
          <div style="flex:1;">
            <span class="status-badge"><span class="status-dot"></span> AI Status: Ready</span>
            <h2 style="margin:8px 0 4px;font-size:19px;font-weight:800;">Your Personal AI Coach</h2>
            <p style="margin:0;font-size:12.5px;opacity:0.9;line-height:1.4;">Daily vitality is trending +7% higher with your consistent morning routine.</p>
          </div>
        </div>
        <button class="btn-hero" data-goto-tab="coach">✨ Ask Anything to Personal AI</button>
      </section>

      <section class="card-3d" style="display:flex;align-items:center;gap:14px;">
        ${renderArcGauge(score)}
        <div style="flex:1;">
          <div class="metric-label">Overall Wellness Overview</div>
          <div style="font-size:18px;font-weight:800;margin:4px 0;">Optimal Momentum</div>
          <div class="metric-sub" style="line-height:1.45;">
            ${doneCount}/${state.tasks.length} routines done • ${waterPct}% hydration • Mood: ${esc(state.moods[0]?.mood || 'Focused')}
          </div>
          <div style="display:flex;gap:8px;margin-top:10px;">
            <button class="btn-soft" data-action="add-water">+250ml Water</button>
            <button class="btn-soft" data-open-sub="predictions">AI Forecast</button>
          </div>
        </div>
      </section>

      <div class="grid-2">
        <div class="card-3d clickable" data-open-sub="health">
          <div class="metric-label">❤️ Health Score</div>
          <div class="metric-value" style="color:var(--blue)">${score}%</div>
          <div class="metric-sub">HRV balanced • Low strain</div>
        </div>
        <div class="card-3d clickable" data-open-sub="sleep">
          <div class="metric-label">🌙 Sleep Quality</div>
          <div class="metric-value" style="color:var(--violet)">7h 45m</div>
          <div class="metric-sub">91% efficiency • Deep +14%</div>
        </div>
        <div class="card-3d clickable" data-open-sub="fitness">
          <div class="metric-label">⚡ Activity</div>
          <div class="metric-value" style="color:var(--emerald)">${state.activities.reduce((s, a) => s + a.min, 0)}m</div>
          <div class="metric-sub">${state.activities.length} sessions logged</div>
        </div>
        <div class="card-3d clickable" data-open-sub="personality">
          <div class="metric-label">🧠 Personality</div>
          <div class="metric-value" style="color:var(--cyan)">91%</div>
          <div class="metric-sub">Curious Visionary</div>
        </div>
      </div>

      <div class="section-head">
        <h3 class="section-title">Today's AI Plan</h3>
        <button class="section-link" data-open-sub="routine">Manage All →</button>
      </div>
      <div style="display:flex;flex-direction:column;gap:8px;">
        ${state.tasks.slice(0, 4).map((t) => `
          <div class="task-item">
            <button class="task-check ${t.done ? 'done' : ''}" data-toggle-task="${esc(t.id)}" aria-label="Toggle task">${t.done ? '✓' : ''}</button>
            <div class="task-info">
              <div class="task-title ${t.done ? 'done' : ''}">${esc(t.title)}</div>
              <div class="task-meta">${esc(t.time)} • ${esc(t.period)} • ${t.min} min</div>
            </div>
          </div>
        `).join('')}
      </div>

      <div class="section-head">
        <h3 class="section-title">All Intelligence Centers</h3>
      </div>
      <div class="grid-3">
        ${[
          ['ai_profile', '🧬', 'AI Profile'],
          ['personality', '🧠', 'Personality'],
          ['health', '❤️', 'Health'],
          ['fitness', '🏋️', 'Fitness'],
          ['nutrition', '🥗', 'Nutrition'],
          ['sleep', '🌙', 'Sleep'],
          ['mental', '🧘', 'Mental'],
          ['routine', '📅', 'Life Coach'],
          ['predictions', '🔮', 'Predictions']
        ].map(([id, icon, label]) => `
          <button class="module-tile" data-open-sub="${id}">
            <span class="module-icon">${icon}</span>
            <span style="font-size:12.5px;font-weight:800;">${label}</span>
          </button>
        `).join('')}
      </div>
    `;
  }

  function renderInsightsHub() {
    const cats = [
      ['personality', 'Personality'],
      ['health', 'Health'],
      ['fitness', 'Fitness'],
      ['nutrition', 'Nutrition'],
      ['sleep', 'Sleep'],
      ['mental', 'Mental'],
      ['predictions', 'Predictions'],
      ['routine', 'Life Coach']
    ];
    return `
      <div class="top-bar">
        <div>
          <div class="greeting-sub">Deep Intelligence</div>
          <h1 class="greeting-title">AI Insights Hub</h1>
        </div>
      </div>
      <div class="chip-scroll">
        ${cats.map(([id, label]) => `
          <button class="pill-chip ${state.insightCategory === id ? 'active' : ''}" data-insight-cat="${id}">${label}</button>
        `).join('')}
      </div>
      ${renderSubModuleBody(state.insightCategory)}
    `;
  }

  function renderSubModuleScreen(id) {
    const titles = {
      ai_profile: 'My AI Profile',
      personality: 'Personality Analysis',
      health: 'Health Intelligence',
      fitness: 'Fitness Center',
      nutrition: 'Nutrition Center',
      sleep: 'Sleep Intelligence',
      mental: 'Mental Wellness',
      routine: 'Daily Life Coach',
      predictions: 'AI Predictions'
    };
    return `
      <div class="back-row">
        <button class="icon-pill" data-close-sub="1" aria-label="Back">←</button>
        <div>
          <div class="greeting-sub">Personal AI Module</div>
          <h1 class="greeting-title" style="font-size:21px;">${titles[id] || 'Module'}</h1>
        </div>
      </div>
      ${renderSubModuleBody(id)}
    `;
  }

  function renderSubModuleBody(id) {
    if (id === 'ai_profile') {
      return `
        <section class="card-3d hero-card">
          <div class="status-badge">Personal Intelligence Synthesis</div>
          <h3 style="margin:10px 0 6px;">${esc(state.profile.name)}</h3>
          <p style="margin:0;font-size:13.5px;line-height:1.5;opacity:0.95;">${esc(state.profile.aiSummary)}</p>
        </section>
        <section class="card-3d">
          <div class="metric-label">Core Goals</div>
          <div style="display:flex;flex-wrap:wrap;gap:8px;margin-top:10px;">
            ${state.profile.goals.map((g) => `<span class="pill-chip active">${esc(g)}</span>`).join('')}
          </div>
          <div class="metric-label" style="margin-top:14px;">Routine Blueprint</div>
          <div style="font-size:14px;font-weight:700;margin-top:4px;">${esc(state.profile.routine)} • ${esc(state.profile.sleepSchedule)}</div>
          <div class="metric-label" style="margin-top:14px;">Learning Style</div>
          <div style="font-size:14px;font-weight:700;margin-top:4px;">${esc(state.profile.learningStyle)}</div>
        </section>
      `;
    }

    if (id === 'personality') {
      return `
        <section class="card-3d">
          <div class="metric-label">Cognitive Archetype</div>
          <div style="font-size:19px;font-weight:800;margin:4px 0 8px;">Analytical Visionary Builder</div>
          ${renderRadarSvg()}
        </section>
        <section class="card-3d" style="display:flex;flex-direction:column;gap:12px;">
          ${TRAITS.map((t) => `
            <div>
              <div style="display:flex;justify-content:space-between;font-size:13px;font-weight:700;margin-bottom:4px;">
                <span>${t.label}</span><span style="color:var(--blue)">${t.score}%</span>
              </div>
              <div class="progress-track"><div class="progress-fill" style="width:${t.score}%"></div></div>
              <div class="metric-sub" style="margin-top:4px;">${t.summary}</div>
            </div>
          `).join('')}
        </section>
      `;
    }

    if (id === 'health') {
      const score = computeWellnessScore();
      return `
        <section class="card-3d" style="display:flex;align-items:center;gap:14px;">
          ${renderArcGauge(score)}
          <div>
            <div class="metric-label">Vitality Readiness</div>
            <div style="font-size:19px;font-weight:800;margin:4px 0;">High Recovery State</div>
            <div class="metric-sub">Morning sunlight + hydration boosted baseline alertness.</div>
          </div>
        </section>
        <div class="grid-2">
          <div class="card-3d"><div class="metric-label">Resting HR</div><div class="metric-value">58 bpm</div><div class="metric-sub">Optimal athletic zone</div></div>
          <div class="card-3d"><div class="metric-label">HRV Balance</div><div class="metric-value">68 ms</div><div class="metric-sub">+6 ms vs last week</div></div>
          <div class="card-3d"><div class="metric-label">Hydration</div><div class="metric-value">${state.profile.waterIntakeMl}ml</div><div class="metric-sub">Goal: ${state.profile.waterTargetMl}ml</div></div>
          <div class="card-3d"><div class="metric-label">Stress Load</div><div class="metric-value">${state.moods[0]?.stress || 3}/10</div><div class="metric-sub">Calm autonomic tone</div></div>
        </div>
      `;
    }

    if (id === 'fitness') {
      return `
        <section class="card-3d">
          <div class="metric-label">Active Movement Today</div>
          <div class="metric-value" style="color:var(--emerald)">${state.activities.reduce((s, a) => s + a.min, 0)} min</div>
          <div class="metric-sub">${state.activities.length} workouts logged • Preference: ${esc(state.profile.exercisePreferences ? state.profile.exercisePreferences.join(', ') : state.profile.exercisePrefs.join(', '))}</div>
        </section>
        ${EXERCISES.map((ex, idx) => `
          <section class="card-3d" style="display:flex;align-items:center;justify-content:space-between;gap:12px;">
            <div>
              <div style="font-size:15px;font-weight:800;">${esc(ex.name)}</div>
              <div class="metric-sub" style="margin:3px 0;">${esc(ex.cat)} • ${ex.min} min • ${esc(ex.diff)}</div>
              <div class="metric-sub">${esc(ex.desc)}</div>
            </div>
            <button class="btn-soft" data-log-ex="${idx}">Log ✓</button>
          </section>
        `).join('')}
      `;
    }

    if (id === 'nutrition') {
      const pct = Math.min(100, Math.round((state.profile.waterIntakeMl / state.profile.waterTargetMl) * 100));
      return `
        <section class="card-3d">
          <div style="display:flex;justify-content:space-between;align-items:center;">
            <div>
              <div class="metric-label">💧 Hydration Tracker</div>
              <div class="metric-value" style="color:var(--cyan)">${state.profile.waterIntakeMl} / ${state.profile.waterTargetMl} ml</div>
            </div>
            <button class="btn-soft" data-action="add-water">+250 ml</button>
          </div>
          <div class="progress-track" style="margin-top:8px;"><div class="progress-fill" style="width:${pct}%"></div></div>
        </section>
        ${MEALS.map((m) => `
          <section class="card-3d">
            <div style="display:flex;justify-content:space-between;align-items:center;">
              <span class="pill-chip active">${m.type}</span>
              <span style="font-size:13px;font-weight:800;color:var(--blue)">${m.kcal} kcal</span>
            </div>
            <div style="font-size:15px;font-weight:800;margin:8px 0 4px;">${m.name}</div>
            <div class="metric-sub">Protein ${m.p}g • Carbs ${m.c}g • Fat ${m.f}g</div>
            <div class="metric-sub" style="margin-top:4px;color:var(--emerald)">Alt: ${m.alt}</div>
          </section>
        `).join('')}
      `;
    }

    if (id === 'sleep') {
      return `
        <section class="card-3d hero-card">
          <div class="status-badge">Sleep Schedule: ${esc(state.profile.sleepSchedule)}</div>
          <div style="font-size:30px;font-weight:800;margin:10px 0 2px;">7h 45m</div>
          <div style="font-size:13px;opacity:0.92;">91% Sleep Efficiency • Optimal circadian rhythm</div>
        </section>
        <section class="card-3d" style="display:flex;flex-direction:column;gap:11px;">
          ${[['Deep Sleep', 24, '1h 52m'], ['REM Sleep', 26, '2h 01m'], ['Light Sleep', 44, '3h 24m'], ['Awake', 6, '28m']].map(([l, p, d]) => `
            <div>
              <div style="display:flex;justify-content:space-between;font-size:13px;font-weight:700;margin-bottom:4px;">
                <span>${l}</span><span>${d} (${p}%)</span>
              </div>
              <div class="progress-track"><div class="progress-fill" style="width:${p}%"></div></div>
            </div>
          `).join('')}
        </section>
      `;
    }

    if (id === 'mental') {
      return `
        <section class="card-3d">
          <div class="metric-label">Quick Mood Check-In</div>
          <div style="display:flex;flex-wrap:wrap;gap:8px;margin:10px 0 12px;">
            ${['Focused', 'Calm', 'Energized', 'Reflective', 'Stressed'].map((m) => `
              <button class="pill-chip" data-log-mood="${m}">${m}</button>
            `).join('')}
          </div>
          <div style="display:flex;gap:8px;">
            <input id="mood-note-input" class="text-input" placeholder="Add a short reflection note..." />
            <button class="btn-soft" data-action="save-mood-note">Save</button>
          </div>
        </section>
        ${state.moods.map((m) => `
          <section class="card-3d">
            <div style="display:flex;justify-content:space-between;font-size:14px;font-weight:800;">
              <span>${esc(m.mood)}</span>
              <span class="metric-sub">${esc(m.date)}</span>
            </div>
            <div class="metric-sub" style="margin:4px 0;">Energy ${m.energy}/10 • Stress ${m.stress}/10</div>
            <div style="font-size:13px;color:var(--text-sec);">${esc(m.note)}</div>
          </section>
        `).join('')}
      `;
    }

    if (id === 'routine') {
      return `
        <section class="card-3d">
          <div class="metric-label">Add New Daily Routine</div>
          <div style="display:flex;gap:8px;margin-top:8px;">
            <input id="new-task-input" class="text-input" placeholder="e.g., 15m Breathwork Reset" />
            <button class="btn-soft" data-action="add-task">Add</button>
          </div>
        </section>
        <div style="display:flex;flex-direction:column;gap:8px;">
          ${state.tasks.map((t) => `
            <div class="task-item">
              <button class="task-check ${t.done ? 'done' : ''}" data-toggle-task="${esc(t.id)}">${t.done ? '✓' : ''}</button>
              <div class="task-info">
                <div class="task-title ${t.done ? 'done' : ''}">${esc(t.title)}</div>
                <div class="task-meta">${esc(t.time)} • ${esc(t.period)} • ${t.min}m</div>
              </div>
              <button class="btn-soft" style="min-height:34px;padding:4px 10px;color:var(--rose);" data-del-task="${esc(t.id)}">✕</button>
            </div>
          `).join('')}
        </div>
      `;
    }

    // predictions
    return `
      <section class="card-3d hero-card">
        <div class="status-badge">🔮 7-Day Personal AI Forecast</div>
        <h3 style="margin:10px 0 6px;">Projected Energy Peak: +12%</h3>
        <p style="margin:0;font-size:13px;line-height:1.45;opacity:0.94;">
          Maintaining your 11:00 PM bedtime and 2.5L hydration predicts your strongest deep-focus window between 9:00 AM and 11:45 AM all week.
        </p>
      </section>
      <section class="card-3d">
        <div class="metric-label">Burnout Risk Index</div>
        <div class="metric-value" style="color:var(--emerald)">Low (18%)</div>
        <div class="metric-sub">Afternoon mobility breaks are effectively lowering cortisol buildup.</div>
      </section>
      <section class="card-3d">
        <div class="metric-label">Next Best AI Action</div>
        <div style="font-size:15px;font-weight:800;margin:4px 0;">Shift Caffeine Cutoff to 2:00 PM</div>
        <div class="metric-sub">Predicted to add +19 minutes of restorative Deep Sleep tonight.</div>
      </section>
    `;
  }

  function renderCoach() {
    const prompts = [
      'Analyze my day',
      'Optimize my sleep',
      'Suggest a quick workout',
      'Meal plan advice'
    ];
    return `
      <div class="top-bar">
        <div>
          <div class="greeting-sub">Interactive Assistant</div>
          <h1 class="greeting-title">Personal AI Coach</h1>
        </div>
        <div class="orb-stage compact" style="width:46px;height:46px;">
          <div class="orb-ring outer"></div>
          <div class="orb-core" style="width:26px;height:26px;"></div>
        </div>
      </div>

      <div class="chip-scroll">
        ${prompts.map((p) => `<button class="pill-chip" data-quick-chat="${esc(p)}">✨ ${esc(p)}</button>`).join('')}
      </div>

      <div class="chat-wrap">
        ${state.messages.map((m) => `
          <div class="chat-bubble ${m.sender === 'user' ? 'user' : 'ai'}">${esc(m.text)}</div>
        `).join('')}
      </div>

      <form id="chat-form" class="chat-composer">
        <input id="chat-input" class="text-input" placeholder="Ask your Personal AI Coach..." autocomplete="off" />
        <button type="submit" class="btn-primary" style="width:auto;padding:0 18px;">Send</button>
      </form>
    `;
  }

  function renderProgress() {
    const score = computeWellnessScore();
    const doneTasks = state.tasks.filter((t) => t.done).length;
    return `
      <div class="top-bar">
        <div>
          <div class="greeting-sub">Weekly & Monthly Reports</div>
          <h1 class="greeting-title">Progress Analytics</h1>
        </div>
      </div>

      <section class="card-3d">
        <div style="display:flex;justify-content:space-between;align-items:center;margin-bottom:8px;">
          <div>
            <div class="metric-label">7-Day Vitality Trend</div>
            <div style="font-size:19px;font-weight:800;">Avg ${Math.round((score + 82) / 2)} / 100</div>
          </div>
          <span class="pill-chip active">+7.4% ↑</span>
        </div>
        ${renderWeeklyBarsSvg()}
      </section>

      <div class="grid-2">
        <div class="card-3d">
          <div class="metric-label">🔥 Active Streak</div>
          <div class="metric-value" style="color:var(--amber)">12 Days</div>
          <div class="metric-sub">Personal best: 19 days</div>
        </div>
        <div class="card-3d">
          <div class="metric-label">✅ Routine Rate</div>
          <div class="metric-value" style="color:var(--emerald)">${state.tasks.length ? Math.round((doneTasks / state.tasks.length) * 100) : 0}%</div>
          <div class="metric-sub">${doneTasks} of ${state.tasks.length} today</div>
        </div>
      </div>

      <section class="card-3d">
        <div class="metric-label">Monthly Intelligence Summary</div>
        <p style="margin:8px 0 0;font-size:13.5px;line-height:1.5;color:var(--text-sec);">
          Your sleep regularity improved by 14% and morning deep-work completion hit 89%. Keep stacking 15-minute afternoon mobility sessions to sustain peak cognitive clarity.
        </p>
      </section>
    `;
  }

  function renderProfile() {
    const initials = state.profile.name.split(' ').map((w) => w[0]).join('').slice(0, 2).toUpperCase();
    return `
      <div class="top-bar">
        <div>
          <div class="greeting-sub">Personalization & Controls</div>
          <h1 class="greeting-title">Profile & Settings</h1>
        </div>
      </div>

      <section class="card-3d" style="display:flex;align-items:center;gap:14px;">
        <div class="avatar-pill" style="width:58px;height:58px;font-size:20px;">${esc(initials)}</div>
        <div style="flex:1;">
          <div style="font-size:18px;font-weight:800;">${esc(state.profile.name)}</div>
          <div class="metric-sub">${esc(state.profile.email)}</div>
          <div class="metric-sub" style="margin-top:3px;color:var(--blue)">${esc(state.profile.ageGroup)} • ${esc(state.profile.language)}</div>
        </div>
      </section>

      <section class="card-3d">
        <div class="setting-row">
          <div>
            <div style="font-size:14px;font-weight:700;">Dark Navy Theme</div>
            <div class="metric-sub">Default is Luminous 3D Light Mode</div>
          </div>
          <button class="switch ${state.profile.darkMode ? 'on' : ''}" data-action="toggle-dark" aria-label="Toggle Dark Mode"></button>
        </div>
        <div class="setting-row">
          <div>
            <div style="font-size:14px;font-weight:700;">Smart AI Reminders</div>
            <div class="metric-sub">Hydration, focus & sleep nudges</div>
          </div>
          <button class="switch ${state.profile.notifications ? 'on' : ''}" data-action="toggle-notif" aria-label="Toggle Notifications"></button>
        </div>
        <div class="setting-row">
          <div>
            <div style="font-size:14px;font-weight:700;">5-Step AI Onboarding</div>
            <div class="metric-sub">Customize goals, lifestyle & routine</div>
          </div>
          <button class="btn-soft" data-action="open-onboarding">Launch</button>
        </div>
        <div class="setting-row">
          <div>
            <div style="font-size:14px;font-weight:700;">Account Sign-In Preview</div>
            <div class="metric-sub">Switch profile name or email</div>
          </div>
          <button class="btn-soft" data-action="open-login">Open</button>
        </div>
        <div class="setting-row">
          <div>
            <div style="font-size:14px;font-weight:700;">Reset Default Profile</div>
            <div class="metric-sub">Restore starter Personal AI data</div>
          </div>
          <button class="btn-soft" style="color:var(--rose);" data-action="reset-data">Reset</button>
        </div>
      </section>

      <section class="card-3d">
        <div class="metric-label">📱 iPhone Home Screen Tip</div>
        <p style="margin:6px 0 0;font-size:13px;line-height:1.45;color:var(--text-sec);">
          Running in Safari on iPhone? Tap the <strong>Share</strong> icon and choose <strong>Add to Home Screen</strong> for a full-screen offline iOS app experience.
        </p>
      </section>
    `;
  }

  function generateCoachReply(userText) {
    const q = userText.toLowerCase();
    const score = computeWellnessScore();
    const remaining = state.tasks.filter((t) => !t.done);
    const waterLeft = Math.max(0, state.profile.waterTargetMl - state.profile.waterIntakeMl);

    if (q.includes('sleep') || q.includes('tired') || q.includes('night')) {
      return `Your current sleep window (${state.profile.sleepSchedule}) shows 91% efficiency. For tonight, dim bright screens by 10:15 PM and finish your last glass of water 60 minutes before bed to boost Deep Sleep.`;
    }
    if (q.includes('workout') || q.includes('fitness') || q.includes('exercise')) {
      return `Based on your ${state.profile.activityLevel} profile, I recommend a 15-minute Thoracic & Hip Mobility Flow or a 25-minute Zone 2 Sunlight Walk today. Tap Insights → Fitness to log it directly!`;
    }
    if (q.includes('meal') || q.includes('food') || q.includes('nutrition') || q.includes('water')) {
      return `You still have ${waterLeft} ml left toward your ${state.profile.waterTargetMl} ml hydration target. Pair your next meal with high-protein Mediterranean options like Grilled Salmon Quinoa for steady afternoon focus.`;
    }
    if (q.includes('day') || q.includes('analyze') || q.includes('plan') || q.includes('routine')) {
      return `Your AI Vitality Index is ${score}/100 right now. You have ${remaining.length} routine item(s) remaining today${remaining[0] ? ` — next up: "${remaining[0].title}" at ${remaining[0].time}` : ' — all done!'}.`;
    }
    return `Got it, ${state.profile.name.split(' ')[0]}! With your ${score}/100 Vitality Index and ${state.moods[0]?.mood || 'Focused'} mood, focus on small high-leverage wins: drink ${Math.min(250, waterLeft || 250)}ml of water and complete one focused 20-minute block next.`;
  }

  function openOnboardingModal() {
    const step = state.onboardingStep || 1;
    let body = '';
    if (step === 1) {
      body = `
        <h3>Step 1/5: Basic Profile</h3>
        <label class="metric-label">Your Name</label>
        <input id="ob-name" class="text-input" value="${esc(state.profile.name)}" style="margin:6px 0 12px;" />
        <label class="metric-label">Preferred Language</label>
        <select id="ob-lang" class="select-input" style="margin:6px 0 14px;">
          ${['English', 'Hindi', 'Hinglish', 'Spanish'].map((l) => `<option ${state.profile.language === l ? 'selected' : ''}>${l}</option>`).join('')}
        </select>
      `;
    } else if (step === 2) {
      body = `
        <h3>Step 2/5: Lifestyle Rhythm</h3>
        <label class="metric-label">Daily Routine</label>
        <input id="ob-routine" class="text-input" value="${esc(state.profile.routine)}" style="margin:6px 0 12px;" />
        <label class="metric-label">Sleep Schedule</label>
        <input id="ob-sleep" class="text-input" value="${esc(state.profile.sleepSchedule)}" style="margin:6px 0 14px;" />
      `;
    } else if (step === 3) {
      body = `
        <h3>Step 3/5: Personal Goals</h3>
        <div style="display:flex;flex-wrap:wrap;gap:8px;margin:10px 0 14px;">
          ${['Fitness', 'Wellness', 'Learning', 'Productivity', 'Self Improvement'].map((g) => `
            <button type="button" class="pill-chip ${state.profile.goals.includes(g) ? 'active' : ''}" data-ob-goal="${g}">${g}</button>
          `).join('')}
        </div>
      `;
    } else if (step === 4) {
      body = `
        <h3>Step 4/5: Preferences</h3>
        <label class="metric-label">Learning Style</label>
        <input id="ob-learn" class="text-input" value="${esc(state.profile.learningStyle)}" style="margin:6px 0 14px;" />
      `;
    } else {
      body = `
        <h3>Step 5/5: AI Personalization Ready</h3>
        <p style="font-size:13.5px;line-height:1.5;color:var(--text-sec);">
          Your Personal AI stores your profile privately on this device to adapt daily routines, wellness analytics, and coach insights.
        </p>
      `;
    }

    modalRoot.innerHTML = `
      <div class="modal-sheet">
        <div style="display:flex;justify-content:space-between;align-items:center;margin-bottom:10px;">
          <span class="pill-chip active">AI Onboarding ${step}/5</span>
          <button class="btn-soft" data-close-modal="1">Close</button>
        </div>
        <div class="progress-track" style="margin-bottom:14px;"><div class="progress-fill" style="width:${step * 20}%"></div></div>
        ${body}
        <div style="display:flex;gap:10px;margin-top:10px;">
          ${step > 1 ? `<button class="btn-soft" style="flex:1;" data-ob-prev="1">Back</button>` : ''}
          <button class="btn-primary" style="flex:2;" data-ob-next="1">${step < 5 ? 'Continue →' : 'Finish Setup ✓'}</button>
        </div>
      </div>
    `;
    modalRoot.classList.remove('hidden');
  }

  function openLoginModal() {
    modalRoot.innerHTML = `
      <div class="modal-sheet">
        <div style="display:flex;justify-content:space-between;align-items:center;margin-bottom:12px;">
          <h3 style="margin:0;">Welcome Back</h3>
          <button class="btn-soft" data-close-modal="1">Close</button>
        </div>
        <label class="metric-label">Display Name</label>
        <input id="login-name" class="text-input" value="${esc(state.profile.name)}" style="margin:6px 0 10px;" />
        <label class="metric-label">Email or Mobile</label>
        <input id="login-email" class="text-input" value="${esc(state.profile.email)}" style="margin:6px 0 14px;" />
        <button class="btn-primary" data-action="save-login">Continue to Personal AI</button>
      </div>
    `;
    modalRoot.classList.remove('hidden');
  }

  function render() {
    applyTheme();
    document.querySelectorAll('.dock-btn').forEach((btn) => {
      btn.classList.toggle('active', !state.subScreen && btn.dataset.tab === state.tab);
    });

    if (state.subScreen) {
      root.innerHTML = renderSubModuleScreen(state.subScreen);
    } else if (state.tab === 'home') {
      root.innerHTML = renderHome();
    } else if (state.tab === 'insights') {
      root.innerHTML = renderInsightsHub();
    } else if (state.tab === 'coach') {
      root.innerHTML = renderCoach();
    } else if (state.tab === 'progress') {
      root.innerHTML = renderProgress();
    } else {
      root.innerHTML = renderProfile();
    }

    const chatForm = document.getElementById('chat-form');
    if (chatForm) {
      chatForm.addEventListener('submit', (e) => {
        e.preventDefault();
        const input = document.getElementById('chat-input');
        const text = (input.value || '').trim();
        if (!text) return;
        state.messages.push({ id: 'u_' + Date.now(), sender: 'user', text });
        state.messages.push({ id: 'a_' + (Date.now() + 1), sender: 'ai', text: generateCoachReply(text) });
        saveState();
        render();
        window.scrollTo({ top: document.body.scrollHeight, behavior: 'smooth' });
      });
    }
  }

  document.querySelectorAll('.dock-btn').forEach((btn) => {
    btn.addEventListener('click', () => {
      state.subScreen = null;
      state.tab = btn.dataset.tab;
      saveState();
      render();
      window.scrollTo({ top: 0, behavior: 'smooth' });
    });
  });

  document.addEventListener('click', (e) => {
    const el = e.target.closest('[data-goto-tab],[data-open-sub],[data-close-sub],[data-insight-cat],[data-toggle-task],[data-del-task],[data-log-ex],[data-log-mood],[data-quick-chat],[data-action],[data-close-modal],[data-ob-next],[data-ob-prev],[data-ob-goal]');
    if (!el) return;

    if (el.dataset.gotoTab) {
      state.subScreen = null;
      state.tab = el.dataset.gotoTab;
      saveState(); render(); window.scrollTo(0, 0); return;
    }
    if (el.dataset.openSub) {
      state.subScreen = el.dataset.openSub;
      render(); window.scrollTo(0, 0); return;
    }
    if (el.dataset.closeSub) {
      state.subScreen = null;
      render(); window.scrollTo(0, 0); return;
    }
    if (el.dataset.insightCat) {
      state.insightCategory = el.dataset.insightCat;
      saveState(); render(); return;
    }
    if (el.dataset.toggleTask) {
      const t = state.tasks.find((x) => x.id === el.dataset.toggleTask);
      if (t) t.done = !t.done;
      saveState(); render(); return;
    }
    if (el.dataset.delTask) {
      state.tasks = state.tasks.filter((x) => x.id !== el.dataset.delTask);
      saveState(); render(); showToast('Task removed'); return;
    }
    if (el.dataset.logEx !== undefined) {
      const ex = EXERCISES[Number(el.dataset.logEx)];
      if (ex) {
        state.activities.unshift({ id: 'a_' + Date.now(), title: ex.name, category: ex.cat, min: ex.min, diff: ex.diff });
        saveState(); render(); showToast(`Logged: ${ex.name}`);
      }
      return;
    }
    if (el.dataset.logMood) {
      const m = el.dataset.logMood;
      const energyMap = { Energized: 9, Focused: 8, Calm: 8, Reflective: 7, Stressed: 5 };
      const stressMap = { Energized: 2, Focused: 3, Calm: 2, Reflective: 4, Stressed: 7 };
      state.moods.unshift({
        id: 'm_' + Date.now(),
        mood: m,
        energy: energyMap[m] || 7,
        stress: stressMap[m] || 3,
        note: `Checked in feeling ${m.toLowerCase()}.`,
        date: 'Just now'
      });
      saveState(); render(); showToast(`Mood logged: ${m}`); return;
    }
    if (el.dataset.quickChat) {
      const text = el.dataset.quickChat;
      state.messages.push({ id: 'u_' + Date.now(), sender: 'user', text });
      state.messages.push({ id: 'a_' + (Date.now() + 1), sender: 'ai', text: generateCoachReply(text) });
      saveState(); render(); window.scrollTo({ top: document.body.scrollHeight, behavior: 'smooth' }); return;
    }
    if (el.dataset.closeModal) {
      modalRoot.classList.add('hidden'); return;
    }
    if (el.dataset.obGoal) {
      const g = el.dataset.obGoal;
      if (state.profile.goals.includes(g)) {
        state.profile.goals = state.profile.goals.filter((x) => x !== g);
      } else {
        state.profile.goals.push(g);
      }
      saveState(); openOnboardingModal(); return;
    }
    if (el.dataset.obPrev) {
      state.onboardingStep = Math.max(1, state.onboardingStep - 1);
      openOnboardingModal(); return;
    }
    if (el.dataset.obNext) {
      const n = document.getElementById('ob-name');
      const l = document.getElementById('ob-lang');
      const r = document.getElementById('ob-routine');
      const s = document.getElementById('ob-sleep');
      const lr = document.getElementById('ob-learn');
      if (n && n.value.trim()) state.profile.name = n.value.trim();
      if (l) state.profile.language = l.value;
      if (r && r.value.trim()) state.profile.routine = r.value.trim();
      if (s && s.value.trim()) state.profile.sleepSchedule = s.value.trim();
      if (lr && lr.value.trim()) state.profile.learningStyle = lr.value.trim();
      if (state.onboardingStep < 5) {
        state.onboardingStep += 1;
        saveState(); openOnboardingModal();
      } else {
        state.onboardingStep = 1;
        modalRoot.classList.add('hidden');
        saveState(); render(); showToast('AI Profile Updated!');
      }
      return;
    }

    switch (el.dataset.action) {
      case 'add-water':
        state.profile.waterIntakeMl = Math.min(5000, state.profile.waterIntakeMl + 250);
        saveState(); render(); showToast('+250 ml hydration logged');
        break;
      case 'notify':
        showToast('AI Coach: All systems synced & ready');
        break;
      case 'add-task': {
        const inp = document.getElementById('new-task-input');
        const val = (inp && inp.value || '').trim();
        if (!val) return;
        state.tasks.push({ id: 't_' + Date.now(), title: val, time: '04:00 PM', period: 'Afternoon', category: 'Custom', done: false, min: 15 });
        saveState(); render(); showToast('Routine added');
        break;
      }
      case 'save-mood-note': {
        const inp = document.getElementById('mood-note-input');
        const val = (inp && inp.value || '').trim();
        if (!val) return;
        state.moods.unshift({ id: 'm_' + Date.now(), mood: 'Reflective', energy: 8, stress: 3, note: val, date: 'Just now' });
        saveState(); render(); showToast('Journal entry saved');
        break;
      }
      case 'toggle-dark':
        state.profile.darkMode = !state.profile.darkMode;
        saveState(); render();
        break;
      case 'toggle-notif':
        state.profile.notifications = !state.profile.notifications;
        saveState(); render(); showToast(state.profile.notifications ? 'Reminders enabled' : 'Reminders paused');
        break;
      case 'open-onboarding':
        state.onboardingStep = 1;
        openOnboardingModal();
        break;
      case 'open-login':
        openLoginModal();
        break;
      case 'save-login': {
        const ln = document.getElementById('login-name');
        const le = document.getElementById('login-email');
        if (ln && ln.value.trim()) state.profile.name = ln.value.trim();
        if (le && le.value.trim()) state.profile.email = le.value.trim();
        modalRoot.classList.add('hidden');
        saveState(); render(); showToast('Profile updated');
        break;
      }
      case 'reset-data':
        state = defaultState();
        saveState(); render(); showToast('Default profile restored');
        break;
    }
  });

  render();

  setTimeout(() => {
    const splash = document.getElementById('splash');
    if (splash) {
      splash.classList.add('fade-out');
      setTimeout(() => splash.remove(), 480);
    }
  }, 900);
})();
