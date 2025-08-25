package io.flutter.plugins.urllauncher;

import A.b;
import android.app.Activity;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.view.KeyEvent;
import android.webkit.WebView;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import k1.g;
import k1.h;
import k1.j;

public class WebViewActivity extends Activity {
    public final g i;
    public final h j;
    public WebView k;
    public final IntentFilter l;
    public static final int m;

    public WebViewActivity() {
        this.i = new g(this);
        this.j = new h();  // 初始化器: Landroid/webkit/WebViewClient;-><init>()V
        this.l = new IntentFilter("close action");
    }

    @Override  // android.app.Activity
    public final void onCreate(Bundle bundle0) {
        Map map0;
        super.onCreate(bundle0);
        WebView webView0 = new WebView(this);
        this.k = webView0;
        this.setContentView(webView0);
        Intent intent0 = this.getIntent();
        String s = intent0.getStringExtra("url");
        boolean z = intent0.getBooleanExtra("enableJavaScript", false);
        boolean z1 = intent0.getBooleanExtra("enableDomStorage", false);
        Bundle bundle1 = intent0.getBundleExtra("com.android.browser.headers");
        if(bundle1 == null) {
            map0 = Collections.EMPTY_MAP;
        }
        else {
            HashMap hashMap0 = new HashMap();
            for(Object object0: bundle1.keySet()) {
                hashMap0.put(((String)object0), bundle1.getString(((String)object0)));
            }
            map0 = hashMap0;
        }
        this.k.loadUrl(s, map0);
        this.k.getSettings().setJavaScriptEnabled(z);
        this.k.getSettings().setDomStorageEnabled(z1);
        this.k.setWebViewClient(this.j);
        this.k.getSettings().setSupportMultipleWindows(true);
        this.k.setWebChromeClient(new j(this));
        IntentFilter intentFilter0 = this.l;
        int v = Build.VERSION.SDK_INT;
        g g0 = this.i;
        if(v >= 33) {
            b.g(this, g0, intentFilter0);
            return;
        }
        if(v >= 26) {
            b.f(this, g0, intentFilter0);
            return;
        }
        this.registerReceiver(g0, intentFilter0, null, null);
    }

    @Override  // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.unregisterReceiver(this.i);
    }

    @Override  // android.app.Activity
    public final boolean onKeyDown(int v, KeyEvent keyEvent0) {
        if(v == 4 && this.k.canGoBack()) {
            this.k.goBack();
            return true;
        }
        return super.onKeyDown(v, keyEvent0);
    }
}

