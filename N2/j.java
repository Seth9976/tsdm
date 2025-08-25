package n2;

import E1.s;
import z1.i;

public final class j {
    public Object a;
    public final k b;

    public j(Object object0, k k0) {
        this.b = k0;
        this.a = object0;
    }

    public final Object a(s s0, Object object0) {
        i.e(s0, "property");
        return this.a;
    }

    public final void b(s s0, Object object0) {
        i.e(s0, "property");
        if(this.b.a) {
            throw new IllegalStateException("Cannot modify readonly DescriptorRendererOptions");
        }
        this.a = object0;
    }

    @Override
    public final String toString() {
        return "ObservableProperty(value=" + this.a + ')';
    }
}

