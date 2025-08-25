package B0;

import java.sql.Timestamp;
import java.util.Date;
import y0.g;

public final class e extends g {
    public final int b;

    public e(Class class0, int v) {
        this.b = v;
        super(class0);
    }

    @Override  // y0.g
    public final Date a(Date date0) {
        return this.b != 0 ? new Timestamp(date0.getTime()) : new java.sql.Date(date0.getTime());
    }
}

