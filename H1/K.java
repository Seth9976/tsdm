package h1;

import j..util.Objects;

public final class k {
    public String a;
    public String b;

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return k.class == class0 && this.a.equals(((k)object0).a) && Objects.equals(this.b, ((k)object0).b);
        }
        return false;
    }

    @Override
    public final int hashCode() {
        return Objects.hash(new Object[]{this.a, this.b});
    }
}

