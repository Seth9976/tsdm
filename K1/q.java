package K1;

import l2.b;
import l2.c;
import l2.f;
import z1.i;

public enum q {
    UBYTEARRAY(new b(new c("kotlin"), new c("UByteArray"), false)),
    USHORTARRAY(new b(new c("kotlin"), new c("UShortArray"), false)),
    UINTARRAY(new b(new c("kotlin"), new c("UIntArray"), false)),
    ULONGARRAY(new b(new c("kotlin"), new c("ULongArray"), false));

    public final f i;

    public q(b b0) {
        f f0 = b0.i();
        i.d(f0, "classId.shortClassName");
        this.i = f0;
    }
}

