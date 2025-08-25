package n1;

import java.util.RandomAccess;
import z1.i;

public final class k extends d implements RandomAccess {
    public final int[] i;

    public k(int[] arr_v) {
        this.i = arr_v;
    }

    @Override  // n1.d
    public final boolean contains(Object object0) {
        if(object0 instanceof Integer) {
            int v = ((Number)object0).intValue();
            int[] arr_v = this.i;
            i.e(arr_v, "<this>");
            int v1;
            for(v1 = 0; true; ++v1) {
                if(v1 >= arr_v.length) {
                    v1 = -1;
                    break;
                }
                if(v == arr_v[v1]) {
                    break;
                }
            }
            return v1 >= 0;
        }
        return false;
    }

    @Override  // n1.d
    public final int d() {
        return this.i.length;
    }

    @Override
    public final Object get(int v) {
        return (int)this.i[v];
    }

    @Override  // n1.d
    public final int indexOf(Object object0) {
        if(!(object0 instanceof Integer)) {
            return -1;
        }
        int v = ((Number)object0).intValue();
        int[] arr_v = this.i;
        i.e(arr_v, "<this>");
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            if(v == arr_v[v1]) {
                return v1;
            }
        }
        return -1;
    }

    @Override  // n1.d
    public final boolean isEmpty() {
        return this.i.length == 0;
    }

    @Override  // n1.d
    public final int lastIndexOf(Object object0) {
        if(!(object0 instanceof Integer)) {
            return -1;
        }
        int v = ((Number)object0).intValue();
        int[] arr_v = this.i;
        i.e(arr_v, "<this>");
        int v1 = arr_v.length - 1;
        if(v1 >= 0) {
            while(true) {
                if(v == arr_v[v1]) {
                    return v1;
                }
                if(v1 - 1 < 0) {
                    break;
                }
                --v1;
            }
        }
        return -1;
    }
}

