package T1;

import java.lang.reflect.Field;
import java.lang.reflect.Member;
import z1.i;

public final class u extends w {
    public final Field a;

    public u(Field field0) {
        i.e(field0, "member");
        super();
        this.a = field0;
    }

    @Override  // T1.w
    public final Member b() {
        return this.a;
    }
}

