package v0;

import D0.b;
import java.io.IOException;
import java.io.StringWriter;
import y0.i0;
import y0.m;

public abstract class h {
    public boolean d() {
        throw new UnsupportedOperationException(this.getClass().getSimpleName());
    }

    public final k k() {
        if(!(this instanceof k)) {
            throw new IllegalStateException("Not a JSON Object: " + this);
        }
        return (k)this;
    }

    public String l() {
        throw new UnsupportedOperationException(this.getClass().getSimpleName());
    }

    @Override
    public final String toString() {
        try {
            StringWriter stringWriter0 = new StringWriter();
            b b0 = new b(stringWriter0);
            b0.p = 1;
            i0.z.getClass();
            m.e(b0, this);
            return stringWriter0.toString();
        }
        catch(IOException iOException0) {
            throw new AssertionError(iOException0);
        }
    }
}

