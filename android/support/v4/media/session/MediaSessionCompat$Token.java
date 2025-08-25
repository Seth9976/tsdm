package android.support.v4.media.session;

import K.g;
import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

@SuppressLint({"BanParcelableUsage"})
public final class MediaSessionCompat.Token implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public final Parcelable a;

    static {
        MediaSessionCompat.Token.CREATOR = new g(10);
    }

    public MediaSessionCompat.Token(Parcelable parcelable0) {
        this.a = parcelable0;
    }

    @Override  // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this != object0) {
            if(object0 instanceof MediaSessionCompat.Token) {
                Parcelable parcelable0 = this.a;
                if(parcelable0 == null) {
                    return ((MediaSessionCompat.Token)object0).a == null;
                }
                Parcelable parcelable1 = ((MediaSessionCompat.Token)object0).a;
                return parcelable1 == null ? false : parcelable0.equals(parcelable1);
            }
            return false;
        }
        return true;
    }

    @Override
    public final int hashCode() {
        return this.a == null ? 0 : this.a.hashCode();
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeParcelable(this.a, v);
    }
}

