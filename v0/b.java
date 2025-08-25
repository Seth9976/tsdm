package v0;

import D0.a;

public final class b extends s {
    public final int a;

    public b(int v) {
        this.a = v;
        super();
    }

    @Override  // v0.s
    public final Object b(a a0) {
        switch(this.a) {
            case 0: {
                if(a0.y() == 9) {
                    a0.u();
                    return null;
                }
                return a0.p();
            }
            case 1: {
                if(a0.y() == 9) {
                    a0.u();
                    return null;
                }
                return (float)a0.p();
            }
            default: {
                a0.E();
                return null;
            }
        }
    }

    @Override  // v0.s
    public final void c(D0.b b0, Object object0) {
        switch(this.a) {
            case 0: {
                if(((Number)object0) == null) {
                    b0.j();
                    return;
                }
                double f = ((Number)object0).doubleValue();
                e.a(f);
                b0.o(f);
                return;
            }
            case 1: {
                Number number0 = (Number)object0;
                if(number0 == null) {
                    b0.j();
                    return;
                }
                float f1 = number0.floatValue();
                e.a(f1);
                if(!(number0 instanceof Float)) {
                    number0 = f1;
                }
                b0.r(number0);
                return;
            }
            default: {
                b0.j();
            }
        }
    }

    @Override
    public String toString() {
        return this.a == 2 ? "AnonymousOrNonStaticLocalClassAdapter" : super.toString();
    }
}

