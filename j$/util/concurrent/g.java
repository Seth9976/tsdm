package j$.util.concurrent;

import java.util.concurrent.CountedCompleter;
import java.util.function.Consumer;

final class g extends CountedCompleter {
    l[] a;
    l b;
    o c;
    o d;
    int e;
    int f;
    int g;
    final int h;
    int i;
    final Consumer j;

    g(g g0, int v, int v1, int v2, l[] arr_l, Consumer consumer0) {
        super(g0);
        this.i = v;
        this.f = v1;
        this.e = v1;
        this.a = arr_l;
        if(arr_l == null) {
            this.g = 0;
            this.h = 0;
        }
        else if(g0 == null) {
            this.g = arr_l.length;
            this.h = arr_l.length;
        }
        else {
            this.g = v2;
            this.h = g0.h;
        }
        this.j = consumer0;
    }

    @Override
    public final void compute() {
        Consumer consumer0 = this.j;
        if(consumer0 != null) {
            int v = this.f;
            while(this.i > 0) {
                int v1 = this.g;
                int v2 = v1 + v >>> 1;
                if(v2 <= v) {
                    break;
                }
                this.addToPendingCount(1);
                int v3 = this.i >>> 1;
                this.i = v3;
                this.g = v2;
                new g(this, v3, v2, v1, this.a, consumer0).fork();
            }
            while(true) {
                l l0 = this.b;
                if(l0 != null) {
                    l0 = l0.d;
                }
                while(true) {
                    if(l0 != null) {
                        this.b = l0;
                        break;
                    }
                    if(this.f < this.g) {
                        l[] arr_l = this.a;
                        if(arr_l != null) {
                            int v4 = arr_l.length;
                            int v5 = this.e;
                            if(v4 > v5 && v5 >= 0) {
                                l l1 = ConcurrentHashMap.k(arr_l, v5);
                                if(l1 == null || l1.a >= 0) {
                                label_46:
                                    l0 = l1;
                                }
                                else {
                                    if(l1 instanceof h) {
                                        this.a = ((h)l1).e;
                                        o o0 = this.d;
                                        if(o0 == null) {
                                            o0 = new o();  // 初始化器: Ljava/lang/Object;-><init>()V
                                        }
                                        else {
                                            this.d = o0.d;
                                        }
                                        o0.c = arr_l;
                                        o0.a = v4;
                                        o0.b = v5;
                                        o0.d = this.c;
                                        this.c = o0;
                                        l0 = null;
                                        continue;
                                    }
                                    else {
                                        l0 = l1 instanceof q ? ((q)l1).f : null;
                                        goto label_47;
                                    }
                                    goto label_46;
                                }
                            label_47:
                                if(this.c == null) {
                                    int v10 = v5 + this.h;
                                    this.e = v10;
                                    if(v10 < v4) {
                                        continue;
                                    }
                                    int v11 = this.f + 1;
                                    this.f = v11;
                                    this.e = v11;
                                }
                                else {
                                    o o1;
                                    while((o1 = this.c) != null) {
                                        int v6 = o1.a;
                                        int v7 = this.e + v6;
                                        this.e = v7;
                                        if(v7 < v4) {
                                            break;
                                        }
                                        this.e = o1.b;
                                        this.a = o1.c;
                                        o1.c = null;
                                        o o2 = o1.d;
                                        o1.d = this.d;
                                        this.c = o2;
                                        this.d = o1;
                                        v4 = v6;
                                    }
                                    if(o1 != null) {
                                        continue;
                                    }
                                    int v8 = this.e + this.h;
                                    this.e = v8;
                                    if(v8 < v4) {
                                        continue;
                                    }
                                    int v9 = this.f + 1;
                                    this.f = v9;
                                    this.e = v9;
                                }
                                continue;
                            }
                        }
                    }
                    this.b = null;
                    l0 = null;
                    break;
                }
                if(l0 == null) {
                    break;
                }
                consumer0.accept(l0.c);
            }
            this.propagateCompletion();
        }
    }
}

