package X2;

import N2.m;
import java.io.FileInputStream;
import java.io.IOException;
import z1.i;

public final class g implements t {
    public final FileInputStream i;

    public g(FileInputStream fileInputStream0) {
        this.i = fileInputStream0;
    }

    @Override
    public final void close() {
        this.i.close();
    }

    @Override  // X2.t
    public final long d(a a0, long v) {
        i.e(a0, "sink");
        int v1 = Long.compare(v, 0L);
        if(v1 == 0) {
            return 0L;
        }
        if(v1 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + v).toString());
        }
        try {
            q q0 = a0.k(1);
            int v2 = this.i.read(q0.a, q0.c, ((int)Math.min(v, 0x2000 - q0.c)));
            if(v2 == -1) {
                if(q0.b == q0.c) {
                    a0.i = q0.a();
                    r.a(q0);
                    return -1L;
                }
                return -1L;
            }
            q0.c += v2;
            a0.j += (long)v2;
            return (long)v2;
        label_17:
            if(assertionError0.getCause() == null) {
                throw assertionError0;
            }
        }
        catch(AssertionError assertionError0) {
            goto label_17;
        }
        String s = assertionError0.getMessage();
        if(!(s == null ? false : m.N(s, "getsockname failed"))) {
            throw assertionError0;
        }
        throw new IOException(assertionError0);
    }

    @Override
    public final String toString() {
        return "source(" + this.i + ')';
    }
}

