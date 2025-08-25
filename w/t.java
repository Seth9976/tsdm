package w;

import A.c;
import android.app.Notification.MessagingStyle.Message;
import android.app.Person;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Parcelable;
import i0.n;
import java.util.ArrayList;

public final class t {
    public final CharSequence a;
    public final long b;
    public final D c;
    public final Bundle d;
    public String e;
    public Uri f;

    public t(CharSequence charSequence0, long v, D d0) {
        this.d = new Bundle();
        this.a = charSequence0;
        this.b = v;
        this.c = d0;
    }

    public static Bundle[] a(ArrayList arrayList0) {
        Bundle[] arr_bundle = new Bundle[arrayList0.size()];
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            t t0 = (t)arrayList0.get(v1);
            t0.getClass();
            Bundle bundle0 = new Bundle();
            CharSequence charSequence0 = t0.a;
            if(charSequence0 != null) {
                bundle0.putCharSequence("text", charSequence0);
            }
            bundle0.putLong("time", t0.b);
            D d0 = t0.c;
            if(d0 != null) {
                bundle0.putCharSequence("sender", d0.a);
                if(Build.VERSION.SDK_INT >= 28) {
                    bundle0.putParcelable("sender_person", s.a(c.r(d0)));
                }
                else {
                    bundle0.putBundle("person", d0.b());
                }
            }
            String s = t0.e;
            if(s != null) {
                bundle0.putString("type", s);
            }
            Uri uri0 = t0.f;
            if(uri0 != null) {
                bundle0.putParcelable("uri", uri0);
            }
            Bundle bundle1 = t0.d;
            if(bundle1 != null) {
                bundle0.putBundle("extras", bundle1);
            }
            arr_bundle[v1] = bundle0;
        }
        return arr_bundle;
    }

    public static ArrayList b(Parcelable[] arr_parcelable) {
        t t1;
        D d1;
        ArrayList arrayList0 = new ArrayList(arr_parcelable.length);
        int v = 0;
        while(v < arr_parcelable.length) {
            Parcelable parcelable0 = arr_parcelable[v];
            if(parcelable0 instanceof Bundle) {
                Bundle bundle0 = (Bundle)parcelable0;
                t t0 = null;
                try {
                    if(bundle0.containsKey("text") && bundle0.containsKey("time")) {
                        if(bundle0.containsKey("person")) {
                            d1 = D.a(bundle0.getBundle("person"));
                        }
                        else if(bundle0.containsKey("sender_person") && Build.VERSION.SDK_INT >= 28) {
                            d1 = c.b(n.f(bundle0.getParcelable("sender_person")));
                        }
                        else if(bundle0.containsKey("sender")) {
                            CharSequence charSequence0 = bundle0.getCharSequence("sender");
                            D d0 = new D();  // 初始化器: Ljava/lang/Object;-><init>()V
                            d0.a = charSequence0;
                            d0.b = null;
                            d0.c = null;
                            d0.d = null;
                            d0.e = false;
                            d0.f = false;
                            d1 = d0;
                        }
                        else {
                            d1 = null;
                        }
                        t1 = new t(bundle0.getCharSequence("text"), bundle0.getLong("time"), d1);
                        if(bundle0.containsKey("type") && bundle0.containsKey("uri")) {
                            String s = bundle0.getString("type");
                            Uri uri0 = (Uri)bundle0.getParcelable("uri");
                            t1.e = s;
                            t1.f = uri0;
                        }
                        if(bundle0.containsKey("extras")) {
                            Bundle bundle1 = bundle0.getBundle("extras");
                            t1.d.putAll(bundle1);
                        }
                        goto label_37;
                    }
                }
                catch(ClassCastException unused_ex) {
                }
                goto label_38;
            label_37:
                t0 = t1;
            label_38:
                if(t0 != null) {
                    arrayList0.add(t0);
                }
            }
            ++v;
        }
        return arrayList0;
    }

    public final Notification.MessagingStyle.Message c() {
        Notification.MessagingStyle.Message notification$MessagingStyle$Message0;
        Person person0 = null;
        long v = this.b;
        CharSequence charSequence0 = this.a;
        D d0 = this.c;
        if(Build.VERSION.SDK_INT >= 28) {
            if(d0 != null) {
                person0 = c.r(d0);
            }
            notification$MessagingStyle$Message0 = s.b(charSequence0, v, person0);
        }
        else {
            if(d0 != null) {
                person0 = d0.a;
            }
            notification$MessagingStyle$Message0 = r.a(charSequence0, v, ((CharSequence)person0));
        }
        String s = this.e;
        if(s != null) {
            r.b(notification$MessagingStyle$Message0, s, this.f);
        }
        return notification$MessagingStyle$Message0;
    }
}

