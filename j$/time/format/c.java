package j$.time.format;

abstract class c {
    static final int[] a;

    static {
        int[] arr_v = new int[z.values().length];
        c.a = arr_v;
        try {
            arr_v[z.EXCEEDS_PAD.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            c.a[z.ALWAYS.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            c.a[z.NORMAL.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            c.a[z.NOT_NEGATIVE.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

