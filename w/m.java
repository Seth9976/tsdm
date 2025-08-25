package w;

import A.a;
import A.c;
import Z1.e;
import android.app.Notification.Builder;
import android.app.Notification.CallStyle;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import i0.n;
import o0.d;

public final class m extends v {
    public int e;
    public D f;
    public PendingIntent g;
    public PendingIntent h;
    public PendingIntent i;
    public boolean j;
    public Integer k;
    public Integer l;
    public IconCompat m;
    public CharSequence n;

    @Override  // w.v
    public final void a(Bundle bundle0) {
        super.a(bundle0);
        bundle0.putInt("android.callType", this.e);
        bundle0.putBoolean("android.callIsVideo", this.j);
        D d0 = this.f;
        if(d0 != null) {
            if(Build.VERSION.SDK_INT >= 28) {
                bundle0.putParcelable("android.callPerson", k.b(c.r(d0)));
            }
            else {
                bundle0.putParcelable("android.callPersonCompat", d0.b());
            }
        }
        IconCompat iconCompat0 = this.m;
        if(iconCompat0 != null) {
            if(Build.VERSION.SDK_INT >= 23) {
                bundle0.putParcelable("android.verificationIcon", j.a(iconCompat0.k(this.a.a)));
            }
            else {
                bundle0.putParcelable("android.verificationIconCompat", iconCompat0.j());
            }
        }
        bundle0.putCharSequence("android.verificationText", this.n);
        bundle0.putParcelable("android.answerIntent", this.g);
        bundle0.putParcelable("android.declineIntent", this.h);
        bundle0.putParcelable("android.hangUpIntent", this.i);
        Integer integer0 = this.k;
        if(integer0 != null) {
            bundle0.putInt("android.answerColor", ((int)integer0));
        }
        Integer integer1 = this.l;
        if(integer1 != null) {
            bundle0.putInt("android.declineColor", ((int)integer1));
        }
    }

    @Override  // w.v
    public final void b(e e0) {
        int v = Build.VERSION.SDK_INT;
        Notification.Builder notification$Builder0 = (Notification.Builder)e0.c;
        Notification.CallStyle notification$CallStyle0 = null;
        if(v >= 0x1F) {
            switch(this.e) {
                case 1: {
                    D d0 = this.f;
                    d0.getClass();
                    notification$CallStyle0 = l.a(c.r(d0), this.h, this.g);
                    break;
                }
                case 2: {
                    D d1 = this.f;
                    d1.getClass();
                    notification$CallStyle0 = l.b(c.r(d1), this.i);
                    break;
                }
                case 3: {
                    D d2 = this.f;
                    d2.getClass();
                    notification$CallStyle0 = l.c(c.r(d2), this.i, this.g);
                    break;
                }
                default: {
                    if(Log.isLoggable("NotifCompat", 3)) {
                        Log.d("NotifCompat", "Unrecognized call type in CallStyle: " + this.e);
                    }
                }
            }
            if(notification$CallStyle0 != null) {
                notification$CallStyle0.setBuilder(notification$Builder0);
                Integer integer0 = this.k;
                if(integer0 != null) {
                    l.d(notification$CallStyle0, ((int)integer0));
                }
                Integer integer1 = this.l;
                if(integer1 != null) {
                    l.e(notification$CallStyle0, ((int)integer1));
                }
                l.h(notification$CallStyle0, this.n);
                IconCompat iconCompat0 = this.m;
                if(iconCompat0 != null) {
                    l.g(notification$CallStyle0, iconCompat0.k(this.a.a));
                }
                l.f(notification$CallStyle0, this.j);
            }
            return;
        }
        notification$Builder0.setContentTitle((this.f == null ? null : this.f.a));
        Bundle bundle0 = this.a.x;
        CharSequence charSequence0 = bundle0 == null || !bundle0.containsKey("android.text") ? null : this.a.x.getCharSequence("android.text");
        if(charSequence0 == null) {
            switch(this.e) {
                case 1: {
                    notification$CallStyle0 = "Incoming call";
                    break;
                }
                case 2: {
                    notification$CallStyle0 = "Ongoing call";
                    break;
                }
                case 3: {
                    notification$CallStyle0 = "Screening an incoming call";
                }
            }
            charSequence0 = notification$CallStyle0;
        }
        notification$Builder0.setContentText(charSequence0);
        D d3 = this.f;
        if(d3 != null) {
            if(v >= 23) {
                IconCompat iconCompat1 = d3.b;
                if(iconCompat1 != null) {
                    j.b(notification$Builder0, iconCompat1.k(this.a.a));
                }
            }
            if(v >= 28) {
                D d4 = this.f;
                d4.getClass();
                k.a(notification$Builder0, c.r(d4));
            }
            else {
                i.a(notification$Builder0, this.f.c);
            }
        }
        i.b(notification$Builder0, "call");
    }

    @Override  // w.v
    public final String c() {
        return "androidx.core.app.NotificationCompat$CallStyle";
    }

    @Override  // w.v
    public final void g(Bundle bundle0) {
        super.g(bundle0);
        this.e = bundle0.getInt("android.callType");
        this.j = bundle0.getBoolean("android.callIsVideo");
        int v = Build.VERSION.SDK_INT;
        if(v >= 28 && bundle0.containsKey("android.callPerson")) {
            this.f = c.b(n.f(bundle0.getParcelable("android.callPerson")));
        }
        else if(bundle0.containsKey("android.callPersonCompat")) {
            this.f = D.a(bundle0.getBundle("android.callPersonCompat"));
        }
        if(v >= 23 && bundle0.containsKey("android.verificationIcon")) {
            this.m = IconCompat.b(d.a(bundle0.getParcelable("android.verificationIcon")));
        }
        else if(bundle0.containsKey("android.verificationIconCompat")) {
            this.m = IconCompat.a(bundle0.getBundle("android.verificationIconCompat"));
        }
        this.n = bundle0.getCharSequence("android.verificationText");
        this.g = (PendingIntent)bundle0.getParcelable("android.answerIntent");
        this.h = (PendingIntent)bundle0.getParcelable("android.declineIntent");
        this.i = (PendingIntent)bundle0.getParcelable("android.hangUpIntent");
        Integer integer0 = null;
        this.k = bundle0.containsKey("android.answerColor") ? bundle0.getInt("android.answerColor") : null;
        if(bundle0.containsKey("android.declineColor")) {
            integer0 = bundle0.getInt("android.declineColor");
        }
        this.l = integer0;
    }

    public final b h(int v, int v1, Integer integer0, int v2, PendingIntent pendingIntent0) {
        if(integer0 == null) {
            Context context0 = this.a.a;
            integer0 = (int)(Build.VERSION.SDK_INT < 23 ? context0.getResources().getColor(v2) : a.c(context0, v2));
        }
        SpannableStringBuilder spannableStringBuilder0 = new SpannableStringBuilder();
        spannableStringBuilder0.append(this.a.a.getResources().getString(v1));
        spannableStringBuilder0.setSpan(new ForegroundColorSpan(((int)integer0)), 0, spannableStringBuilder0.length(), 18);
        Context context1 = this.a.a;
        context1.getClass();
        b b0 = new w.a(IconCompat.e(context1.getResources(), "kzs.th000.tsdm_client", v), spannableStringBuilder0, pendingIntent0).a();
        b0.a.putBoolean("key_action_priority", true);
        return b0;
    }
}

