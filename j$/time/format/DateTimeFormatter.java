package j$.time.format;

import j..time.c;
import j..time.chrono.m;
import j..time.chrono.t;
import j..time.h;
import j..time.temporal.TemporalAccessor;
import j..time.temporal.a;
import j..time.temporal.i;
import j..util.Objects;
import java.io.IOException;
import java.text.ParsePosition;
import java.util.HashMap;
import java.util.Locale;

public final class DateTimeFormatter {
    public static final DateTimeFormatter ISO_LOCAL_DATE_TIME;
    private final e a;
    private final Locale b;
    private final w c;
    private final y d;
    private final t e;
    public static final DateTimeFormatter f;
    public static final DateTimeFormatter g;

    static {
        p p0 = new p();
        p0.l(a.YEAR, 4, 10, z.EXCEEDS_PAD);
        p0.e('-');
        p0.k(a.MONTH_OF_YEAR, 2);
        p0.e('-');
        p0.k(a.DAY_OF_MONTH, 2);
        DateTimeFormatter dateTimeFormatter0 = p0.u(y.STRICT, t.d);
        DateTimeFormatter.f = dateTimeFormatter0;
        p p1 = new p();
        p1.p();
        p1.a(dateTimeFormatter0);
        p1.h();
        p1.u(y.STRICT, t.d);
        p p2 = new p();
        p2.p();
        p2.a(dateTimeFormatter0);
        p2.o();
        p2.h();
        p2.u(y.STRICT, t.d);
        p p3 = new p();
        p3.k(a.HOUR_OF_DAY, 2);
        p3.e(':');
        p3.k(a.MINUTE_OF_HOUR, 2);
        p3.o();
        p3.e(':');
        p3.k(a.SECOND_OF_MINUTE, 2);
        p3.o();
        p3.b(a.NANO_OF_SECOND);
        DateTimeFormatter dateTimeFormatter1 = p3.u(y.STRICT, null);
        p p4 = new p();
        p4.p();
        p4.a(dateTimeFormatter1);
        p4.h();
        p4.u(y.STRICT, null);
        p p5 = new p();
        p5.p();
        p5.a(dateTimeFormatter1);
        p5.o();
        p5.h();
        p5.u(y.STRICT, null);
        p p6 = new p();
        p6.p();
        p6.a(dateTimeFormatter0);
        p6.e('T');
        p6.a(dateTimeFormatter1);
        DateTimeFormatter dateTimeFormatter2 = p6.u(y.STRICT, t.d);
        DateTimeFormatter.ISO_LOCAL_DATE_TIME = dateTimeFormatter2;
        p p7 = new p();
        p7.p();
        p7.a(dateTimeFormatter2);
        p7.r();
        p7.h();
        p7.s();
        DateTimeFormatter dateTimeFormatter3 = p7.u(y.STRICT, t.d);
        p p8 = new p();
        p8.a(dateTimeFormatter3);
        p8.o();
        p8.e('[');
        p8.q();
        p8.m();
        p8.e(']');
        p8.u(y.STRICT, t.d);
        p p9 = new p();
        p9.a(dateTimeFormatter2);
        p9.o();
        p9.h();
        p9.o();
        p9.e('[');
        p9.q();
        p9.m();
        p9.e(']');
        p9.u(y.STRICT, t.d);
        p p10 = new p();
        p10.p();
        p10.l(a.YEAR, 4, 10, z.EXCEEDS_PAD);
        p10.e('-');
        p10.k(a.DAY_OF_YEAR, 3);
        p10.o();
        p10.h();
        p10.u(y.STRICT, t.d);
        p p11 = new p();
        p11.p();
        p11.l(i.c, 4, 10, z.EXCEEDS_PAD);
        p11.f("-W");
        p11.k(i.b, 2);
        p11.e('-');
        p11.k(a.DAY_OF_WEEK, 1);
        p11.o();
        p11.h();
        p11.u(y.STRICT, t.d);
        p p12 = new p();
        p12.p();
        p12.c();
        DateTimeFormatter.g = p12.u(y.STRICT, null);
        p p13 = new p();
        p13.p();
        p13.k(a.YEAR, 4);
        p13.k(a.MONTH_OF_YEAR, 2);
        p13.k(a.DAY_OF_MONTH, 2);
        p13.o();
        p13.r();
        p13.g("+HHMMss", "Z");
        p13.s();
        p13.u(y.STRICT, t.d);
        HashMap hashMap0 = new HashMap();
        hashMap0.put(1L, "Mon");
        hashMap0.put(2L, "Tue");
        hashMap0.put(3L, "Wed");
        hashMap0.put(4L, "Thu");
        hashMap0.put(5L, "Fri");
        hashMap0.put(6L, "Sat");
        hashMap0.put(7L, "Sun");
        HashMap hashMap1 = new HashMap();
        hashMap1.put(1L, "Jan");
        hashMap1.put(2L, "Feb");
        hashMap1.put(3L, "Mar");
        hashMap1.put(4L, "Apr");
        hashMap1.put(5L, "May");
        hashMap1.put(6L, "Jun");
        hashMap1.put(7L, "Jul");
        hashMap1.put(8L, "Aug");
        hashMap1.put(9L, "Sep");
        hashMap1.put(10L, "Oct");
        hashMap1.put(11L, "Nov");
        hashMap1.put(12L, "Dec");
        p p14 = new p();
        p14.p();
        p14.r();
        p14.o();
        p14.i(a.DAY_OF_WEEK, hashMap0);
        p14.f(", ");
        p14.n();
        p14.l(a.DAY_OF_MONTH, 1, 2, z.NOT_NEGATIVE);
        p14.e(' ');
        p14.i(a.MONTH_OF_YEAR, hashMap1);
        p14.e(' ');
        p14.k(a.YEAR, 4);
        p14.e(' ');
        p14.k(a.HOUR_OF_DAY, 2);
        p14.e(':');
        p14.k(a.MINUTE_OF_HOUR, 2);
        p14.o();
        p14.e(':');
        p14.k(a.SECOND_OF_MINUTE, 2);
        p14.n();
        p14.e(' ');
        p14.g("+HHMM", "GMT");
        p14.u(y.SMART, t.d);
    }

