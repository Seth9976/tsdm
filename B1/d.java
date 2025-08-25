package b1;

import A2.m;
import P.i;
import U0.b;
import c1.x;
import java.util.Locale;

public final class d {
    public int a;
    public int b;
    public boolean c;
    public final m d;

    public d(b b0) {
        m m0 = new m(b0, "flutter/lifecycle", x.b, null, 9);
        super();
        this.a = 0;
        this.b = 0;
        this.c = true;
        this.d = m0;
    }

    public final void a(int v, boolean z) {
        String s;
        int v4;
        int v1 = this.a;
        if(v1 != v || z != this.c) {
            if(v == 0 && v1 == 0) {
                this.c = z;
                return;
            }
            int v2 = i.b(v);
            if(v2 == 0) {
                v4 = v;
            }
            else {
                int v3 = 3;
                switch(v2) {
                    case 1: {
                        if(z) {
                            v3 = 2;
                        }
                        v4 = v3;
                        break;
                    }
                    case 2: 
                    case 3: {
                        v4 = v;
                        break;
                    }
                    default: {
                        v4 = v2 == 4 ? v : 0;
                    }
                }
            }
            this.a = v;
            this.c = z;
            if(v4 != this.b) {
                StringBuilder stringBuilder0 = new StringBuilder("AppLifecycleState.");
                switch(v4) {
                    case 1: {
                        s = "DETACHED";
                        break;
                    }
                    case 2: {
                        s = "RESUMED";
                        break;
                    }
                    case 3: {
                        s = "INACTIVE";
                        break;
                    }
                    case 4: {
                        s = "HIDDEN";
                        break;
                    }
                    case 5: {
                        s = "PAUSED";
                        break;
                    }
                    default: {
                        throw null;
                    }
                }
                stringBuilder0.append(s.toLowerCase(Locale.ROOT));
                this.d.g(stringBuilder0.toString(), null);
                this.b = v4;
            }
        }
    }
}

