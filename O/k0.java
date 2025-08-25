package o;

public final class K0 implements Runnable {
    public final int i;
    public final L0 j;

    public K0(L0 l00, int v) {
        this.i = v;
        this.j = l00;
        super();
    }

    @Override
    public final void run() {
        if(this.i != 0) {
            this.j.a();
            return;
        }
        this.j.c(false);
    }
}

