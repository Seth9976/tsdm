package Z2;

import java.io.IOException;
import java.io.Serializable;

public final class e extends IOException {
    public final Serializable i;
    public static final int j;

    public e(IOException iOException0, Serializable serializable0) {
        super(iOException0.getMessage(), iOException0);
        this.i = serializable0;
    }

    public final IOException a() {
        synchronized(this) {
        }
        return (IOException)super.getCause();
    }

    @Override
    public final Throwable getCause() {
        return this.a();
    }
}

