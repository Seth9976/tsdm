package o3;

import java.util.ArrayList;

public final class a {
    public final ArrayList a;

    public a(int v, String s) {
        this.a = new ArrayList(1);
    }

    public final boolean a(int v) {
        synchronized(this) {
            if(this.a.size() >= 0x100) {
                return false;
            }
            this.a.add(v);
            return true;
        }
    }
}

