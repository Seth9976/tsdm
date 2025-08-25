package z1;

import java.io.Serializable;

public final class q implements Serializable {
    public int i;

    @Override
    public final String toString() {
        return String.valueOf(this.i);
    }
}

