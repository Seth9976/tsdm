package f2;

import e2.m;
import e2.n;
import l2.b;

public final class d implements m {
    public final int i;
    public final f j;

    public d(f f0, int v) {
        this.i = v;
        this.j = f0;
        super();
    }

    private final void a(l2.f f0, Object object0) {
    }

    private final void b(l2.f f0, q2.f f1) {
    }

    private final void c(l2.f f0, q2.f f1) {
    }

    private final void d(l2.f f0, q2.f f1) {
    }

    private final void e() {
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h(l2.f f0, b b0, l2.f f1) {
    }

    private final void i(l2.f f0, b b0, l2.f f1) {
    }

    private final void j(l2.f f0, b b0, l2.f f1) {
    }

    @Override  // e2.m
    public final void m() {
    }

    @Override  // e2.m
    public final void n(l2.f f0, q2.f f1) {
    }

    @Override  // e2.m
    public final void o(l2.f f0, b b0, l2.f f1) {
    }

    @Override  // e2.m
    public final n p(l2.f f0) {
        switch(this.i) {
            case 0: {
                String s1 = f0.b();
                if("d1".equals(s1)) {
                    return new c(this, 0);
                }
                return "d2".equals(s1) ? new c(this, 1) : null;
            }
            case 1: {
                return "b".equals(f0.b()) ? new c(this, 2) : null;
            }
            default: {
                String s = f0.b();
                if(!"data".equals(s) && !"filePartClassNames".equals(s)) {
                    return "strings".equals(s) ? new e(this, 1) : null;
                }
                return new e(this, 0);
            }
        }
    }

    @Override  // e2.m
    public final void q(l2.f f0, Object object0) {
        switch(this.i) {
            case 0: {
                String s = f0.b();
                f f1 = this.j;
                if("k".equals(s)) {
                    if(object0 instanceof Integer) {
                        a a0 = (a)a.j.get(((Integer)object0));
                        if(a0 == null) {
                            a0 = a.k;
                        }
                        f1.g = a0;
                        return;
                    }
                }
                else if("mv".equals(s)) {
                    if(object0 instanceof int[]) {
                        f1.a = (int[])object0;
                        return;
                    }
                }
                else if("xs".equals(s)) {
                    if(object0 instanceof String && !((String)object0).isEmpty()) {
                        f1.b = (String)object0;
                        return;
                    }
                }
                else if("xi".equals(s)) {
                    if(object0 instanceof Integer) {
                        f1.c = (int)(((Integer)object0));
                        return;
                    }
                }
                else if("pn".equals(s) && object0 instanceof String && !((String)object0).isEmpty()) {
                    f1.getClass();
                }
                return;
            label_26:
                String s1 = f0.b();
                f f2 = this.j;
                if("version".equals(s1)) {
                    if(object0 instanceof int[]) {
                        f2.a = (int[])object0;
                        return;
                    }
                }
                else if("multifileClassName".equals(s1)) {
                    f2.b = object0 instanceof String ? ((String)object0) : null;
                }
                break;
            }
            case 1: {
                break;
            }
            default: {
                goto label_26;
            }
        }
    }

    @Override  // e2.m
    public final m r(b b0, l2.f f0) {
        switch(this.i) {
            case 0: {
                return null;
            }
            case 1: {
                return null;
            }
            default: {
                return null;
            }
        }
    }
}

