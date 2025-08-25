package B0;

import java.sql.Time;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.TimeZone;
import v0.e;
import v0.i;
import v0.s;
import v0.t;

public final class b extends s {
    public class a implements t {
        public a() {
            super();
        }

        @Override  // v0.t
        public final s create(e e0, C0.a a0) {
            return a0.a == Time.class ? new b(0) : null;
        }
    }

    public final SimpleDateFormat a;
    public static final a b;

    static {
        b.b = new a();
    }

    private b() {
        this.a = new SimpleDateFormat("hh:mm:ss a");
    }

    public b(int v) {
    }

    @Override  // v0.s
    public final Object b(D0.a a0) {
        Time time0;
        if(a0.y() == 9) {
            a0.u();
            return null;
        }
        String s = a0.w();
        synchronized(this) {
            TimeZone timeZone0 = this.a.getTimeZone();
            try {
                try {
                    time0 = new Time(this.a.parse(s).getTime());
                }
                catch(ParseException parseException0) {
                    throw new i("Failed parsing \'" + s + "\' as SQL Time; at path " + a0.k(), parseException0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V
                }
            }
            catch(Throwable throwable0) {
                this.a.setTimeZone(timeZone0);
                throw throwable0;
            }
            this.a.setTimeZone(timeZone0);
            return time0;
        }
    }

    @Override  // v0.s
    public final void c(D0.b b0, Object object0) {
        String s;
        if(((Time)object0) == null) {
            b0.j();
            return;
        }
        synchronized(this) {
            s = this.a.format(((Time)object0));
        }
        b0.s(s);
    }
}

