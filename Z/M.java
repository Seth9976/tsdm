package Z;

import K.g;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public final class m implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public int a;
    public int b;
    public boolean c;

    static {
        m.CREATOR = new g(1);
    }

    @Override  // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeInt(this.a);
        parcel0.writeInt(this.b);
        parcel0.writeInt(((int)this.c));
    }
}

