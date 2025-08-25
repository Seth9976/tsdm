package k1;

import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public final class i extends WebViewClient {
    public final j a;

    public i(j j0) {
        this.a = j0;
        super();
    }

    @Override  // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView0, WebResourceRequest webResourceRequest0) {
        this.a.a.k.loadUrl(webResourceRequest0.getUrl().toString());
        return true;
    }

    @Override  // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView0, String s) {
        this.a.a.k.loadUrl(s);
        return true;
    }
}

