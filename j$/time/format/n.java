package j$.time.format;

import j..time.ZoneId;
import j..time.c;
import j..time.temporal.a;
import j..time.z;
import java.text.ParsePosition;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.Set;

final class n implements f {
    public final int a;
    private final Object b;
    private static volatile AbstractMap.SimpleImmutableEntry c;
    private static volatile AbstractMap.SimpleImmutableEntry d;

    public n(int v, Object object0) {
        this.a = v;
        this.b = object0;
        super();
    }

    private static int a(q q0, CharSequence charSequence0, int v, int v1, j j0) {
        String s = charSequence0.subSequence(v, v1).toString().toUpperCase();
        if(v1 >= charSequence0.length()) {
            q0.m(ZoneId.of(s));
            return v1;
        }
        if(charSequence0.charAt(v1) != 0x30 && !q0.a(charSequence0.charAt(v1), 'Z')) {
            q q1 = q0.c();
            int v2 = j0.q(q1, charSequence0, v1);
            try {
                if(v2 < 0) {
                    if(j0 == j.e) {
                        return ~v;
                    }
                    q0.m(ZoneId.of(s));
                    return v1;
                }
                q0.m(ZoneId.U(s, z.c0(((int)(((long)q1.i(a.OFFSET_SECONDS)))))));
                return v2;
            }
            catch(c unused_ex) {
                return ~v;
            }
        }
        q0.m(ZoneId.of(s));
        return v1;
    }

    @Override  // j$.time.format.f
    public final boolean o(t t0, StringBuilder stringBuilder0) {
        if(this.a != 0) {
            ZoneId zoneId0 = (ZoneId)t0.f(((j..time.format.a)this.b));
            if(zoneId0 == null) {
                return false;
            }
            stringBuilder0.append(zoneId0.n());
            return true;
        }
        stringBuilder0.append(((String)this.b));
        return true;
    }

    @Override  // j$.time.format.f
    public final int q(q q0, CharSequence charSequence0, int v) {
        if(this.a != 0) {
            int v1 = charSequence0.length();
            if(v > v1) {
                throw new IndexOutOfBoundsException();
            }
            if(v != v1) {
                int v2 = charSequence0.charAt(v);
                if(v2 == 43 || v2 == 45) {
                    return n.a(q0, charSequence0, v, v, j.e);
                }
                if(v1 >= v + 2) {
                    int v3 = charSequence0.charAt(v + 1);
                    if(q0.a(((char)v2), 'U') && q0.a(((char)v3), 'T')) {
                        return v1 < v + 3 || !q0.a(charSequence0.charAt(v + 2), 'C') ? n.a(q0, charSequence0, v, v + 2, j.f) : n.a(q0, charSequence0, v, v + 3, j.f);
                    }
                    if(q0.a(((char)v2), 'G') && v1 >= v + 3 && q0.a(((char)v3), 'M') && q0.a(charSequence0.charAt(v + 2), 'T')) {
                        if(v1 >= v + 4 && q0.a(charSequence0.charAt(v + 3), '0')) {
                            q0.m(ZoneId.of("GMT0"));
                            return v + 4;
                        }
                        return n.a(q0, charSequence0, v, v + 3, j.f);
                    }
                }
                Set set0 = j..time.zone.j.a();
                int v4 = set0.size();
                AbstractMap.SimpleImmutableEntry abstractMap$SimpleImmutableEntry0 = q0.j() ? n.c : n.d;
                if(abstractMap$SimpleImmutableEntry0 == null || ((int)(((Integer)abstractMap$SimpleImmutableEntry0.getKey()))) != v4) {
                    synchronized(this) {
                        abstractMap$SimpleImmutableEntry0 = q0.j() ? n.c : n.d;
                        if(abstractMap$SimpleImmutableEntry0 == null || ((int)(((Integer)abstractMap$SimpleImmutableEntry0.getKey()))) != v4) {
                            abstractMap$SimpleImmutableEntry0 = new AbstractMap.SimpleImmutableEntry(v4, l.e(set0, q0));
                            if(q0.j()) {
                                n.c = abstractMap$SimpleImmutableEntry0;
                            }
                            else {
                                n.d = abstractMap$SimpleImmutableEntry0;
                            }
                        }
                    }
                }
                l l0 = (l)abstractMap$SimpleImmutableEntry0.getValue();
                ParsePosition parsePosition0 = new ParsePosition(v);
                String s = l0.c(charSequence0, parsePosition0);
                if(s != null) {
                    q0.m(ZoneId.of(s));
                    return parsePosition0.getIndex();
                }
                else if(q0.a(((char)v2), 'Z')) {
                    q0.m(z.f);
                    return v + 1;
                }
            }
            return ~v;
        }
        if(v > charSequence0.length() || v < 0) {
            throw new IndexOutOfBoundsException();
        }
        String s1 = (String)this.b;
        return q0.r(charSequence0, v, s1, 0, s1.length()) ? s1.length() + v : ~v;
    }

    @Override
    public final String toString() {
        return this.a == 0 ? "\'" + ((String)this.b).replace("\'", "\'\'") + "\'" : "ZoneRegionId()";
    }
}

