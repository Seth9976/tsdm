package k1;

import android.os.Message;
import android.webkit.WebChromeClient;
import android.webkit.WebView.WebViewTransport;
import android.webkit.WebView;
import io.flutter.plugins.urllauncher.WebViewActivity;

public final class j extends WebChromeClient {
    public final WebViewActivity a;

    public j(WebViewActivity webViewActivity0) {
        this.a = webViewActivity0;
        super();
    }

    @Override  // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView0, boolean z, boolean z1, Message message0) {
        i i0 = new i(this);
        WebView webView1 = new WebView(this.a.k.getContext());
        webView1.setWebViewClient(i0);
        ((WebView.WebViewTransport)message0.obj).setWebView(webView1);
        message0.sendToTarget();
        return true;
    }
}

