package h1;

import j..util.Objects;
import java.util.List;

public final class l {
    public m a;
    public k b;
    public List c;

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return l.class == class0 && this.a.equals(((l)object0).a) && Objects.equals(this.b, ((l)object0).b) && this.c.equals(((l)object0).c);
        }
        return false;
    }

    @Override
    public final int hashCode() {
        return Objects.hash(new Object[]{this.a, this.b, this.c});
    }
}

