package d0;

import android.os.Parcel;
import android.util.SparseIntArray;
import s.e;

public final class b extends a {
    public final SparseIntArray d;
    public final Parcel e;
    public final int f;
    public final int g;
    public final String h;
    public int i;
    public int j;
    public int k;

    public b(Parcel parcel0) {
        this(parcel0, parcel0.dataPosition(), parcel0.dataSize(), "", new e(0), new e(0), new e(0));  // 初始化器: Ls/j;-><init>(I)V / 初始化器: Ls/j;-><init>(I)V / 初始化器: Ls/j;-><init>(I)V
    }

    public b(Parcel parcel0, int v, int v1, String s, e e0, e e1, e e2) {
        super(e0, e1, e2);
        this.d = new SparseIntArray();
        this.i = -1;
        this.k = -1;
        this.e = parcel0;
        this.f = v;
        this.g = v1;
        this.j = v;
        this.h = s;
    }

    @Override  // d0.a
    public final b a() {
        int v = this.e.dataPosition();
        return new b(this.e, v, (this.j == this.f ? this.g : this.j), d2.b.f(new StringBuilder(), this.h, "  "), this.a, this.b, this.c);
    }

    @Override  // d0.a
    public final boolean e(int v) {
        while(this.j < this.g) {
            int v1 = this.k;
            if(v1 != v) {
                if(String.valueOf(v1).compareTo(String.valueOf(v)) <= 0) {
                    this.e.setDataPosition(this.j);
                    int v2 = this.e.readInt();
                    this.k = this.e.readInt();
                    this.j += v2;
                    continue;
                }
                return false;
            }
            return true;
        }
        return this.k == v;
    }

    @Override  // d0.a
    public final void i(int v) {
        int v1 = this.i;
        SparseIntArray sparseIntArray0 = this.d;
        Parcel parcel0 = this.e;
        if(v1 >= 0) {
            int v2 = sparseIntArray0.get(v1);
            int v3 = parcel0.dataPosition();
            parcel0.setDataPosition(v2);
            parcel0.writeInt(v3 - v2);
            parcel0.setDataPosition(v3);
        }
        this.i = v;
        sparseIntArray0.put(v, parcel0.dataPosition());
        parcel0.writeInt(0);
        parcel0.writeInt(v);
    }
}

