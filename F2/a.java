package f2;

import java.util.LinkedHashMap;

public enum a {
    UNKNOWN(0),
    CLASS(1),
    FILE_FACADE(2),
    SYNTHETIC_CLASS(3),
    MULTIFILE_CLASS(4),
    MULTIFILE_CLASS_PART(5);

    public final int i;
    public static final LinkedHashMap j;

    static {
        int v1;
        a[] arr_a = (a[])a.q.clone();
        if(arr_a.length < 0) {
            v1 = arr_a.length;
        }
        else if(arr_a.length < 3) {
            v1 = arr_a.length + 1;
        }
        else {
            v1 = arr_a.length >= 0x40000000 ? 0x7FFFFFFF : ((int)(((float)arr_a.length) / 0.75f + 1.0f));
        }
        LinkedHashMap linkedHashMap0 = new LinkedHashMap((v1 >= 16 ? v1 : 16));
        for(int v = 0; v < arr_a.length; ++v) {
            a a0 = arr_a[v];
            linkedHashMap0.put(a0.i, a0);
        }
        a.j = linkedHashMap0;
    }

    public a(int v1) {
        this.i = v1;
    }
}

