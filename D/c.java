package d;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable.Creator;

public final class c extends Binder implements b {
    public final d c;
    public static final int d;

    public c(d d0) {
        this.c = d0;
        super();
        this.attachInterface(this, "android.support.v4.os.IResultReceiver");
    }

    @Override  // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override  // android.os.Binder
    public final boolean onTransact(int v, Parcel parcel0, Parcel parcel1, int v1) {
        String s = b.b;
        if(v >= 1 && v <= 0xFFFFFF) {
            parcel0.enforceInterface(s);
        }
        switch(v) {
            case 1: {
                int v2 = parcel0.readInt();
                Parcelable.Creator parcelable$Creator0 = Bundle.CREATOR;
                Object object0 = parcel0.readInt() == 0 ? null : parcelable$Creator0.createFromParcel(parcel0);
                this.c.a(v2, ((Bundle)object0));
                return true;
            }
            case 0x5F4E5446: {
                parcel1.writeString(s);
                return true;
            }
            default: {
                return super.onTransact(v, parcel0, parcel1, v1);
            }
        }
    }
}

