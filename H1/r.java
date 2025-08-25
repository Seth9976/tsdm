package h1;

import j..util.Objects;

public final class r {
    public Double a;
    public Double b;
    public Long c;

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return r.class == class0 && Objects.equals(this.a, ((r)object0).a) && Objects.equals(this.b, ((r)object0).b) && this.c.equals(((r)object0).c);
        }
        return false;
    }

    @Override
    public final int hashCode() {
        return Objects.hash(new Object[]{this.a, this.b, this.c});
    }
}

