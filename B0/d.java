package B0;

import D0.a;
import D0.b;
import java.sql.Timestamp;
import java.util.Date;
import v0.s;

public final class d extends s {
    public final s a;
    public static final c b;

    static {
        d.b = new c();
    }

    public d(s s0) {
        this.a = s0;
    }

    @Override  // v0.s
    public final Object b(a a0) {
        Date date0 = (Date)this.a.b(a0);
        return date0 != null ? new Timestamp(date0.getTime()) : null;
    }

    @Override  // v0.s
    public final void c(b b0, Object object0) {
        this.a.c(b0, ((Timestamp)object0));
    }
}

