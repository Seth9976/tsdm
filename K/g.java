package K;

import Z.K;
import Z.M;
import Z.m;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.ResultReceiver;
import android.support.v4.media.MediaBrowserCompat.MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat.QueueItem;
import android.support.v4.media.session.MediaSessionCompat.ResultReceiverWrapper;
import android.support.v4.media.session.MediaSessionCompat.Token;
import android.support.v4.media.session.ParcelableVolumeInfo;
import android.support.v4.media.session.PlaybackStateCompat;
import android.support.v4.media.session.a;
import androidx.versionedparcelable.ParcelImpl;
import d.b;
import d.d;
import org.chromium.base.UnguessableToken;

public final class g implements Parcelable.Creator {
    public final int a;

    public g(int v) {
        this.a = v;
        super();
    }

    @Override  // android.os.Parcelable$Creator
    public final Object createFromParcel(Parcel parcel0) {
        Uri uri2;
        Uri uri1;
        boolean z = true;
        b b0 = null;
        switch(this.a) {
            case 0: {
                h h0 = new h(parcel0);  // 初始化器: Landroid/view/View$BaseSavedState;-><init>(Landroid/os/Parcel;)V
                h0.a = parcel0.readInt();
                return h0;
            }
            case 1: {
                m m0 = new m();  // 初始化器: Ljava/lang/Object;-><init>()V
                m0.a = parcel0.readInt();
                m0.b = parcel0.readInt();
                if(parcel0.readInt() != 1) {
                    z = false;
                }
                m0.c = z;
                return m0;
            }
            case 2: {
                K k0 = new K();  // 初始化器: Ljava/lang/Object;-><init>()V
                k0.a = parcel0.readInt();
                k0.b = parcel0.readInt();
                if(parcel0.readInt() != 1) {
                    z = false;
                }
                k0.d = z;
                int v2 = parcel0.readInt();
                if(v2 > 0) {
                    int[] arr_v = new int[v2];
                    k0.c = arr_v;
                    parcel0.readIntArray(arr_v);
                }
                return k0;
            }
            case 3: {
                M m1 = new M();  // 初始化器: Ljava/lang/Object;-><init>()V
                m1.a = parcel0.readInt();
                m1.b = parcel0.readInt();
                int v3 = parcel0.readInt();
                m1.c = v3;
                if(v3 > 0) {
                    int[] arr_v1 = new int[v3];
                    m1.d = arr_v1;
                    parcel0.readIntArray(arr_v1);
                }
                int v4 = parcel0.readInt();
                m1.e = v4;
                if(v4 > 0) {
                    int[] arr_v2 = new int[v4];
                    m1.f = arr_v2;
                    parcel0.readIntArray(arr_v2);
                }
                m1.h = parcel0.readInt() == 1;
                m1.i = parcel0.readInt() == 1;
                if(parcel0.readInt() != 1) {
                    z = false;
                }
                m1.j = z;
                m1.g = parcel0.readArrayList(K.class.getClassLoader());
                return m1;
            }
            case 4: {
                return new MediaBrowserCompat.MediaItem(parcel0);
            }
            case 5: {
                int v5 = Build.VERSION.SDK_INT;
                Object object0 = MediaDescription.CREATOR.createFromParcel(parcel0);
                if(object0 != null) {
                    String s = ((MediaDescription)object0).getMediaId();
                    CharSequence charSequence0 = ((MediaDescription)object0).getTitle();
                    CharSequence charSequence1 = ((MediaDescription)object0).getSubtitle();
                    CharSequence charSequence2 = ((MediaDescription)object0).getDescription();
                    Bitmap bitmap0 = ((MediaDescription)object0).getIconBitmap();
                    Uri uri0 = ((MediaDescription)object0).getIconUri();
                    Bundle bundle0 = ((MediaDescription)object0).getExtras();
                    if(bundle0 == null) {
                        uri1 = null;
                    }
                    else {
                        bundle0.setClassLoader(a.class.getClassLoader());
                        uri1 = (Uri)bundle0.getParcelable("android.support.v4.media.description.MEDIA_URI");
                    }
                    if(uri1 != null) {
                        if(!bundle0.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || bundle0.size() != 2) {
                            bundle0.remove("android.support.v4.media.description.MEDIA_URI");
                            bundle0.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                        }
                        else {
                            bundle0 = null;
                        }
                    }
                    if(uri1 == null) {
                        if(v5 >= 23) {
                            b0 = ((MediaDescription)object0).getMediaUri();
                        }
                        uri2 = b0;
                    }
                    else {
                        uri2 = uri1;
                    }
                    MediaDescriptionCompat mediaDescriptionCompat0 = new MediaDescriptionCompat(s, charSequence0, charSequence1, charSequence2, bitmap0, uri0, bundle0, uri2);
                    mediaDescriptionCompat0.i = (MediaDescription)object0;
                    return mediaDescriptionCompat0;
                }
                return null;
            }
            case 6: {
                return new MediaMetadataCompat(parcel0);
            }
            case 7: {
                return new RatingCompat(parcel0.readInt(), parcel0.readFloat());
            }
            case 8: {
                return new MediaSessionCompat.QueueItem(parcel0);
            }
            case 9: {
                MediaSessionCompat.ResultReceiverWrapper mediaSessionCompat$ResultReceiverWrapper0 = new MediaSessionCompat.ResultReceiverWrapper();  // 初始化器: Ljava/lang/Object;-><init>()V
                mediaSessionCompat$ResultReceiverWrapper0.a = (ResultReceiver)ResultReceiver.CREATOR.createFromParcel(parcel0);
                return mediaSessionCompat$ResultReceiverWrapper0;
            }
            case 10: {
                return new MediaSessionCompat.Token(parcel0.readParcelable(null));
            }
            case 11: {
                ParcelableVolumeInfo parcelableVolumeInfo0 = new ParcelableVolumeInfo();  // 初始化器: Ljava/lang/Object;-><init>()V
                parcelableVolumeInfo0.a = parcel0.readInt();
                parcelableVolumeInfo0.c = parcel0.readInt();
                parcelableVolumeInfo0.d = parcel0.readInt();
                parcelableVolumeInfo0.e = parcel0.readInt();
                parcelableVolumeInfo0.b = parcel0.readInt();
                return parcelableVolumeInfo0;
            }
            case 12: {
                return new PlaybackStateCompat(parcel0);
            }
            case 13: {
                d d0 = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
                IBinder iBinder0 = parcel0.readStrongBinder();
                if(iBinder0 != null) {
                    IInterface iInterface0 = iBinder0.queryLocalInterface("android.support.v4.os.IResultReceiver");
                    if(iInterface0 == null || !(iInterface0 instanceof b)) {
                        b0 = new d.a();  // 初始化器: Ljava/lang/Object;-><init>()V
                        b0.c = iBinder0;
                    }
                    else {
                        b0 = (b)iInterface0;
                    }
                }
                d0.a = b0;
                return d0;
            }
            case 14: {
                return new ParcelImpl(parcel0);
            }
            default: {
                long v = parcel0.readLong();
                long v1 = parcel0.readLong();
                return v != 0L && v1 != 0L ? new UnguessableToken(v, v1) : null;
            }
        }
    }

    @Override  // android.os.Parcelable$Creator
    public final Object[] newArray(int v) {
        switch(this.a) {
            case 0: {
                return new h[v];
            }
            case 1: {
                return new m[v];
            }
            case 2: {
                return new K[v];
            }
            case 3: {
                return new M[v];
            }
            case 4: {
                return new MediaBrowserCompat.MediaItem[v];
            }
            case 5: {
                return new MediaDescriptionCompat[v];
            }
            case 6: {
                return new MediaMetadataCompat[v];
            }
            case 7: {
                return new RatingCompat[v];
            }
            case 8: {
                return new MediaSessionCompat.QueueItem[v];
            }
            case 9: {
                return new MediaSessionCompat.ResultReceiverWrapper[v];
            }
            case 10: {
                return new MediaSessionCompat.Token[v];
            }
            case 11: {
                return new ParcelableVolumeInfo[v];
            }
            case 12: {
                return new PlaybackStateCompat[v];
            }
            case 13: {
                return new d[v];
            }
            case 14: {
                return new ParcelImpl[v];
            }
            default: {
                return new UnguessableToken[v];
            }
        }
    }
}

