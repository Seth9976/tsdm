package O2;

public abstract class i0 {
    public static final ThreadLocal a;

    static {
        i0.a = new ThreadLocal();
    }

    public static I a() {
        ThreadLocal threadLocal0 = i0.a;
        I i0 = (I)threadLocal0.get();
        if(i0 == null) {
            i0 = new d(Thread.currentThread());
            threadLocal0.set(i0);
        }
        return i0;
    }
}

