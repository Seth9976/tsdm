package androidx.core.app;

import android.app.PendingIntent;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import d0.a;
import d0.b;
import d0.c;

public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(a a0) {
        RemoteActionCompat remoteActionCompat0 = new RemoteActionCompat();
        c c0 = remoteActionCompat0.a;
        boolean z = true;
        if(a0.e(1)) {
            c0 = a0.h();
        }
        remoteActionCompat0.a = (IconCompat)c0;
        remoteActionCompat0.b = a0.e(2) ? ((CharSequence)TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b)a0).e)) : remoteActionCompat0.b;
        remoteActionCompat0.c = a0.e(3) ? ((CharSequence)TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b)a0).e)) : remoteActionCompat0.c;
        remoteActionCompat0.d = (PendingIntent)a0.g(remoteActionCompat0.d, 4);
        remoteActionCompat0.e = a0.e(5) ? ((b)a0).e.readInt() != 0 : remoteActionCompat0.e;
        boolean z1 = remoteActionCompat0.f;
        if(!a0.e(6)) {
            z = z1;
        }
        else if(((b)a0).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat0.f = z;
        return remoteActionCompat0;
    }

    public static void write(RemoteActionCompat remoteActionCompat0, a a0) {
        a0.getClass();
        IconCompat iconCompat0 = remoteActionCompat0.a;
        a0.i(1);
        a0.l(iconCompat0);
        CharSequence charSequence0 = remoteActionCompat0.b;
        a0.i(2);
        TextUtils.writeToParcel(charSequence0, ((b)a0).e, 0);
        CharSequence charSequence1 = remoteActionCompat0.c;
        a0.i(3);
        TextUtils.writeToParcel(charSequence1, ((b)a0).e, 0);
        a0.k(remoteActionCompat0.d, 4);
        boolean z = remoteActionCompat0.e;
        a0.i(5);
        ((b)a0).e.writeInt(((int)z));
        boolean z1 = remoteActionCompat0.f;
        a0.i(6);
        ((b)a0).e.writeInt(((int)z1));
    }
}

