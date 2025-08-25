package q;

import androidx.lifecycle.q;
import androidx.lifecycle.s;
import java.util.Map.Entry;

public final class c implements Map.Entry {
    public final q i;
    public final s j;
    public c k;
    public c l;

    public c(q q0, s s0) {
        this.i = q0;
        this.j = s0;
    }

    // 去混淆评级： 低(40)
    @Override
    public final boolean equals(Object object0) {
        return object0 == this || object0 instanceof c && this.i.equals(((c)object0).i) && this.j.equals(((c)object0).j);
    }

    @Override
    public final Object getKey() {
        return this.i;
    }

    @Override
    public final Object getValue() {
        return this.j;
    }

    @Override
    public final int hashCode() {
        return this.i.hashCode() ^ this.j.hashCode();
    }

    @Override
    public final Object setValue(Object object0) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    @Override
    public final String toString() {
        return this.i + "=" + this.j;
    }
}

