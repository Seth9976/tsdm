package android.support.v4.media.session;

import K.g;
import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.support.v4.media.MediaDescriptionCompat;

@SuppressLint({"BanParcelableUsage"})
public final class MediaSessionCompat.QueueItem implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public final MediaDescriptionCompat a;
    public final long b;

    static {
        MediaSessionCompat.QueueItem.CREATOR = new g(8);
    }

    public MediaSessionCompat.QueueItem(Parcel parcel0) {
        this.a = (MediaDescriptionCompat)MediaDescriptionCompat.CREATOR.createFromParcel(parcel0);
        this.b = parcel0.readLong();
    }

    @Override  // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override
    public final String toString() {
        return "MediaSession.QueueItem {Description=" + this.a + ", Id=" + this.b + " }";
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        this.a.writeToParcel(parcel0, v);
        parcel0.writeLong(this.b);
    }
}

