package L;

import Z.D;
import android.os.Parcel;
import android.os.Parcelable.ClassLoaderCreator;
import o.H0;

public final class b implements Parcelable.ClassLoaderCreator {
    public final int a;

    public b(int v) {
        this.a = v;
        super();
    }

    @Override  // android.os.Parcelable$Creator
    public final Object createFromParcel(Parcel parcel0) {
        switch(this.a) {
            case 0: {
                if(parcel0.readParcelable(null) != null) {
                    throw new IllegalStateException("superState must be null");
                }
                return c.b;
            }
            case 1: {
                return new D(parcel0, null);
            }
            default: {
                return new H0(parcel0, null);
            }
        }
    }

    @Override  // android.os.Parcelable$ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel0, ClassLoader classLoader0) {
        switch(this.a) {
            case 0: {
                if(parcel0.readParcelable(classLoader0) != null) {
                    throw new IllegalStateException("superState must be null");
                }
                return c.b;
            }
            case 1: {
                return new D(parcel0, classLoader0);
            }
            default: {
                return new H0(parcel0, classLoader0);
            }
        }
    }

    @Override  // android.os.Parcelable$Creator
    public final Object[] newArray(int v) {
        switch(this.a) {
            case 0: {
                return new c[v];
            }
            case 1: {
                return new D[v];
            }
            default: {
                return new H0[v];
            }
        }
    }
}

