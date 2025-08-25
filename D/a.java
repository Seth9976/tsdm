package d;

import android.os.IBinder;

public final class a implements b {
    public IBinder c;

    @Override  // android.os.IInterface
    public final IBinder asBinder() {
        return this.c;
    }
}

