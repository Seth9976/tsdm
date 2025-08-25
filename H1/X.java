package h1;

import j..util.Objects;

public final class x {
    public Long a;

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return x.class == class0 ? Objects.equals(this.a, ((x)object0).a) : false;
        }
        return false;
    }

    @Override
    public final int hashCode() {
        return Objects.hash(new Object[]{this.a});
    }
}

