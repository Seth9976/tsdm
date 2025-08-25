package t0;

import G.r;
import M2.o;
import S0.d;
import Y0.b;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout.LayoutParams;
import android.widget.FrameLayout;
import c1.m;
import c1.n;
import e2.c;
import f;
import kotlin.Metadata;
import m1.j;
import o.M0;
import z1.i;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lt0/a;", "LY0/b;", "Lc1/n;", "LZ0/a;", "<init>", "()V", "chat_bottom_container_release"}, k = 1, mv = {2, 1, 0}, xi = 0x30)
public final class a implements b, Z0.a, n {
    public c i;

    @Override  // Z0.a
    public final void onAttachedToActivity(Z0.b b0) {
        View view1;
        i.e(b0, "binding");
        c c0 = this.i;
        if(c0 != null) {
            d d0 = (d)((M0)b0).j;
            i.d(d0, "getActivity(...)");
            View view0 = d0.getWindow().getDecorView();
            i.d(view0, "getDecorView(...)");
            t0.b b1 = (t0.b)((j)c0.k).getValue();
            o o0 = new o(3);
            M2.n n0 = new M2.n(c0, 3);
            b1.getClass();
            a.d d1 = new a.d(o0, n0);
            if(!(view0 instanceof FrameLayout)) {
                Log.e("flutter_chat_packages", "decorView is not FrameLayout! decorView = " + view0);
                return;
            }
            int v = ((FrameLayout)view0).getChildCount();
            for(int v1 = 0; true; ++v1) {
                if(v1 >= v) {
                    Context context0 = ((FrameLayout)view0).getContext();
                    i.d(context0, "decorView.context");
                    view1 = new a.c(context0);  // 初始化器: Landroid/view/View;-><init>(Landroid/content/Context;)V
                    view1.setVisibility(4);
                    view1.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                    ((FrameLayout)view0).addView(view1, 0);
                    Log.i("flutter_chat_packages", "create a new stubView");
                    break;
                }
                view1 = ((FrameLayout)view0).getChildAt(v1);
                if(view1 instanceof a.c) {
                    Log.i("flutter_chat_packages", "found a ready-made stubView");
                    break;
                }
            }
            r.h(view1, new a.a(d1, ((a.c)view1)));
            return;
        }
        i.h("hostApiImplementation");
        throw null;
    }

    @Override  // Y0.b
    public final void onAttachedToEngine(Y0.a a0) {
        i.e(a0, "flutterPluginBinding");
        i.d(a0.b, "getBinaryMessenger(...)");
        this.i = new c(a0, new c(a0.b));
        f.a.getClass();
    }

    @Override  // Z0.a
    public final void onDetachedFromActivity() {
    }

    @Override  // Z0.a
    public final void onDetachedFromActivityForConfigChanges() {
    }

    @Override  // Y0.b
    public final void onDetachedFromEngine(Y0.a a0) {
        i.e(a0, "binding");
    }

    @Override  // c1.n
    public final void onMethodCall(m m0, c1.o o0) {
        i.e(m0, "call");
    }

    @Override  // Z0.a
    public final void onReattachedToActivityForConfigChanges(Z0.b b0) {
        i.e(b0, "binding");
    }
}

