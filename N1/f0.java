package N1;

import z1.i;

public abstract class f0 {
    public final String a;
    public final boolean b;

    public f0(String s, boolean z) {
        this.a = s;
        this.b = z;
    }

    public Integer a(f0 f00) {
        i.e(f00, "visibility");
        if(this == f00) {
            return 0;
        }
        Integer integer0 = (Integer)e0.a.get(this);
        Integer integer1 = (Integer)e0.a.get(f00);
        return integer0 == null || integer1 == null || integer0.equals(integer1) ? null : ((int)(((int)integer0) - ((int)integer1)));
    }

    public String b() {
        return this.a;
    }

    public f0 c() {
        return this;
    }

    @Override
    public final String toString() {
        return this.b();
    }
}

