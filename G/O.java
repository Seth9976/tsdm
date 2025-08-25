package G;

import android.os.Build.VERSION;
import android.view.View.AccessibilityDelegate;
import android.view.View;
import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;
import o1.f;
import z2.d;

public abstract class o {
    public int i;
    public int j;
    public int k;
    public Object l;

    public o() {
        if(d.k == null) {
            d.k = new d(14);
        }
    }

    public int a(int v) {
        return v >= this.k ? 0 : ((ByteBuffer)this.l).getShort(this.j + v);
    }

    public void b() {
        if(((f)this.l).p != this.k) {
            throw new ConcurrentModificationException();
        }
    }

    public abstract Object d(View arg1);

    public abstract void e(View arg1, CharSequence arg2);

    public void f() {
        while(true) {
            int v = this.i;
            f f0 = (f)this.l;
            if(v >= f0.n || f0.k[v] >= 0) {
                break;
            }
            this.i = v + 1;
        }
    }

    public void g(View view0, CharSequence charSequence0) {
        b b0;
        Object object0;
        if(Build.VERSION.SDK_INT >= this.j) {
            this.e(view0, charSequence0);
            return;
        }
        if(Build.VERSION.SDK_INT >= this.j) {
            object0 = this.d(view0);
        }
        else {
            object0 = view0.getTag(this.i);
            if(!((Class)this.l).isInstance(object0)) {
                object0 = null;
            }
        }
        if(this.i(object0, charSequence0)) {
            View.AccessibilityDelegate view$AccessibilityDelegate0 = x.a(view0);
            if(view$AccessibilityDelegate0 == null) {
                b0 = null;
            }
            else {
                b0 = view$AccessibilityDelegate0 instanceof a ? ((a)view$AccessibilityDelegate0).a : new b(view$AccessibilityDelegate0);
            }
            if(b0 == null) {
                b0 = new b();
            }
            x.d(view0, b0);
            view0.setTag(this.i, charSequence0);
            x.b(view0, this.k);
        }
    }

    public boolean hasNext() {
        return this.i < ((f)this.l).n;
    }

    public abstract boolean i(Object arg1, CharSequence arg2);

    public void remove() {
        this.b();
        if(this.j == -1) {
            throw new IllegalStateException("Call next() before removing element from the iterator.");
        }
        f f0 = (f)this.l;
        f0.b();
        f0.m(this.j);
        this.j = -1;
        this.k = f0.p;
    }
}

