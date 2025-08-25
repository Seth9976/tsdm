package M;

import b.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m1.m;
import q1.d;
import s1.f;
import y1.c;

public final class g extends f implements c {
    public Iterator m;
    public Object n;
    public int o;
    public Object p;
    public final List q;
    public final ArrayList r;

    public g(List list0, ArrayList arrayList0, d d0) {
        this.q = list0;
        this.r = arrayList0;
        super(2, d0);
    }

    @Override  // s1.b
    public final d c(Object object0, d d0) {
        d d1 = new g(this.q, this.r, d0);
        d1.p = object0;
        return d1;
    }

    @Override  // y1.c
    public final Object k(Object object0, Object object1) {
        return ((g)this.c(object0, ((d)object1))).n(m.a);
    }

    @Override  // s1.b
    public final Object n(Object object0) {
        List list1;
        Iterator iterator1;
        int v = this.o;
        if(v == 0) {
            a.i0(object0);
            object0 = this.p;
            iterator1 = this.q.iterator();
            list1 = this.r;
        }
        else {
            switch(v) {
                case 1: {
                    Object object1 = this.n;
                    Iterator iterator0 = this.m;
                    List list0 = (List)this.p;
                    a.i0(object0);
                    if(!((Boolean)object0).booleanValue()) {
                        object0 = object1;
                        iterator1 = iterator0;
                        list1 = list0;
                        break;
                    }
                    list0.add(new M.f(1, null));  // 初始化器: Ls1/f;-><init>(ILq1/d;)V
                    this.p = list0;
                    this.m = iterator0;
                    this.n = null;
                    this.o = 2;
                    throw null;
                }
                case 2: {
                    iterator1 = this.m;
                    list1 = (List)this.p;
                    a.i0(object0);
                    break;
                }
                default: {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
            }
        }
        if(!iterator1.hasNext()) {
            return object0;
        }
        Object object2 = iterator1.next();
        if(object2 != null) {
            throw new ClassCastException();
        }
        this.p = list1;
        this.m = iterator1;
        this.n = object0;
        this.o = 1;
        throw null;
    }
}

