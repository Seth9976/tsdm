package U0;

public final class h implements Runnable {
    public final int i;
    public final i j;

    public h(i i0, int v) {
        this.i = v;
        this.j = i0;
        super();
    }

    @Override
    public final void run() {
        if(this.i != 0) {
            this.j.b();
            return;
        }
        this.j.b();
    }
}

