package r0;

import java.io.Serializable;
import java.util.List;

public final class a implements Serializable {
    public final List i;
    public final Boolean j;
    public final String k;
    public final List l;

    public a(List list0, Boolean boolean0, String s, List list1) {
        this.i = list0;
        this.j = boolean0;
        this.k = s;
        this.l = list1;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            if(a.class == class0) {
                List list0 = ((a)object0).i;
                List list1 = this.i;
                if(list1 != null) {
                    if(!list1.equals(list0)) {
                        return false;
                    }
                }
                else if(list0 != null) {
                    return false;
                }
                Boolean boolean0 = ((a)object0).j;
                Boolean boolean1 = this.j;
                if(boolean1 != null) {
                    if(!boolean1.equals(boolean0)) {
                        return false;
                    }
                }
                else if(boolean0 != null) {
                    return false;
                }
                String s = ((a)object0).k;
                String s1 = this.k;
                if(s1 != null) {
                    if(!s1.equals(s)) {
                        return false;
                    }
                }
                else if(s != null) {
                    return false;
                }
                List list2 = ((a)object0).l;
                return this.l == null ? list2 == null : this.l.equals(list2);
            }
        }
        return false;
    }

    @Override
    public final int hashCode() {
        int v = 0;
        int v1 = this.i == null ? 0 : this.i.hashCode();
        int v2 = this.j == null ? 0 : this.j.hashCode();
        int v3 = this.k == null ? 0 : this.k.hashCode();
        List list0 = this.l;
        if(list0 != null) {
            v = list0.hashCode();
        }
        return ((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v;
    }
}

