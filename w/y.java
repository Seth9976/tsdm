package w;

import android.app.Notification;
import android.os.Parcel;
import c.a;
import c.c;
import d2.b;

public final class y {
    public final String a;
    public final int b;
    public final String c;
    public final Notification d;

    public y(String s, int v, String s1, Notification notification0) {
        this.a = s;
        this.b = v;
        this.c = s1;
        this.d = notification0;
    }

    public final void a(c c0) {
        ((a)c0).getClass();
        Parcel parcel0 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.app.INotificationSideChannel");
            parcel0.writeString(this.a);
            parcel0.writeInt(this.b);
            parcel0.writeString(this.c);
            Notification notification0 = this.d;
            if(notification0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                notification0.writeToParcel(parcel0, 0);
            }
            ((a)c0).c.transact(1, parcel0, null, 1);
        }
        finally {
            parcel0.recycle();
        }
    }

    @Override
    public final String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("NotifyTask[packageName:");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", id:");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", tag:");
        return b.f(stringBuilder0, this.c, "]");
    }
}

