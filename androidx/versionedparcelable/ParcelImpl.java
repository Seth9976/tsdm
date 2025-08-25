package androidx.versionedparcelable;

import K.g;
import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import d0.b;
import d0.c;

@SuppressLint({"BanParcelableUsage"})
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public final c a;

    static {
        ParcelImpl.CREATOR = new g(14);
    }

    public ParcelImpl(Parcel parcel0) {
        this.a = new b(parcel0).h();
    }

    @Override  // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        new b(parcel0).l(this.a);
    }
}

