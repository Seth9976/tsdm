package k1;

import j..util.Objects;

public final class a {
    public Boolean a;

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return a.class == class0 ? this.a.equals(((a)object0).a) : false;
        }
        return false;
    }

    @Override
    public final int hashCode() {
        return Objects.hash(new Object[]{this.a});
    }
}

