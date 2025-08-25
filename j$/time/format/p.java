package j$.time.format;

import j..time.chrono.t;
import j..time.temporal.i;
import j..time.temporal.k;
import j..time.temporal.q;
import j..util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;

public final class p {
    private p a;
    private final p b;
    private final ArrayList c;
    private final boolean d;
    private int e;
    private static final a f;

    static {
        p.f = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        HashMap hashMap0 = new HashMap();
        hashMap0.put(Character.valueOf('G'), j..time.temporal.a.ERA);
        hashMap0.put(Character.valueOf('y'), j..time.temporal.a.YEAR_OF_ERA);
        hashMap0.put(Character.valueOf('u'), j..time.temporal.a.YEAR);
        hashMap0.put(Character.valueOf('Q'), i.a);
        hashMap0.put(Character.valueOf('q'), i.a);
        hashMap0.put(Character.valueOf('M'), j..time.temporal.a.MONTH_OF_YEAR);
        hashMap0.put(Character.valueOf('L'), j..time.temporal.a.MONTH_OF_YEAR);
        hashMap0.put(Character.valueOf('D'), j..time.temporal.a.DAY_OF_YEAR);
        hashMap0.put(Character.valueOf('d'), j..time.temporal.a.DAY_OF_MONTH);
        hashMap0.put(Character.valueOf('F'), j..time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH);
        hashMap0.put(Character.valueOf('E'), j..time.temporal.a.DAY_OF_WEEK);
        hashMap0.put(Character.valueOf('c'), j..time.temporal.a.DAY_OF_WEEK);
        hashMap0.put(Character.valueOf('e'), j..time.temporal.a.DAY_OF_WEEK);
        hashMap0.put(Character.valueOf('a'), j..time.temporal.a.AMPM_OF_DAY);
        hashMap0.put(Character.valueOf('H'), j..time.temporal.a.HOUR_OF_DAY);
        hashMap0.put(Character.valueOf('k'), j..time.temporal.a.CLOCK_HOUR_OF_DAY);
        hashMap0.put(Character.valueOf('K'), j..time.temporal.a.HOUR_OF_AMPM);
        hashMap0.put(Character.valueOf('h'), j..time.temporal.a.CLOCK_HOUR_OF_AMPM);
        hashMap0.put(Character.valueOf('m'), j..time.temporal.a.MINUTE_OF_HOUR);
        hashMap0.put(Character.valueOf('s'), j..time.temporal.a.SECOND_OF_MINUTE);
        hashMap0.put(Character.valueOf('S'), j..time.temporal.a.NANO_OF_SECOND);
        hashMap0.put(Character.valueOf('A'), j..time.temporal.a.MILLI_OF_DAY);
        hashMap0.put(Character.valueOf('n'), j..time.temporal.a.NANO_OF_SECOND);
        hashMap0.put(Character.valueOf('N'), j..time.temporal.a.NANO_OF_DAY);
        hashMap0.put(Character.valueOf('g'), k.a);
    }

    public p() {
        this.a = this;
        this.c = new ArrayList();
        this.e = -1;
        this.b = null;
        this.d = false;
    }

    private p(p p0) {
        this.a = this;
        this.c = new ArrayList();
        this.e = -1;
        this.b = p0;
        this.d = true;
    }

    public final void a(DateTimeFormatter dateTimeFormatter0) {
        Objects.requireNonNull(dateTimeFormatter0, "formatter");
        this.d(dateTimeFormatter0.f());
    }

    public final void b(j..time.temporal.a a0) {
        g g0 = new g(a0, 0, 9, true, 0);
        Objects.requireNonNull(a0, "field");
        if(!a0.o().g()) {
            throw new IllegalArgumentException("Field must have a fixed set of values: " + a0);
        }
        this.d(g0);
    }

