package d2;

import java.util.LinkedHashMap;

public final class q {
    public final LinkedHashMap a;

    public q(int v) {
        if(v != 1) {
            super();
            this.a = new LinkedHashMap();
            return;
        }
        super();
        this.a = new LinkedHashMap(0, 0.75f, true);
    }
}

