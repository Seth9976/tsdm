package android.support.v4.media.session;

import K.g;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

@SuppressLint({"BanParcelableUsage"})
public final class PlaybackStateCompat implements Parcelable {
    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator CREATOR;
        public final String a;
        public final CharSequence b;
        public final int c;
        public final Bundle d;

        static {
            CustomAction.CREATOR = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
        }

        public CustomAction(Parcel parcel0) {
            this.a = parcel0.readString();
            this.b = (CharSequence)TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel0);
            this.c = parcel0.readInt();
            this.d = parcel0.readBundle(a.class.getClassLoader());
        }

        @Override  // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override
        public final String toString() {
            return "Action:mName=\'" + this.b + ", mIcon=" + this.c + ", mExtras=" + this.d;
        }

        @Override  // android.os.Parcelable
        public final void writeToParcel(Parcel parcel0, int v) {
            parcel0.writeString(this.a);
            TextUtils.writeToParcel(this.b, parcel0, v);
            parcel0.writeInt(this.c);
            parcel0.writeBundle(this.d);
        }
    }

    public static final Parcelable.Creator CREATOR;
    public final int a;
    public final long b;
    public final long c;
    public final float d;
    public final long e;
    public final int f;
    public final CharSequence g;
    public final long h;
    public final ArrayList i;
    public final long j;
    public final Bundle k;

    static {
        PlaybackStateCompat.CREATOR = new g(12);
    }

    public PlaybackStateCompat(Parcel parcel0) {
        this.a = parcel0.readInt();
        this.b = parcel0.readLong();
        this.d = parcel0.readFloat();
        this.h = parcel0.readLong();
        this.c = parcel0.readLong();
        this.e = parcel0.readLong();
        this.g = (CharSequence)TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel0);
        this.i = parcel0.createTypedArrayList(CustomAction.CREATOR);
        this.j = parcel0.readLong();
        this.k = parcel0.readBundle(a.class.getClassLoader());
        this.f = parcel0.readInt();
    }

    @Override  // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override
    public final String toString() {
        return "PlaybackState {state=" + this.a + ", position=" + this.b + ", buffered position=" + this.c + ", speed=" + this.d + ", updated=" + this.h + ", actions=" + this.e + ", error code=" + this.f + ", error message=" + this.g + ", custom actions=" + this.i + ", active item id=" + this.j + "}";
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeInt(this.a);
        parcel0.writeLong(this.b);
        parcel0.writeFloat(this.d);
        parcel0.writeLong(this.h);
        parcel0.writeLong(this.c);
        parcel0.writeLong(this.e);
        TextUtils.writeToParcel(this.g, parcel0, v);
        parcel0.writeTypedList(this.i);
        parcel0.writeLong(this.j);
        parcel0.writeBundle(this.k);
        parcel0.writeInt(this.f);
    }
}

