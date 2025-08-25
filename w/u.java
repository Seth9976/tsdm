package w;

import A.c;
import E.b;
import V.a;
import Z1.e;
import android.app.Notification.BigTextStyle;
import android.app.Notification.Builder;
import android.app.Notification.MessagingStyle;
import android.app.Notification;
import android.content.res.ColorStateList;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import java.util.ArrayList;
import java.util.Locale;

public final class u extends v {
    public final ArrayList e;
    public final ArrayList f;
    public D g;
    public CharSequence h;
    public Boolean i;

    public u() {
        this.e = new ArrayList();
        this.f = new ArrayList();
    }

    public u(D d0) {
        this.e = new ArrayList();
        this.f = new ArrayList();
        if(TextUtils.isEmpty(d0.a)) {
            throw new IllegalArgumentException("User\'s name must not be empty.");
        }
        this.g = d0;
    }

    @Override  // w.v
    public final void a(Bundle bundle0) {
        super.a(bundle0);
        bundle0.putCharSequence("android.selfDisplayName", this.g.a);
        bundle0.putBundle("android.messagingStyleUser", this.g.b());
        bundle0.putCharSequence("android.hiddenConversationTitle", this.h);
        if(this.h != null && this.i.booleanValue()) {
            bundle0.putCharSequence("android.conversationTitle", this.h);
        }
        ArrayList arrayList0 = this.e;
        if(!arrayList0.isEmpty()) {
            bundle0.putParcelableArray("android.messages", t.a(arrayList0));
        }
        ArrayList arrayList1 = this.f;
        if(!arrayList1.isEmpty()) {
            bundle0.putParcelableArray("android.messages.historic", t.a(arrayList1));
        }
        Boolean boolean0 = this.i;
        if(boolean0 != null) {
            bundle0.putBoolean("android.isGroupConversation", boolean0.booleanValue());
        }
    }

    @Override  // w.v
    public final void b(e e0) {
        boolean z;
        t t1;
        Notification.MessagingStyle notification$MessagingStyle0;
        this.i = Boolean.valueOf(this.i());
        int v = Build.VERSION.SDK_INT;
        ArrayList arrayList0 = this.e;
        Notification.Builder notification$Builder0 = (Notification.Builder)e0.c;
        if(v >= 24) {
            if(v >= 28) {
                D d0 = this.g;
                d0.getClass();
                notification$MessagingStyle0 = q.a(c.r(d0));
            }
            else {
                notification$MessagingStyle0 = o.b(this.g.a);
            }
            for(Object object0: arrayList0) {
                o.a(notification$MessagingStyle0, ((t)object0).c());
            }
            if(Build.VERSION.SDK_INT >= 26) {
                for(Object object1: this.f) {
                    p.a(notification$MessagingStyle0, ((t)object1).c());
                }
            }
            if(this.i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                o.c(notification$MessagingStyle0, this.h);
            }
            if(Build.VERSION.SDK_INT >= 28) {
                q.b(notification$MessagingStyle0, this.i.booleanValue());
            }
            notification$MessagingStyle0.setBuilder(notification$Builder0);
            return;
        }
        for(int v1 = arrayList0.size() - 1; true; --v1) {
            if(v1 < 0) {
                t1 = arrayList0.isEmpty() ? null : ((t)arrayList0.get(arrayList0.size() - 1));
                break;
            }
            t t0 = (t)arrayList0.get(v1);
            if(t0.c != null && !TextUtils.isEmpty(t0.c.a)) {
                t1 = t0;
                break;
            }
        }
        if(this.h != null && this.i.booleanValue()) {
            notification$Builder0.setContentTitle(this.h);
        }
        else if(t1 != null) {
            notification$Builder0.setContentTitle("");
            D d1 = t1.c;
            if(d1 != null) {
                notification$Builder0.setContentTitle(d1.a);
            }
        }
        if(t1 != null) {
            CharSequence charSequence0 = this.h == null ? t1.a : this.j(t1);
            notification$Builder0.setContentText(charSequence0);
        }
        SpannableStringBuilder spannableStringBuilder0 = new SpannableStringBuilder();
        if(this.h == null) {
            z = false;
            int v2 = arrayList0.size() - 1;
            while(true) {
                if(v2 < 0) {
                    goto label_62;
                }
                D d2 = ((t)arrayList0.get(v2)).c;
                if(d2 != null && d2.a == null) {
                    break;
                }
                --v2;
            }
        }
        z = true;
    label_62:
        for(int v3 = arrayList0.size() - 1; v3 >= 0; --v3) {
            t t2 = (t)arrayList0.get(v3);
            CharSequence charSequence1 = z ? this.j(t2) : t2.a;
            if(v3 != arrayList0.size() - 1) {
                spannableStringBuilder0.insert(0, "\n");
            }
            spannableStringBuilder0.insert(0, charSequence1);
        }
        new Notification.BigTextStyle(notification$Builder0).setBigContentTitle(null).bigText(spannableStringBuilder0);
    }

