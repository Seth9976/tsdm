package com.dexterous.flutterlocalnotifications;

import com.dexterous.flutterlocalnotifications.models.NotificationDetails;
import java.io.Serializable;
import java.util.ArrayList;

public final class f implements Serializable {
    public final NotificationDetails i;
    public final int j;
    public final ArrayList k;

    public f(NotificationDetails notificationDetails0, int v, ArrayList arrayList0) {
        this.i = notificationDetails0;
        this.j = v;
        this.k = arrayList0;
    }

    @Override
    public final String toString() {
        return "ForegroundServiceStartParameter{notificationData=" + this.i + ", startMode=" + this.j + ", foregroundServiceTypes=" + this.k + '}';
    }
}

