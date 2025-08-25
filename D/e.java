package D;

import j..util.Objects;
import java.util.List;

public final class e {
    public String a;
    public String b;
    public List c;

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof e ? Objects.equals(this.a, ((e)object0).a) && Objects.equals(this.b, ((e)object0).b) && Objects.equals(this.c, ((e)object0).c) : false;
    }

    @Override
    public final int hashCode() {
        return Objects.hash(new Object[]{this.a, this.b, this.c});
    }
}