    @Override  // w.v
    public final String c() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }

    @Override  // w.v
    public final void g(Bundle bundle0) {
        super.g(bundle0);
        ArrayList arrayList0 = this.e;
        arrayList0.clear();
        if(bundle0.containsKey("android.messagingStyleUser")) {
            this.g = D.a(bundle0.getBundle("android.messagingStyleUser"));
        }
        else {
            String s = bundle0.getString("android.selfDisplayName");
            D d0 = new D();  // 初始化器: Ljava/lang/Object;-><init>()V
            d0.a = s;
            d0.b = null;
            d0.c = null;
            d0.d = null;
            d0.e = false;
            d0.f = false;
            this.g = d0;
        }
        CharSequence charSequence0 = bundle0.getCharSequence("android.conversationTitle");
        this.h = charSequence0;
        if(charSequence0 == null) {
            this.h = bundle0.getCharSequence("android.hiddenConversationTitle");
        }
        Parcelable[] arr_parcelable = bundle0.getParcelableArray("android.messages");
        if(arr_parcelable != null) {
            arrayList0.addAll(t.b(arr_parcelable));
        }
        Parcelable[] arr_parcelable1 = bundle0.getParcelableArray("android.messages.historic");
        if(arr_parcelable1 != null) {
            ArrayList arrayList1 = t.b(arr_parcelable1);
            this.f.addAll(arrayList1);
        }
        if(bundle0.containsKey("android.isGroupConversation")) {
            this.i = Boolean.valueOf(bundle0.getBoolean("android.isGroupConversation"));
        }
    }

    public static u h(Notification notification0) {
        a a0;
        Bundle bundle0 = notification0.extras;
        if(bundle0 != null) {
            String s = bundle0.getString("androidx.core.app.extra.COMPAT_TEMPLATE");
            if(s == null) {
                a0 = null;
            }
            else {
                switch(s) {
                    case "androidx.core.app.NotificationCompat$BigPictureStyle": {
                        a0 = new w.e();  // 初始化器: Lw/v;-><init>()V
                        break;
                    }
                    case "androidx.core.app.NotificationCompat$BigTextStyle": {
                        a0 = new f(0);
                        break;
                    }
                    case "androidx.core.app.NotificationCompat$CallStyle": {
                        a0 = new m();  // 初始化器: Lw/v;-><init>()V
                        break;
                    }
                    case "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle": {
                        a0 = new a(1);
                        break;
                    }
                    case "androidx.core.app.NotificationCompat$InboxStyle": {
                        a0 = new f(1);
                        break;
                    }
                    case "androidx.core.app.NotificationCompat$MessagingStyle": {
                        a0 = new u();
                        break;
                    }
                    default: {
                        a0 = null;
                    }
                }
            }
            if(a0 == null) {
                if(bundle0.containsKey("android.selfDisplayName") || bundle0.containsKey("android.messagingStyleUser")) {
                    a0 = new u();
                }
                else if(bundle0.containsKey("android.picture") || bundle0.containsKey("android.pictureIcon")) {
                    a0 = new w.e();  // 初始化器: Lw/v;-><init>()V
                }
                else if(bundle0.containsKey("android.bigText")) {
                    a0 = new f(0);
                }
                else if(bundle0.containsKey("android.textLines")) {
                    a0 = new f(1);
                }
                else if(bundle0.containsKey("android.callType")) {
                    a0 = new m();  // 初始化器: Lw/v;-><init>()V
                }
                else {
                    String s1 = bundle0.getString("android.template");
                    if(s1 == null) {
                        a0 = null;
                    }
                    else if(s1.equals("android.app.Notification$BigPictureStyle")) {
                        a0 = new w.e();  // 初始化器: Lw/v;-><init>()V
                    }
                    else if(s1.equals("android.app.Notification$BigTextStyle")) {
                        a0 = new f(0);
                    }
                    else if(s1.equals("android.app.Notification$InboxStyle")) {
                        a0 = new f(1);
                    }
                    else if(Build.VERSION.SDK_INT < 24) {
                        a0 = null;
                    }
                    else if(s1.equals("android.app.Notification$MessagingStyle")) {
                        a0 = new u();
                    }
                    else if(s1.equals("android.app.Notification$DecoratedCustomViewStyle")) {
                        a0 = new a(1);
                    }
                    else {
                        a0 = null;
                    }
                }
            }
            if(a0 != null) {
                try {
                    a0.g(bundle0);
                    return a0 instanceof u ? ((u)a0) : null;
                }
                catch(ClassCastException unused_ex) {
                    return null;
                }
            }
        }
        return null;
    }

    public final boolean i() {
        return this.i == null ? false : this.i.booleanValue();
    }

    public final SpannableStringBuilder j(t t0) {
        b b0 = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? b.e : b.d;
        SpannableStringBuilder spannableStringBuilder0 = new SpannableStringBuilder();
        D d0 = t0.c;
        CharSequence charSequence0 = "";
        CharSequence charSequence1 = d0 == null ? "" : d0.a;
        int v = 0xFF000000;
        if(TextUtils.isEmpty(charSequence1)) {
            charSequence1 = this.g.a;
            int v1 = this.a.y;
            if(v1 != 0) {
                v = v1;
            }
        }
        SpannableStringBuilder spannableStringBuilder1 = b0.c(charSequence1);
        spannableStringBuilder0.append(spannableStringBuilder1);
        spannableStringBuilder0.setSpan(new TextAppearanceSpan(null, 0, 0, ColorStateList.valueOf(v), null), spannableStringBuilder0.length() - spannableStringBuilder1.length(), spannableStringBuilder0.length(), 33);
        CharSequence charSequence2 = t0.a;
        if(charSequence2 != null) {
            charSequence0 = charSequence2;
        }
        spannableStringBuilder0.append("  ").append(b0.c(charSequence0));
        return spannableStringBuilder0;
    }
}

