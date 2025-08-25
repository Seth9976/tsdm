package h1;

import S0.d;
import Y0.b;
import Z0.a;
import android.app.Activity;
import android.app.Application;
import android.content.SharedPreferences;
import c1.f;
import io.flutter.embedding.engine.plugins.lifecycle.HiddenLifecycleReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import o.M0;

public class j implements b, a {
    public Y0.a i;
    public M0 j;

    public final l a() {
        ArrayList arrayList1;
        int v1;
        h h0 = this.j == null || ((d)this.j.k) == null ? null : ((h)this.j.l);
        if(h0 == null) {
            throw new n("no_activity", "image_picker plugin requires a foreground activity.");
        }
        h0.l.getClass();
        HashMap hashMap0 = new HashMap();
        Activity activity0 = h0.l.a;
        SharedPreferences sharedPreferences0 = activity0.getSharedPreferences("flutter_image_picker_shared_preference", 0);
        int v = 1;
        if(sharedPreferences0.contains("flutter_image_picker_image_path")) {
            Set set0 = sharedPreferences0.getStringSet("flutter_image_picker_image_path", null);
            if(set0 == null) {
                v1 = 0;
            }
            else {
                hashMap0.put("pathList", new ArrayList(set0));
                v1 = 1;
            }
        }
        else {
            v1 = 0;
        }
        if(sharedPreferences0.contains("flutter_image_picker_error_code")) {
            String s = sharedPreferences0.getString("flutter_image_picker_error_code", "");
            String s1 = sharedPreferences0.contains("flutter_image_picker_error_message") ? sharedPreferences0.getString("flutter_image_picker_error_message", "") : null;
            k k0 = new k();  // 初始化器: Ljava/lang/Object;-><init>()V
            if(s == null) {
                throw new IllegalStateException("Nonnull field \"code\" is null.");
            }
            k0.a = s;
            k0.b = s1;
            hashMap0.put("error", k0);
        }
        else {
            v = v1;
        }
        if(v != 0) {
            if(sharedPreferences0.contains("flutter_image_picker_type")) {
                hashMap0.put("type", (sharedPreferences0.getString("flutter_image_picker_type", "").equals("video") ? m.k : m.j));
            }
            if(sharedPreferences0.contains("flutter_image_picker_max_width")) {
                hashMap0.put("maxWidth", Double.longBitsToDouble(sharedPreferences0.getLong("flutter_image_picker_max_width", 0L)));
            }
            if(sharedPreferences0.contains("flutter_image_picker_max_height")) {
                hashMap0.put("maxHeight", Double.longBitsToDouble(sharedPreferences0.getLong("flutter_image_picker_max_height", 0L)));
            }
            hashMap0.put("imageQuality", sharedPreferences0.getInt("flutter_image_picker_image_quality", 100));
        }
        if(hashMap0.isEmpty()) {
            return null;
        }
        m m0 = (m)hashMap0.get("type");
        if(m0 == null) {
            m0 = null;
        }
        k k1 = (k)hashMap0.get("error");
        ArrayList arrayList0 = (ArrayList)hashMap0.get("pathList");
        if(arrayList0 == null) {
            arrayList1 = null;
        }
        else {
            arrayList1 = new ArrayList();
            for(Object object0: arrayList0) {
                Double double0 = (Double)hashMap0.get("maxWidth");
                Object object1 = hashMap0.get("maxHeight");
                Integer integer0 = (Integer)hashMap0.get("imageQuality");
                arrayList1.add(h0.k.a(((String)object0), double0, ((Double)object1), (integer0 == null ? 100 : ((int)integer0))));
            }
        }
        activity0.getSharedPreferences("flutter_image_picker_shared_preference", 0).edit().clear().apply();
        l l0 = new l();  // 初始化器: Ljava/lang/Object;-><init>()V
        if(m0 == null) {
            throw new IllegalStateException("Nonnull field \"type\" is null.");
        }
        l0.a = m0;
        l0.b = k1;
        if(arrayList1 == null) {
            throw new IllegalStateException("Nonnull field \"paths\" is null.");
        }
        l0.c = arrayList1;
        return l0;
    }

    @Override  // Z0.a
    public final void onAttachedToActivity(Z0.b b0) {
        f f0 = this.i.b;
        Application application0 = (Application)this.i.a;
        d d0 = (d)((M0)b0).j;
        M0 m00 = new M0();
        m00.j = application0;
        m00.k = d0;
        m00.n = b0;
        m00.o = f0;
        h1.a a0 = new h1.a(d0);
        m00.l = new h(d0, new h1.a(d0, new Z.n(9)), a0);
        d2.b.m(f0, this);
        m00.m = new i(this, d0);
        ((M0)b0).a(((h)m00.l));
        ((HashSet)((M0)b0).l).add(((h)m00.l));
        androidx.lifecycle.m m0 = ((HiddenLifecycleReference)((M0)b0).k).getLifecycle();
        m00.p = m0;
        m0.a(((i)m00.m));
        this.j = m00;
    }

    @Override  // Y0.b
    public final void onAttachedToEngine(Y0.a a0) {
        this.i = a0;
    }

    @Override  // Z0.a
    public final void onDetachedFromActivity() {
        M0 m00 = this.j;
        if(m00 != null) {
            Z0.b b0 = (Z0.b)m00.n;
            if(b0 != null) {
                ((HashSet)((M0)b0).m).remove(((h)m00.l));
                ((HashSet)((M0)(((Z0.b)m00.n))).l).remove(((h)m00.l));
                m00.n = null;
            }
            androidx.lifecycle.m m0 = (androidx.lifecycle.m)m00.p;
            if(m0 != null) {
                m0.b(((i)m00.m));
                m00.p = null;
            }
            d2.b.m(((f)m00.o), null);
            Application application0 = (Application)m00.j;
            if(application0 != null) {
                application0.unregisterActivityLifecycleCallbacks(((i)m00.m));
                m00.j = null;
            }
            m00.k = null;
            m00.m = null;
            m00.l = null;
            this.j = null;
        }
    }

    @Override  // Z0.a
    public final void onDetachedFromActivityForConfigChanges() {
        this.onDetachedFromActivity();
    }

    @Override  // Y0.b
    public final void onDetachedFromEngine(Y0.a a0) {
        this.i = null;
    }

    @Override  // Z0.a
    public final void onReattachedToActivityForConfigChanges(Z0.b b0) {
        this.onAttachedToActivity(b0);
    }
}

