package o;

public final class f0 implements Runnable {
    public final int i;
    public final j0 j;

    public f0(j0 j00, int v) {
        this.i = v;
        this.j = j00;
        super();
    }

    @Override
    public final void run() {
        if(this.i != 0) {
            j0 j00 = this.j;
            if(j00.k != null && j00.k.isAttachedToWindow() && j00.k.getCount() > j00.k.getChildCount() && j00.k.getChildCount() <= 0x7FFFFFFF) {
                j00.D.setInputMethodMode(2);
                j00.c();
            }
            return;
        }
        n0 n00 = this.j.k;
        if(n00 != null) {
            n00.setListSelectionHidden(true);
            n00.requestLayout();
        }
    }
}

