package X2;

import java.util.ArrayList;
import java.util.Map;
import n1.l;
import n1.v;

public final class e {
    public final boolean a;
    public final boolean b;
    public final Long c;
    public final Long d;
    public final Long e;
    public final Long f;
    public final Map g;

    public e(boolean z, boolean z1, Long long0, Long long1, Long long2, Long long3) {
        this.a = z;
        this.b = z1;
        this.c = long0;
        this.d = long1;
        this.e = long2;
        this.f = long3;
        this.g = v.i;
    }

    @Override
    public final String toString() {
        ArrayList arrayList0 = new ArrayList();
        if(this.a) {
            arrayList0.add("isRegularFile");
        }
        if(this.b) {
            arrayList0.add("isDirectory");
        }
        Long long0 = this.c;
        if(long0 != null) {
            arrayList0.add("byteCount=" + long0);
        }
        Long long1 = this.d;
        if(long1 != null) {
            arrayList0.add("createdAt=" + long1);
        }
        Long long2 = this.e;
        if(long2 != null) {
            arrayList0.add("lastModifiedAt=" + long2);
        }
        Long long3 = this.f;
        if(long3 != null) {
            arrayList0.add("lastAccessedAt=" + long3);
        }
        Map map0 = this.g;
        if(!map0.isEmpty()) {
            arrayList0.add("extras=" + map0);
        }
        return l.K(arrayList0, ", ", "FileMetadata(", ")", null, 56);
    }
}

