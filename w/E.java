package w;

import android.app.Notification.BigPictureStyle;
import android.app.Notification.Builder;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.graphics.drawable.IconCompat;

public final class e extends v {
    public IconCompat e;
    public IconCompat f;
    public boolean g;
    public boolean h;

    @Override  // w.v
    public final void b(Z1.e e0) {
        Notification.BigPictureStyle notification$BigPictureStyle0 = new Notification.BigPictureStyle(((Notification.Builder)e0.c)).setBigContentTitle(this.b);
        IconCompat iconCompat0 = this.e;
        Context context0 = (Context)e0.b;
        if(iconCompat0 != null) {
            if(Build.VERSION.SDK_INT >= 0x1F) {
                d.a(notification$BigPictureStyle0, iconCompat0.k(context0));
            }
            else if(iconCompat0.h() == 1) {
                notification$BigPictureStyle0 = notification$BigPictureStyle0.bigPicture(this.e.f());
            }
        }
        if(this.g) {
            IconCompat iconCompat1 = this.f;
            if(iconCompat1 == null) {
                notification$BigPictureStyle0.bigLargeIcon(null);
            }
            else if(Build.VERSION.SDK_INT >= 23) {
                c.a(notification$BigPictureStyle0, iconCompat1.k(context0));
            }
            else if(iconCompat1.h() == 1) {
                notification$BigPictureStyle0.bigLargeIcon(this.f.f());
            }
            else {
                notification$BigPictureStyle0.bigLargeIcon(null);
            }
        }
        if(this.d) {
            notification$BigPictureStyle0.setSummaryText(this.c);
        }
        if(Build.VERSION.SDK_INT >= 0x1F) {
            d.c(notification$BigPictureStyle0, this.h);
            d.b(notification$BigPictureStyle0, null);
        }
    }

    @Override  // w.v
    public final String c() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }

    @Override  // w.v
    public final void g(Bundle bundle0) {
        super.g(bundle0);
        if(bundle0.containsKey("android.largeIcon.big")) {
            this.f = e.h(bundle0.getParcelable("android.largeIcon.big"));
            this.g = true;
        }
        Parcelable parcelable0 = bundle0.getParcelable("android.picture");
        this.e = parcelable0 == null ? e.h(bundle0.getParcelable("android.pictureIcon")) : e.h(parcelable0);
        this.h = bundle0.getBoolean("android.showBigPictureWhenCollapsed");
    }

    public static IconCompat h(Parcelable parcelable0) {
        if(parcelable0 != null) {
            if(Build.VERSION.SDK_INT >= 23 && o0.d.d(parcelable0)) {
                return IconCompat.b(((Icon)parcelable0));
            }
            return parcelable0 instanceof Bitmap ? IconCompat.d(((Bitmap)parcelable0)) : null;
        }
        return null;
    }
}

