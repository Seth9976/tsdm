package G0;

import H0.a;
import H0.c;
import c1.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public final class l implements Runnable {
    public final int i;
    public final m j;
    public final F0.l k;
    public final e l;

    public l(e e0, m m0, F0.l l0) {
        this.i = 6;
        super();
        this.l = e0;
        this.j = m0;
        this.k = l0;
    }

    public l(m m0, F0.l l0, e e0, int v) {
        this.i = v;
        this.j = m0;
        this.k = l0;
        this.l = e0;
        super();
    }

    public l(m m0, e e0, F0.l l0) {
        this.i = 3;
        super();
        this.j = m0;
        this.l = e0;
        this.k = l0;
    }

    // This method was un-flattened
    @Override
    public final void run() {
        m m0 = this.j;
        F0.l l0 = this.k;
        e e0 = this.l;
        switch(this.i) {
            case 0: {
                c c0 = new c(m0, l0);
                e0.l(c0, new b(e0, c0, 0));
                return;
            }
            case 1: {
                c c1 = new c(m0, l0);
                e0.l(c1, new b(e0, c1, 3));
                return;
            }
            case 2: {
                c c2 = new c(m0, l0);
                e0.l(c2, new b(e0, c2, 1));
                return;
            }
            case 3: {
                String s1 = (String)m0.a("locale");
                try {
                    e0.i.setLocale(Locale.forLanguageTag(s1));
                    l0.b(null);
                }
                catch(Exception exception0) {
                    l0.a("sqlite_error", "Error calling setLocale: " + exception0.getMessage(), null);
                }
                return;
            }
            case 4: {
                c c3 = new c(m0, l0);
                e0.l(c3, new b(e0, c3, 4));
                return;
            }
            case 5: {
                c c4 = new c(m0, l0);
                e0.l(c4, new b(e0, c4, 2));
                return;
            }
            default: {
                Object object0 = m0.a("noResult");
                boolean z = Boolean.TRUE.equals(object0);
                Object object1 = m0.a("continueOnError");
                boolean z1 = Boolean.TRUE.equals(object1);
                List list0 = (List)m0.a("operations");
                ArrayList arrayList0 = new ArrayList();
                for(Object object2: list0) {
                    a a0 = new a(((Map)object2), z);
                    String s = a0.H();
                    s.getClass();
                    A2.m m1 = a0.o;
                    switch(s) {
                        case "execute": {
                            if(e0.g(a0)) {
                                a0.d(null);
                                a0.p0(arrayList0);
                                continue;
                            }
                            else {
                                if(z1) {
                                    a0.o0(arrayList0);
                                    continue;
                                }
                                l0.a(((String)m1.k), ((String)m1.l), ((HashMap)m1.m));
                                return;
                            }
                            goto label_29;
                        }
                        case "insert": {
                        label_29:
                            if(e0.d(a0)) {
                                a0.p0(arrayList0);
                                continue;
                            }
                            else {
                                if(z1) {
                                    a0.o0(arrayList0);
                                    continue;
                                }
                                l0.a(((String)m1.k), ((String)m1.l), ((HashMap)m1.m));
                                return;
                            }
                            goto label_37;
                        }
                        case "query": {
                        label_45:
                            if(e0.e(a0)) {
                                a0.p0(arrayList0);
                                continue;
                            }
                            if(z1) {
                                break;
                            }
                            l0.a(((String)m1.k), ((String)m1.l), ((HashMap)m1.m));
                            return;
                        }
                        case "update": {
                        label_37:
                            if(e0.f(a0)) {
                                a0.p0(arrayList0);
                                continue;
                            }
                            else {
                                if(z1) {
                                    a0.o0(arrayList0);
                                    continue;
                                }
                                l0.a(((String)m1.k), ((String)m1.l), ((HashMap)m1.m));
                                return;
                            }
                            goto label_45;
                        }
                        default: {
                            l0.a("bad_param", "Batch method \'" + s + "\' not supported", null);
                            return;
                        }
                    }
                    a0.o0(arrayList0);
                }
                if(z) {
                    l0.b(null);
                    return;
                }
                l0.b(arrayList0);
            }
        }
    }
}

