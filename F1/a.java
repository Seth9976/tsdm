package f1;

import F0.f;
import F0.l;
import S0.d;
import Y0.b;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build.VERSION;
import c1.o;
import c1.r;
import java.util.HashMap;
import java.util.HashSet;
import o.M0;

public class a implements b, Z0.a, r {
    public final PackageManager i;
    public Z0.b j;
    public HashMap k;
    public final HashMap l;

    public a(L0.a a0) {
        this.l = new HashMap();
        this.i = (PackageManager)a0.j;
        a0.k = this;
    }

    public final void a(String s, String s1, boolean z, l l0) {
        if(this.j == null) {
            l0.a("error", "Plugin not bound to an Activity", null);
            return;
        }
        if(Build.VERSION.SDK_INT < 23) {
            l0.a("error", "Android version not supported", null);
            return;
        }
        HashMap hashMap0 = this.k;
        if(hashMap0 == null) {
            l0.a("error", "Can not process text actions before calling queryTextActions", null);
            return;
        }
        ResolveInfo resolveInfo0 = (ResolveInfo)hashMap0.get(s);
        if(resolveInfo0 == null) {
            l0.a("error", "Text processing activity not found", null);
            return;
        }
        int v = l0.hashCode();
        this.l.put(v, l0);
        Intent intent0 = new Intent();
        intent0.setClassName(resolveInfo0.activityInfo.packageName, resolveInfo0.activityInfo.name);
        intent0.setAction("android.intent.action.PROCESS_TEXT");
        intent0.setType("text/plain");
        intent0.putExtra("android.intent.extra.PROCESS_TEXT", s1);
        intent0.putExtra("android.intent.extra.PROCESS_TEXT_READONLY", z);
        ((d)((M0)this.j).j).startActivityForResult(intent0, v);
    }

    public final HashMap b() {
        PackageManager packageManager0 = this.i;
        if(this.k == null) {
            this.k = new HashMap();
            int v = Build.VERSION.SDK_INT;
            if(v >= 23) {
                Intent intent0 = new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain");
                for(Object object0: (v < 33 ? packageManager0.queryIntentActivities(intent0, 0) : packageManager0.queryIntentActivities(intent0, f.y()))) {
                    String s = ((ResolveInfo)object0).activityInfo.name;
                    ((ResolveInfo)object0).loadLabel(packageManager0).toString();
                    this.k.put(s, ((ResolveInfo)object0));
                }
            }
        }
        HashMap hashMap0 = new HashMap();
        for(Object object1: this.k.keySet()) {
            hashMap0.put(((String)object1), ((ResolveInfo)this.k.get(((String)object1))).loadLabel(packageManager0).toString());
        }
        return hashMap0;
    }

    @Override  // c1.r
    public final boolean onActivityResult(int v, int v1, Intent intent0) {
        HashMap hashMap0 = this.l;
        if(!hashMap0.containsKey(v)) {
            return false;
        }
        String s = v1 == -1 ? intent0.getStringExtra("android.intent.extra.PROCESS_TEXT") : null;
        ((o)hashMap0.remove(v)).b(s);
        return true;
    }

    @Override  // Z0.a
    public final void onAttachedToActivity(Z0.b b0) {
        this.j = b0;
        ((M0)b0).a(this);
    }

    @Override  // Y0.b
    public final void onAttachedToEngine(Y0.a a0) {
    }

    @Override  // Z0.a
    public final void onDetachedFromActivity() {
        ((HashSet)((M0)this.j).m).remove(this);
        this.j = null;
    }

    @Override  // Z0.a
    public final void onDetachedFromActivityForConfigChanges() {
        ((HashSet)((M0)this.j).m).remove(this);
        this.j = null;
    }

    @Override  // Y0.b
    public final void onDetachedFromEngine(Y0.a a0) {
    }

    @Override  // Z0.a
    public final void onReattachedToActivityForConfigChanges(Z0.b b0) {
        this.j = b0;
        ((M0)b0).a(this);
    }
}

