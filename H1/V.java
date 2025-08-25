package h1;

import j..util.Objects;

public final class v {
    public w a;
    public u b;

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return v.class == class0 && this.a.equals(((v)object0).a) && Objects.equals(this.b, ((v)object0).b);
        }
        return false;
    }

    @Override
    public final int hashCode() {
        return Objects.hash(new Object[]{this.a, this.b});
    }
}

