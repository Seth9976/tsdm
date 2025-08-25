package d;

import K.g;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class d implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public b a;

    static {
        d.CREATOR = new g(13);
    }

    public void a(int v, Bundle bundle0) {
    }

    @Override  // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        synchronized(this) {
            if(this.a == null) {
                this.a = new c(this);
            }
            parcel0.writeStrongBinder(this.a.asBinder());
        }
    }
}

