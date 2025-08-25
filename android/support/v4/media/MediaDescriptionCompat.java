package android.support.v4.media;

import K.g;
import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.MediaDescription.Builder;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

@SuppressLint({"BanParcelableUsage"})
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public final String a;
    public final CharSequence b;
    public final CharSequence c;
    public final CharSequence d;
    public final Bitmap e;
    public final Uri f;
    public final Bundle g;
    public final Uri h;
    public MediaDescription i;

    static {
        MediaDescriptionCompat.CREATOR = new g(5);
    }

    public MediaDescriptionCompat(String s, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, Bitmap bitmap0, Uri uri0, Bundle bundle0, Uri uri1) {
        this.a = s;
        this.b = charSequence0;
        this.c = charSequence1;
        this.d = charSequence2;
        this.e = bitmap0;
        this.f = uri0;
        this.g = bundle0;
        this.h = uri1;
    }

    @Override  // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override
    public final String toString() {
        return this.b + ", " + this.c + ", " + this.d;
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        int v1 = Build.VERSION.SDK_INT;
        MediaDescription mediaDescription0 = this.i;
        if(mediaDescription0 == null) {
            MediaDescription.Builder mediaDescription$Builder0 = new MediaDescription.Builder();
            mediaDescription$Builder0.setMediaId(this.a);
            mediaDescription$Builder0.setTitle(this.b);
            mediaDescription$Builder0.setSubtitle(this.c);
            mediaDescription$Builder0.setDescription(this.d);
            mediaDescription$Builder0.setIconBitmap(this.e);
            mediaDescription$Builder0.setIconUri(this.f);
            Uri uri0 = this.h;
            Bundle bundle0 = this.g;
            if(v1 < 23 && uri0 != null) {
                if(bundle0 == null) {
                    bundle0 = new Bundle();
                    bundle0.putBoolean("android.support.v4.media.description.NULL_BUNDLE_FLAG", true);
                }
                bundle0.putParcelable("android.support.v4.media.description.MEDIA_URI", uri0);
            }
            mediaDescription$Builder0.setExtras(bundle0);
            if(v1 >= 23) {
                mediaDescription$Builder0.setMediaUri(uri0);
            }
            mediaDescription0 = mediaDescription$Builder0.build();
            this.i = mediaDescription0;
        }
        mediaDescription0.writeToParcel(parcel0, v);
    }
}

