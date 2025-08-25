package org.chromium.base;

import K.g;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import org.chromium.base.annotations.CalledByNative;

public class UnguessableToken implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public final long a;
    public final long b;

    static {
        UnguessableToken.CREATOR = new g(15);
    }

    public UnguessableToken(long v, long v1) {
        this.a = v;
        this.b = v1;
    }

    @CalledByNative
    public static UnguessableToken create(long v, long v1) {
        return new UnguessableToken(v, v1);
    }

    @Override  // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override
    public final boolean equals(Object object0) {
        return object0 != null && this.getClass() == object0.getClass() && ((UnguessableToken)object0).a == this.a && ((UnguessableToken)object0).b == this.b;
    }

    @CalledByNative
    public long getHighForSerialization() {
        return this.a;
    }

    @CalledByNative
    public long getLowForSerialization() {
        return this.b;
    }

    @Override
    public final int hashCode() {
        return ((int)(this.b ^ this.b >>> 0x20)) * 0x1F + ((int)(this.a ^ this.a >>> 0x20));
    }

    @CalledByNative
    public final UnguessableToken parcelAndUnparcelForTesting() {
        Parcel parcel0 = Parcel.obtain();
        this.writeToParcel(parcel0, 0);
        parcel0.setDataPosition(0);
        UnguessableToken unguessableToken0 = (UnguessableToken)UnguessableToken.CREATOR.createFromParcel(parcel0);
        parcel0.recycle();
        return unguessableToken0;
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeLong(this.a);
        parcel0.writeLong(this.b);
    }
}

