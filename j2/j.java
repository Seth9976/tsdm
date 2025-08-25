package j2;

import g2.a;
import j..util.DesugarCollections;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import m2.c;
import m2.d;
import m2.e;
import m2.h;
import m2.o;
import m2.r;

public final class j extends o {
    public final d i;
    public List j;
    public List k;
    public int l;
    public byte m;
    public int n;
    public static final j o;
    public static final a p;

    static {
        j.p = new a(27);
        j j0 = new j();
        j.o = j0;
        j0.j = Collections.EMPTY_LIST;
        j0.k = Collections.EMPTY_LIST;
    }

    public j() {
        this.l = -1;
        this.m = -1;
        this.n = -1;
        this.i = d.i;
    }

    public j(f f0) {
        this.l = -1;
        this.m = -1;
        this.n = -1;
        this.i = f0.i;
    }

    public j(e e0, h h0) {
        int v2;
        this.l = -1;
        this.m = -1;
        this.n = -1;
        this.j = Collections.EMPTY_LIST;
        this.k = Collections.EMPTY_LIST;
        c c0 = new c();
        m2.f f0 = m2.f.k(c0, 1);
        int v = 0;
        boolean z = false;
        while(!z) {
            try {
                try {
                    int v1 = e0.n();
                alab1:
                    switch(v1) {
                        case 0: {
                        label_14:
                            z = true;
                            continue;
                        }
                        case 10: {
                            if((v & 1) != 1) {
                                this.j = new ArrayList();
                                v |= 1;
                            }
                            this.j.add(e0.g(i.v, h0));
                            continue;
                        }
                        case 40: {
                            if((v & 2) != 2) {
                                this.k = new ArrayList();
                                v |= 2;
                            }
                            this.k.add(e0.k());
                            continue;
                        }
                        case 42: {
                            v2 = e0.d(e0.k());
                            if((v & 2) != 2 && e0.b() > 0) {
                                this.k = new ArrayList();
                                v |= 2;
                            }
                            while(true) {
                                if(e0.b() <= 0) {
                                    break alab1;
                                }
                                this.k.add(e0.k());
                            }
                        }
                        default: {
                            if(!e0.q(v1, f0)) {
                                goto label_14;
                            }
                            continue;
                        }
                    }
                    e0.c(v2);
                    continue;
                }
                catch(r r0) {
                }
                catch(IOException iOException0) {
                    goto label_42;
                }
                r0.i = this;
                throw r0;
            label_42:
                r r1 = new r(iOException0.getMessage());
                r1.i = this;
                throw r1;
            }
            catch(Throwable throwable0) {
            }
            if((v & 1) == 1) {
                this.j = DesugarCollections.unmodifiableList(this.j);
            }
            if((v & 2) == 2) {
                this.k = DesugarCollections.unmodifiableList(this.k);
            }
            try {
                f0.j();
                this.i = c0.c();
                throw throwable0;
            }
            catch(IOException unused_ex) {
                this.i = c0.c();
                throw throwable0;
            }
            catch(Throwable throwable1) {
            }
            this.i = c0.c();
            throw throwable1;
        }
        if((v & 1) == 1) {
            this.j = DesugarCollections.unmodifiableList(this.j);
        }
        if((v & 2) == 2) {
            this.k = DesugarCollections.unmodifiableList(this.k);
        }
        try {
            f0.j();
        }
        catch(IOException unused_ex) {
            this.i = c0.c();
            return;
        }
        catch(Throwable throwable2) {
            this.i = c0.c();
            throw throwable2;
        }
        this.i = c0.c();
    }

    @Override  // m2.a
    public final int a() {
        int v = this.n;
        if(v != -1) {
            return v;
        }
        int v3 = 0;
        for(int v2 = 0; v2 < this.j.size(); ++v2) {
            v3 += m2.f.e(1, ((m2.a)this.j.get(v2)));
        }
        int v4 = 0;
        for(int v1 = 0; v1 < this.k.size(); ++v1) {
            v4 += m2.f.d(((int)(((Integer)this.k.get(v1)))));
        }
        int v5 = this.k.isEmpty() ? v3 + v4 : v3 + v4 + 1 + m2.f.d(v4);
        this.l = v4;
        int v6 = this.i.size() + v5;
        this.n = v6;
        return v6;
    }

    @Override  // m2.a
    public final m2.j b() {
        m2.j j0 = new f();  // 初始化器: Lm2/j;-><init>()V
        j0.k = Collections.EMPTY_LIST;
        j0.l = Collections.EMPTY_LIST;
        return j0;
    }

    @Override  // m2.a
    public final m2.j c() {
        m2.j j0 = new f();  // 初始化器: Lm2/j;-><init>()V
        j0.k = Collections.EMPTY_LIST;
        j0.l = Collections.EMPTY_LIST;
        ((f)j0).e(this);
        return j0;
    }

    @Override  // m2.a
    public final void d(m2.f f0) {
        this.a();
        for(int v1 = 0; v1 < this.j.size(); ++v1) {
            f0.q(1, ((m2.a)this.j.get(v1)));
        }
        if(this.k.size() > 0) {
            f0.x(42);
            f0.x(this.l);
        }
        for(int v = 0; v < this.k.size(); ++v) {
            f0.p(((int)(((Integer)this.k.get(v)))));
        }
        f0.t(this.i);
    }

    @Override  // m2.v
    public final boolean isInitialized() {
        if(this.m == 1) {
            return true;
        }
        this.m = 1;
        return true;
    }
}

