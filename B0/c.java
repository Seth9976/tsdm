package B0;

import C0.a;
import java.sql.Timestamp;
import java.util.Date;
import v0.e;
import v0.s;
import v0.t;

public class c implements t {
    @Override  // v0.t
    public final s create(e e0, a a0) {
        if(a0.a == Timestamp.class) {
            e0.getClass();
            return new d(e0.c(new a(Date.class)));
        }
        return null;
    }
}

