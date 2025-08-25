package androidx.datastore.preferences.protobuf;

public abstract class j {
    public int a;
    public k b;

    public abstract void a(int arg1);

    public abstract int b();

    public abstract boolean c();

    public abstract void d(int arg1);

    public abstract int e(int arg1);

    public abstract boolean f();

    public abstract g g();

    public abstract double h();

    public abstract int i();

    public abstract int j();

    public abstract long k();

    public abstract float l();

    public abstract int m();

    public abstract long n();

    public abstract int o();

    public abstract long p();

    public abstract int q();

    public abstract long r();

    public abstract String s();

    public abstract String t();

    public abstract int u();

    public abstract int v();

    public abstract long w();

    public abstract boolean x(int arg1);

    public final void y() {
        do {
            int v = this.u();
            if(v == 0) {
                return;
            }
            int v1 = this.a;
            if(v1 >= 100) {
                throw new A("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");  // 初始化器: Ljava/io/IOException;-><init>(Ljava/lang/String;)V
            }
            this.a = v1 + 1;
            boolean z = this.x(v);
            --this.a;
        }
        while(z);
    }
}

