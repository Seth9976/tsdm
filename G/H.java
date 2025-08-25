package G;

public final class h {
    public final int a;
    public int b;
    public int c;

    public h() {
        this.a = 0;
        super();
    }

    public h(int v, int v1) {
        this.a = 2;
        super();
        this.b = v;
        this.c = v1;
    }

    @Override
    public String toString() {
        return this.a == 1 ? "LayoutState{mAvailable=" + 0 + ", mCurrentPosition=" + 0 + ", mItemDirection=" + 0 + ", mLayoutDirection=" + 0 + ", mStartLine=" + this.b + ", mEndLine=" + this.c + '}' : super.toString();
    }
}

