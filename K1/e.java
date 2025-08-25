package k1;

import j..util.Objects;
import java.util.Map;

public final class e {
    public Boolean a;
    public Boolean b;
    public Map c;

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return e.class == class0 && this.a.equals(((e)object0).a) && this.b.equals(((e)object0).b) && this.c.equals(((e)object0).c);
        }
        return false;
    }

    @Override
    public final int hashCode() {
        return Objects.hash(new Object[]{this.a, this.b, this.c});
    }
}

