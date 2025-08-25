package P;

public abstract class i {
    public static final int[] a;

    static {
        i.a = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 0x1F};
    }

    public static int a(int v, int v1) [...] // Inlined contents

    public static int b(int v) {
        if(v == 0) {
            throw null;
        }
        return v - 1;
    }

    public static int[] c(int v) {
        int[] arr_v = new int[v];
        System.arraycopy(i.a, 0, arr_v, 0, v);
        return arr_v;
    }
}

