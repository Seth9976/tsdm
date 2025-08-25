package h1;

import j..util.Objects;

public final class o {
    public Boolean a;
    public Boolean b;
    public Long c;

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return o.class == class0 && this.a.equals(((o)object0).a) && this.b.equals(((o)object0).b) && Objects.equals(this.c, ((o)object0).c);
        }
        return false;
    }

    @Override
    public final int hashCode() {
        return Objects.hash(new Object[]{this.a, this.b, this.c});
    }
}

