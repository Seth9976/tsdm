package F0;

public final class i implements Runnable {
    public final l i;
    public final String j;
    public final String k;
    public final Object l;

    public i(l l0, String s, String s1, Object object0) {
        this.i = l0;
        this.j = s;
        this.k = s1;
        this.l = object0;
    }

    @Override
    public final void run() {
        ((l)this.i.b).a(this.j, this.k, this.l);
    }
}

