package j$.time.format;

import j..time.ZoneId;
import j..time.chrono.m;
import j..time.chrono.t;
import j..time.temporal.TemporalAccessor;
import j..time.temporal.a;
import j..util.Objects;
import java.util.ArrayList;
import java.util.Locale;

final class q {
    private DateTimeFormatter a;
    private boolean b;
    private boolean c;
    private final ArrayList d;

    q(DateTimeFormatter dateTimeFormatter0) {
        this.b = true;
        this.c = true;
        ArrayList arrayList0 = new ArrayList();
        this.d = arrayList0;
        this.a = dateTimeFormatter0;
        arrayList0.add(new x());
    }

    // 去混淆评级： 低(20)
    final boolean a(char c, char c1) {
        return this.b ? c == c1 : q.b(c, c1);
    }

    static boolean b(char c, char c1) {
        return c == c1 || Character.toUpperCase(c) == Character.toUpperCase(c1) || Character.toLowerCase(c) == Character.toLowerCase(c1);
    }

    final q c() {
        q q0 = new q(this.a);
        q0.b = this.b;
        q0.c = this.c;
        return q0;
    }

    private x d() {
        return (x)this.d.get(this.d.size() - 1);
    }

    final void e(boolean z) {
        ArrayList arrayList0 = this.d;
        if(z) {
            arrayList0.remove(arrayList0.size() - 2);
            return;
        }
        arrayList0.remove(arrayList0.size() - 1);
    }

    final w f() {
        return this.a.b();
    }

    final m g() {
        m m0 = this.d().c;
        if(m0 == null) {
            m0 = this.a.a();
            if(m0 == null) {
                return t.d;
            }
        }
        return m0;
    }

    final Locale h() {
        return this.a.c();
    }

    final Long i(a a0) {
        return (Long)this.d().a.get(a0);
    }

    final boolean j() {
        return this.b;
    }

    final boolean k() {
        return this.c;
    }

    final void l(boolean z) {
        this.b = z;
    }

    final void m(ZoneId zoneId0) {
        Objects.requireNonNull(zoneId0, "zone");
        this.d().b = zoneId0;
    }

    final int n(j..time.temporal.q q0, long v, int v1, int v2) {
        Objects.requireNonNull(q0, "field");
        Long long0 = (Long)this.d().a.put(q0, v);
        return long0 == null || ((long)long0) == v ? v2 : ~v1;
    }

    final void o() {
        this.d().d = true;
    }

    final void p(boolean z) {
        this.c = z;
    }

    final void q() {
        x x0 = this.d();
        x0.getClass();
        x x1 = new x();
        x1.a.putAll(x0.a);
        x1.b = x0.b;
        x1.c = x0.c;
        x1.d = x0.d;
        this.d.add(x1);
    }

    final boolean r(CharSequence charSequence0, int v, CharSequence charSequence1, int v1, int v2) {
        if(v + v2 <= charSequence0.length() && v1 + v2 <= charSequence1.length()) {
            if(this.b) {
                for(int v3 = 0; v3 < v2; ++v3) {
                    if(charSequence0.charAt(v + v3) != charSequence1.charAt(v1 + v3)) {
                        return false;
                    }
                }
            }
            else {
                for(int v4 = 0; v4 < v2; ++v4) {
                    int v5 = charSequence0.charAt(v + v4);
                    int v6 = charSequence1.charAt(v1 + v4);
                    if(v5 != v6 && Character.toUpperCase(((char)v5)) != Character.toUpperCase(((char)v6)) && Character.toLowerCase(((char)v5)) != Character.toLowerCase(((char)v6))) {
                        return false;
                    }
                }
            }
            return true;
        }
        return false;
    }

    final TemporalAccessor s(y y0) {
        TemporalAccessor temporalAccessor0 = this.d();
        temporalAccessor0.c = this.g();
        ZoneId zoneId0 = temporalAccessor0.b;
        if(zoneId0 == null) {
            this.a.getClass();
            zoneId0 = null;
        }
        temporalAccessor0.b = zoneId0;
        ((x)temporalAccessor0).m(y0);
        return temporalAccessor0;
    }

    // 去混淆评级： 低(20)
    @Override
    public final String toString() {
        return "{},null";
    }
}

