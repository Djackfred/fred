import SwiftUI
import WebKit
import CoreLocation

struct ContentView: View {
    var body: some View {
        ParkingWebView()
            .ignoresSafeArea(edges: [.bottom])
            .background(Color(red: 7/255, green: 19/255, blue: 31/255))
    }
}

struct ParkingWebView: UIViewRepresentable {
    func makeCoordinator() -> Coordinator { Coordinator() }

    func makeUIView(context: Context) -> WKWebView {
        let config = WKWebViewConfiguration()
        config.allowsInlineMediaPlayback = true
        let web = WKWebView(frame: .zero, configuration: config)
        web.navigationDelegate = context.coordinator
        web.uiDelegate = context.coordinator
        if #available(iOS 16.4, *) {
            web.isInspectable = true
        }
        web.scrollView.contentInsetAdjustmentBehavior = .never
        web.backgroundColor = UIColor(red: 7/255, green: 19/255, blue: 31/255, alpha: 1)
        web.isOpaque = false
        if let page = Bundle.main.url(forResource: "index", withExtension: "html", subdirectory: "Web") {
            web.loadFileURL(page, allowingReadAccessTo: page.deletingLastPathComponent())
        } else {
            web.loadHTMLString("<html><body style='background:#07131f;color:white;font-family:system-ui;padding:30px'><h2>METARECALL PARK AI</h2><p>Le fichier de l’application est manquant.</p></body></html>", baseURL: nil)
        }
        return web
    }

    func updateUIView(_ uiView: WKWebView, context: Context) {}

    final class Coordinator: NSObject, WKNavigationDelegate, WKUIDelegate {
        private let locationManager = CLLocationManager()

        // WebKit demande explicitement l’autorisation de géolocalisation.
        @available(iOS 17.0, *)
        func webView(_ webView: WKWebView, requestGeolocationPermissionFor origin: WKSecurityOrigin,
                     initiatedByFrame frame: WKFrameInfo,
                     decisionHandler: @escaping (WKPermissionDecision) -> Void) {
            locationManager.requestWhenInUseAuthorization()
            decisionHandler(.prompt)
        }

        func webView(_ webView: WKWebView, didFail navigation: WKNavigation!, withError error: Error) {
            print("Chargement METARECALL PARK AI : \(error.localizedDescription)")
        }
    }
}
