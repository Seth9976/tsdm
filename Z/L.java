package Z;

public final class l {
    public final int a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;

    public l(int v) {
        this.a = v;
        super();
    }

    @Override
    public String toString() {
        return this.a == 0 ? "AnchorInfo{mPosition=" + this.b + ", mCoordinate=" + this.c + ", mLayoutFromEnd=" + this.d + ", mValid=" + this.e + '}' : super.toString();
    }
}