    public final void c() {
        this.d(new h());  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private int d(f f0) {
        Objects.requireNonNull(f0, "pp");
        p p0 = this.a;
        p0.getClass();
        p0.c.add(f0);
        this.a.e = -1;
        return this.a.c.size() - 1;
    }

    public final void e(char c) {
        this.d(new d(c));
    }

    public final void f(String s) {
        Objects.requireNonNull(s, "literal");
        if(!s.isEmpty()) {
            if(s.length() == 1) {
                this.d(new d(s.charAt(0)));
                return;
            }
            this.d(new n(0, s));
        }
    }

    public final void g(String s, String s1) {
        this.d(new j(s, s1));
    }

    public final void h() {
        this.d(j.e);
    }

    public final void i(j..time.temporal.a a0, HashMap hashMap0) {
        Objects.requireNonNull(a0, "field");
        Objects.requireNonNull(hashMap0, "textLookup");
        LinkedHashMap linkedHashMap0 = new LinkedHashMap(hashMap0);
        b b0 = new b(new v(Collections.singletonMap(A.FULL, linkedHashMap0)));
        this.d(new o(a0, A.FULL, b0));
    }

    private void j(j..time.format.i i0) {
        j..time.format.i i2;
        p p0 = this.a;
        int v = p0.e;
        if(v >= 0) {
            j..time.format.i i1 = (j..time.format.i)p0.c.get(v);
            int v1 = i0.c;
            if(i0.b != v1 || i0.d != z.NOT_NEGATIVE) {
                i2 = i1.c();
                p p1 = this.a;
                p1.e = this.d(i0);
            }
            else {
                i2 = i1.d(v1);
                this.d(i0.c());
                this.a.e = v;
            }
            this.a.c.set(v, i2);
            return;
        }
        p0.e = this.d(i0);
    }

    public final void k(q q0, int v) {
        Objects.requireNonNull(q0, "field");
        if(v < 1 || v > 19) {
            throw new IllegalArgumentException("The width must be from 1 to 19 inclusive but was " + v);
        }
        this.j(new j..time.format.i(q0, v, v, z.NOT_NEGATIVE));
    }

    public final void l(q q0, int v, int v1, z z0) {
        if(v == v1 && z0 == z.NOT_NEGATIVE) {
            this.k(q0, v1);
            return;
        }
        Objects.requireNonNull(q0, "field");
        Objects.requireNonNull(z0, "signStyle");
        if(v < 1 || v > 19) {
            throw new IllegalArgumentException("The minimum width must be from 1 to 19 inclusive but was " + v);
        }
        if(v1 < 1 || v1 > 19) {
            throw new IllegalArgumentException("The maximum width must be from 1 to 19 inclusive but was " + v1);
        }
        if(v1 < v) {
            throw new IllegalArgumentException("The maximum width must exceed or equal the minimum width but " + v1 + " < " + v);
        }
        this.j(new j..time.format.i(q0, v, v1, z0));
    }

    public final void m() {
        this.d(new n(1, p.f));
    }

    public final void n() {
        p p0 = this.a;
        if(p0.b == null) {
            throw new IllegalStateException("Cannot call optionalEnd() as there was no previous call to optionalStart()");
        }
        if(p0.c.size() > 0) {
            e e0 = new e(this.a.c, this.a.d);
            this.a = this.a.b;
            this.d(e0);
            return;
        }
        this.a = this.a.b;
    }

    public final void o() {
        this.a.e = -1;
        this.a = new p(this.a);
    }

    public final void p() {
        this.d(m.INSENSITIVE);
    }

    public final void q() {
        this.d(m.SENSITIVE);
    }

    public final void r() {
        this.d(m.LENIENT);
    }

    public final void s() {
        this.d(m.STRICT);
    }

    public final DateTimeFormatter t() {
        return this.v(Locale.getDefault(), y.SMART, null);
    }

    final DateTimeFormatter u(y y0, t t0) {
        return this.v(Locale.getDefault(), y0, t0);
    }

    private DateTimeFormatter v(Locale locale0, y y0, t t0) {
        Objects.requireNonNull(locale0, "locale");
        while(this.a.b != null) {
            this.n();
        }
        return new DateTimeFormatter(new e(this.c, false), locale0, y0, t0);
    }
}

