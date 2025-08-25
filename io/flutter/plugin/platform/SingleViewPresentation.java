package io.flutter.plugin.platform;

import android.app.Presentation;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Display;
import android.view.View.OnFocusChangeListener;
import android.view.WindowManager;
import android.widget.FrameLayout;
import g.a;

@a
class SingleViewPresentation extends Presentation {
    private static final String TAG = "PlatformViewsController";
    private final io.flutter.plugin.platform.a accessibilityEventsDelegate;
    private FrameLayout container;
    private final View.OnFocusChangeListener focusChangeListener;
    private final Context outerContext;
    private k rootView;
    private boolean startFocused;
    private final n state;
    private int viewId;

    public SingleViewPresentation(Context context0, Display display0, io.flutter.plugin.platform.a a0, n n0, View.OnFocusChangeListener view$OnFocusChangeListener0, boolean z) {
        super(new l(context0, null), display0);
        this.startFocused = false;
        this.accessibilityEventsDelegate = a0;
        this.state = n0;
        this.focusChangeListener = view$OnFocusChangeListener0;
        this.outerContext = context0;
        this.getWindow().setFlags(8, 8);
        this.startFocused = z;
    }

    public SingleViewPresentation(Context context0, Display display0, d d0, io.flutter.plugin.platform.a a0, int v, View.OnFocusChangeListener view$OnFocusChangeListener0) {
        super(new l(context0, null), display0);
        this.startFocused = false;
        this.accessibilityEventsDelegate = a0;
        this.viewId = v;
        this.focusChangeListener = view$OnFocusChangeListener0;
        this.outerContext = context0;
        this.state = new n();  // 初始化器: Ljava/lang/Object;-><init>()V
        this.getWindow().setFlags(8, 8);
        this.getWindow().setType(2030);
    }

    public n detachState() {
        FrameLayout frameLayout0 = this.container;
        if(frameLayout0 != null) {
            frameLayout0.removeAllViews();
        }
        return this.state;
    }

    public d getView() {
        this.state.getClass();
        return null;
    }

    @Override  // android.app.Dialog
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        n n0 = this.state;
        if(n0.b == null) {
            n0.b = new j(this.getContext());
        }
        if(this.state.a == null) {
            this.state.a = new p(((WindowManager)this.getContext().getSystemService("window")), this.state.b);
        }
        this.container = new FrameLayout(this.getContext());
        new m(this.getContext(), this.state.a, this.outerContext);
        this.state.getClass();
        throw null;
    }
}

