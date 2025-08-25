package m2;

import java.io.IOException;

public final class r extends IOException {
    public a i;

    public r(String s) {
        super(s);
        this.i = null;
    }

    public static r a() {
        return new r("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.");
    }
}

