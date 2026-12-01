import SwiftUI
import WebKit

struct ContentView: View {
    var body: some View {
        PersonalAIWebView()
            .ignoresSafeArea()
    }
}

struct PersonalAIWebView: UIViewRepresentable {
    func makeUIView(context: Context) -> WKWebView {
        let config = WKWebViewConfiguration()
        config.allowsInlineMediaPlayback = true

        let webView = WKWebView(frame: .zero, configuration: config)
        webView.scrollView.bounces = false
        webView.scrollView.contentInsetAdjustmentBehavior = .never
        webView.isOpaque = false
        webView.backgroundColor = UIColor(red: 0.949, green: 0.965, blue: 1.0, alpha: 1.0)
        webView.scrollView.backgroundColor = webView.backgroundColor
        webView.allowsBackForwardNavigationGestures = false

        if let indexURL = Bundle.main.url(
            forResource: "index",
            withExtension: "html",
            subdirectory: "WebApp"
        ) {
            let folderURL = indexURL.deletingLastPathComponent()
            webView.loadFileURL(indexURL, allowingReadAccessTo: folderURL)
        } else {
            let fallbackHTML = """
            <!doctype html>
            <html>
            <body style="font-family:-apple-system;padding:48px;background:#F2F6FF;color:#0F172A;">
              <h2>Personal AI</h2>
              <p>Bundled WebApp resources could not be loaded.</p>
            </body>
            </html>
            """
            webView.loadHTMLString(fallbackHTML, baseURL: nil)
        }

        return webView
    }

    func updateUIView(_ uiView: WKWebView, context: Context) {}
}
