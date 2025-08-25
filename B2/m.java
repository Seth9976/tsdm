package B2;

import E.h;
import S0.x;

public final class m {
    public final int a;
    public boolean b;
    public final Object c;

    public m(h h0, boolean z) {
        this.a = 1;
        super();
        this.c = h0;
        this.b = z;
    }

    public m(x x0) {
        this.a = 2;
        super();
        this.c = x0;
        this.b = false;
    }

    public m(Object object0, boolean z, int v) {
        this.a = v;
        this.c = object0;
        this.b = z;
        super();
    }

    public boolean a() {
        return this.b;
    }

    public boolean b(CharSequence charSequence0, int v) {
        if(charSequence0 != null && v >= 0 && charSequence0.length() - v >= 0) {
            if(((h)this.c) == null) {
                return this.a();
            }
            int v2 = 2;
            for(int v1 = 0; v1 < v && v2 == 2; ++v1) {
                switch(Character.getDirectionality(charSequence0.charAt(v1))) {
                    case 0: 
                    case 14: 
                    case 15: {
                        v2 = 1;
                        break;
                    }
                    case 1: 
                    case 2: 
                    case 16: 
                    case 17: {
                        v2 = 0;
                        break;
                    }
                    default: {
                        v2 = 2;
                    }
                }
            }
            switch(v2) {
                case 0: {
                    return true;
                }
                case 1: {
                    return false;
                }
                default: {
                    return this.a();
                }
            }
        }
        throw new IllegalArgumentException();
    }

    public void c(boolean z) {
        if(this.b) {
            throw new IllegalStateException("The onKeyEventHandledCallback should be called exactly once.");
        }
        this.b = true;
        x x0 = (x)this.c;
        int v = x0.b - 1;
        x0.b = v;
        int v1 = z | x0.c;
        x0.c = v1;
        if(v == 0 && v1 == 0) {
            x0.d.K(x0.a);
        }
    }

    @Override
    public String toString() {
        if(this.a != 0) {
            return super.toString();
        }
        return this.b ? "FALL_THROUGH" : String.valueOf(this.c);
    }
}

