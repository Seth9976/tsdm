package L;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public abstract class c implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public final Parcelable a;
    public static final a b;

    static {
        c.b = new a();  // 初始化器: LL/c;-><init>()V
        c.CREATOR = new b(0);
    }

    public c() {
        this.a = null;
    }

    public c(Parcel parcel0, ClassLoader classLoader0) {
        Parcelable parcelable0 = parcel0.readParcelable(classLoader0);
        if(parcelable0 == null) {
            parcelable0 = c.b;
        }
        this.a = parcelable0;
    }

    public c(Parcelable parcelable0) {
        if(parcelable0 == null) {
            throw new IllegalArgumentException("superState must not be null");
        }
        if(parcelable0 == c.b) {
            parcelable0 = null;
        }
        this.a = parcelable0;
    }

    @Override  // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeParcelable(this.a, v);
    }
}

