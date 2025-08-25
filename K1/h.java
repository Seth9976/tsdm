package k1;

import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public final class h extends WebViewClient {
    @Override  // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView0, WebResourceRequest webResourceRequest0) {
        webView0.loadUrl(webResourceRequest0.getUrl().toString());
        return false;
    }
}

