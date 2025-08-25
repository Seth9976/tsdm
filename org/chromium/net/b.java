package org.chromium.net;

import android.content.Intent;

public final class b implements Runnable {
    public final int i;
    public final Object j;
    public final Object k;

    public b(Object object0, Object object1, int v) {
        this.i = v;
        this.j = object0;
        this.k = object1;
        super();
    }

    @Override
    public final void run() {
        switch(this.i) {
            case 0: {
                ((ProxyReceiver)this.j).lambda$onReceive$0(((Intent)this.k));
                return;
            }
            case 1: {
                ((NetworkChangeNotifierAutoDetect)this.j).lambda$runOnThread$0(((Runnable)this.k));
                return;
            }
            default: {
                ((ProxyChangeListener)this.j).lambda$updateProxyConfigFromConnectivityManager$0(((Intent)this.k));
            }
        }
    }
}