    DateTimeFormatter(e e0, Locale locale0, y y0, t t0) {
        this.a = (e)Objects.requireNonNull(e0, "printerParser");
        this.b = (Locale)Objects.requireNonNull(locale0, "locale");
        this.c = (w)Objects.requireNonNull(w.a, "decimalStyle");
        this.d = (y)Objects.requireNonNull(y0, "resolverStyle");
        this.e = t0;
    }

    public final m a() {
        return this.e;
    }

    public final w b() {
        return this.c;
    }

    public final Locale c() {
        return this.b;
    }

    public final Object d(CharSequence charSequence0, h h0) {
        Objects.requireNonNull(charSequence0, "text");
        Objects.requireNonNull(h0, "query");
        try {
            return ((x)this.e(charSequence0)).B(h0);
        }
        catch(r r0) {
            throw r0;
        }
        catch(RuntimeException runtimeException0) {
            throw new r("Text \'" + (charSequence0.length() <= 0x40 ? charSequence0.toString() : charSequence0.subSequence(0, 0x40).toString() + "...") + "\' could not be parsed: " + runtimeException0.getMessage(), runtimeException0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V
        }
    }

    private TemporalAccessor e(CharSequence charSequence0) {
        ParsePosition parsePosition0 = new ParsePosition(0);
        Objects.requireNonNull(charSequence0, "text");
        Objects.requireNonNull(parsePosition0, "position");
        q q0 = new q(this);
        int v = parsePosition0.getIndex();
        int v1 = this.a.q(q0, charSequence0, v);
        if(v1 < 0) {
            parsePosition0.setErrorIndex(~v1);
            q0 = null;
        }
        else {
            parsePosition0.setIndex(v1);
        }
        if(q0 != null && parsePosition0.getErrorIndex() < 0 && parsePosition0.getIndex() >= charSequence0.length()) {
            return q0.s(this.d);
        }
        String s = charSequence0.length() <= 0x40 ? charSequence0.toString() : charSequence0.subSequence(0, 0x40).toString() + "...";
        if(parsePosition0.getErrorIndex() >= 0) {
            int v2 = parsePosition0.getErrorIndex();
            parsePosition0.getErrorIndex();
            throw new r("Text \'" + s + "\' could not be parsed at index " + v2, charSequence0);
        }
        int v3 = parsePosition0.getIndex();
        parsePosition0.getIndex();
        throw new r("Text \'" + s + "\' could not be parsed, unparsed text found at index " + v3, charSequence0);
    }

    final e f() {
        return this.a.a();
    }

    public String format(TemporalAccessor temporalAccessor0) {
        StringBuilder stringBuilder0 = new StringBuilder(0x20);
        Objects.requireNonNull(temporalAccessor0, "temporal");
        Objects.requireNonNull(stringBuilder0, "appendable");
        try {
            j..time.format.t t0 = new j..time.format.t(temporalAccessor0, this);
            this.a.o(t0, stringBuilder0);
            return stringBuilder0.toString();
        }
        catch(IOException iOException0) {
            throw new c(iOException0.getMessage(), iOException0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V
        }
    }

    @Override
    public final String toString() {
        String s = this.a.toString();
        return s.startsWith("[") ? s : s.substring(1, s.length() - 1);
    }
}

