package G0;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class p {
    public final String a;
    public final List b;

    public p(String s, List list0) {
        this.a = s;
        if(list0 == null) {
            list0 = new ArrayList();
        }
        this.b = list0;
    }

    public static Object a(Object object0) {
        if(object0 == null) {
            return null;
        }
        if(object0 instanceof List) {
            byte[] arr_b = new byte[((List)object0).size()];
            for(int v = 0; v < ((List)object0).size(); ++v) {
                arr_b[v] = (byte)(((int)(((Integer)((List)object0).get(v)))));
            }
            return arr_b;
        }
        return object0;
    }

    @Override
    public final boolean equals(Object object0) {
        if(object0 instanceof p) {
            String s = this.a;
            if(s != null) {
                if(!s.equals(((p)object0).a)) {
                    return false;
                }
            }
            else if(((p)object0).a != null) {
                return false;
            }
            List list0 = this.b;
            if(list0.size() != ((p)object0).b.size()) {
                return false;
            }
            for(int v = 0; v < list0.size(); ++v) {
                Object object1 = list0.get(v);
                List list1 = ((p)object0).b;
                if(object1 instanceof byte[] && list1.get(v) instanceof byte[]) {
                    if(!Arrays.equals(((byte[])list0.get(v)), ((byte[])list1.get(v)))) {
                        return false;
                    }
                }
                else if(!list0.get(v).equals(list1.get(v))) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final int hashCode() {
        return this.a == null ? 0 : this.a.hashCode();
    }

    @Override
    public final String toString() {
        return this.a + (this.b == null || this.b.isEmpty() ? "" : " " + this.b);
    }
}

