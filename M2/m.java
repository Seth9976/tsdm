package m2;

public final class m implements Comparable {
    public final int i;
    public final M j;
    public final boolean k;

    public m(int v, M m0, boolean z) {
        this.i = v;
        this.j = m0;
        this.k = z;
    }

    @Override
    public final int compareTo(Object object0) {
        return this.i - ((m)object0).i;
    }
}

