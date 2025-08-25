package y0;

import D0.a;
import d2.b;
import j..util.Objects;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import v0.s;
import x0.i;

public final class h extends s {
    public final g a;
    public final ArrayList b;
    public static final e c;

    static {
        h.c = new e();
    }

    public h(g g0) {
        ArrayList arrayList0 = new ArrayList();
        this.b = arrayList0;
        Objects.requireNonNull(g0);
        this.a = g0;
        Locale locale0 = Locale.US;
        arrayList0.add(DateFormat.getDateTimeInstance(2, 2, locale0));
        if(!Locale.getDefault().equals(locale0)) {
            arrayList0.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if(i.a >= 9) {
            arrayList0.add(new SimpleDateFormat("MMM d, yyyy h:mm:ss a", locale0));
        }
    }

    @Override  // v0.s
    public final Object b(a a0) {
        Date date0;
        if(a0.y() == 9) {
            a0.u();
            return null;
        }
        String s = a0.w();
        synchronized(this.b) {
            for(Object object0: this.b) {
                DateFormat dateFormat0 = (DateFormat)object0;
                TimeZone timeZone0 = dateFormat0.getTimeZone();
                try {
                    date0 = dateFormat0.parse(s);
                }
                catch(ParseException unused_ex) {
                    dateFormat0.setTimeZone(timeZone0);
                    continue;
                }
                finally {
                    dateFormat0.setTimeZone(timeZone0);
                }
                return this.a.a(date0);
            }
        }
        try {
            date0 = z0.a.b(s, new ParsePosition(0));
            return this.a.a(date0);
        }
        catch(ParseException parseException0) {
            StringBuilder stringBuilder0 = b.h("Failed parsing \'", s, "\' as Date; at path ");
            stringBuilder0.append(a0.k());
            throw new v0.i(stringBuilder0.toString(), parseException0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V
        }
    }

    @Override  // v0.s
    public final void c(D0.b b0, Object object0) {
        String s;
        if(((Date)object0) == null) {
            b0.j();
            return;
        }
        DateFormat dateFormat0 = (DateFormat)this.b.get(0);
        synchronized(this.b) {
            s = dateFormat0.format(((Date)object0));
        }
        b0.s(s);
    }

    @Override
    public final String toString() {
        DateFormat dateFormat0 = (DateFormat)this.b.get(0);
        return dateFormat0 instanceof SimpleDateFormat ? "DefaultDateTypeAdapter(" + ((SimpleDateFormat)dateFormat0).toPattern() + ')' : "DefaultDateTypeAdapter(" + dateFormat0.getClass().getSimpleName() + ')';
    }
}

