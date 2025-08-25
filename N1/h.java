package n1;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import z1.i;

public final class h extends e {
    public int i;
    public Object[] j;
    public int k;
    public static final Object[] l;

    static {
        h.l = new Object[0];
    }

    public h() {
        this.j = h.l;
    }

    @Override
    public final void add(int v, Object object0) {
        int v5;
        int v1 = this.k;
        if(v < 0 || v > v1) {
            throw new IndexOutOfBoundsException("index: " + v + ", size: " + v1);
        }
        if(v == v1) {
            this.addLast(object0);
            return;
        }
        if(v == 0) {
            this.addFirst(object0);
            return;
        }
        this.r();
        this.m(this.k + 1);
        int v2 = this.q(this.i + v);
        int v3 = this.k;
        if(v < v3 + 1 >> 1) {
            if(v2 == 0) {
                Object[] arr_object = this.j;
                i.e(arr_object, "<this>");
                v2 = arr_object.length;
            }
            int v4 = this.i;
            if(v4 == 0) {
                Object[] arr_object1 = this.j;
                i.e(arr_object1, "<this>");
                v5 = arr_object1.length - 1;
            }
            else {
                v5 = v4 - 1;
            }
            int v6 = this.i;
            if(v2 - 1 >= v6) {
                Object[] arr_object2 = this.j;
                arr_object2[v5] = arr_object2[v6];
                n1.i.C(arr_object2, arr_object2, v6, v6 + 1, v2);
            }
            else {
                n1.i.C(this.j, this.j, v6 - 1, v6, this.j.length);
                Object[] arr_object3 = this.j;
                arr_object3[arr_object3.length - 1] = arr_object3[0];
                n1.i.C(arr_object3, arr_object3, 0, 1, v2);
            }
            this.j[v2 - 1] = object0;
            this.i = v5;
        }
        else {
            int v7 = this.q(v3 + this.i);
            if(v2 < v7) {
                n1.i.C(this.j, this.j, v2 + 1, v2, v7);
            }
            else {
                n1.i.C(this.j, this.j, 1, 0, v7);
                Object[] arr_object4 = this.j;
                arr_object4[0] = arr_object4[arr_object4.length - 1];
                n1.i.C(arr_object4, arr_object4, v2 + 1, v2, arr_object4.length - 1);
            }
            this.j[v2] = object0;
        }
        ++this.k;
    }

    @Override
    public final boolean add(Object object0) {
        this.addLast(object0);
        return true;
    }

    @Override
    public final boolean addAll(int v, Collection collection0) {
        i.e(collection0, "elements");
        int v1 = this.k;
        if(v < 0 || v > v1) {
            throw new IndexOutOfBoundsException("index: " + v + ", size: " + v1);
        }
        if(collection0.isEmpty()) {
            return false;
        }
        if(v == this.k) {
            return this.addAll(collection0);
        }
        this.r();
        this.m(collection0.size() + this.k);
        int v2 = this.q(this.k + this.i);
        int v3 = this.q(this.i + v);
        int v4 = collection0.size();
        if(v < this.k + 1 >> 1) {
            int v5 = this.i;
            int v6 = v5 - v4;
            if(v3 < v5) {
                n1.i.C(this.j, this.j, v6, v5, this.j.length);
                if(v4 >= v3) {
                    n1.i.C(this.j, this.j, this.j.length - v4, 0, v3);
                }
                else {
                    n1.i.C(this.j, this.j, this.j.length - v4, 0, v4);
                    n1.i.C(this.j, this.j, 0, v4, v3);
                }
            }
            else if(v6 >= 0) {
                n1.i.C(this.j, this.j, v6, v5, v3);
            }
            else {
                Object[] arr_object = this.j;
                v6 += arr_object.length;
                int v7 = arr_object.length - v6;
                if(v7 >= v3 - v5) {
                    n1.i.C(arr_object, arr_object, v6, v5, v3);
                }
                else {
                    n1.i.C(arr_object, arr_object, v6, v5, v5 + v7);
                    n1.i.C(this.j, this.j, 0, this.i + v7, v3);
                }
            }
            this.i = v6;
            this.l(this.o(v3 - v4), collection0);
            return true;
        }
        int v8 = v3 + v4;
        if(v3 < v2) {
            int v9 = v4 + v2;
            Object[] arr_object1 = this.j;
            if(v9 <= arr_object1.length) {
                n1.i.C(arr_object1, arr_object1, v8, v3, v2);
            }
            else if(v8 >= arr_object1.length) {
                n1.i.C(arr_object1, arr_object1, v8 - arr_object1.length, v3, v2);
            }
            else {
                int v10 = v2 - (v9 - arr_object1.length);
                n1.i.C(arr_object1, arr_object1, 0, v10, v2);
                n1.i.C(this.j, this.j, v8, v3, v10);
            }
        }
        else {
            n1.i.C(this.j, this.j, v4, 0, v2);
            Object[] arr_object2 = this.j;
            if(v8 >= arr_object2.length) {
                n1.i.C(arr_object2, arr_object2, v8 - arr_object2.length, v3, arr_object2.length);
            }
            else {
                n1.i.C(arr_object2, arr_object2, 0, arr_object2.length - v4, arr_object2.length);
                n1.i.C(this.j, this.j, v8, v3, this.j.length - v4);
            }
        }
        this.l(v3, collection0);
        return true;
    }

    @Override
    public final boolean addAll(Collection collection0) {
        i.e(collection0, "elements");
        if(collection0.isEmpty()) {
            return false;
        }
        this.r();
        this.m(collection0.size() + this.d());
        this.l(this.q(this.d() + this.i), collection0);
        return true;
    }

    @Override
    public final void addFirst(Object object0) {
        this.r();
        this.m(this.k + 1);
        int v = this.i;
        if(v == 0) {
            Object[] arr_object = this.j;
            i.e(arr_object, "<this>");
            v = arr_object.length;
        }
        this.i = v - 1;
        this.j[v - 1] = object0;
        ++this.k;
    }

    @Override
    public final void addLast(Object object0) {
        this.r();
        this.m(this.d() + 1);
        this.j[this.q(this.d() + this.i)] = object0;
        this.k = this.d() + 1;
    }

    @Override
    public final void clear() {
        if(!this.isEmpty()) {
            this.r();
            int v = this.q(this.d() + this.i);
            this.p(this.i, v);
        }
        this.i = 0;
        this.k = 0;
    }

    @Override
    public final boolean contains(Object object0) {
        return this.indexOf(object0) != -1;
    }

    @Override  // n1.e
    public final int d() {
        return this.k;
    }

    @Override
    public final Object get(int v) {
        int v1 = this.d();
        if(v < 0 || v >= v1) {
            throw new IndexOutOfBoundsException("index: " + v + ", size: " + v1);
        }
        return this.j[this.q(this.i + v)];
    }

    @Override
    public final int indexOf(Object object0) {
        int v = this.q(this.d() + this.i);
        int v1 = this.i;
        if(v1 < v) {
            while(v1 < v) {
                if(i.a(object0, this.j[v1])) {
                    return v1 - this.i;
                }
                ++v1;
            }
            return -1;
        }
        if(v1 >= v) {
            while(v1 < this.j.length) {
                if(i.a(object0, this.j[v1])) {
                    return v1 - this.i;
                }
                ++v1;
            }
            for(int v2 = 0; v2 < v; ++v2) {
                if(i.a(object0, this.j[v2])) {
                    return v2 + this.j.length - this.i;
                }
            }
        }
        return -1;
    }

    @Override
    public final boolean isEmpty() {
        return this.d() == 0;
    }

    @Override  // n1.e
    public final Object k(int v) {
        int v1 = this.k;
        if(v < 0 || v >= v1) {
            throw new IndexOutOfBoundsException("index: " + v + ", size: " + v1);
        }
        if(v == n.p(this)) {
            return this.removeLast();
        }
        if(v == 0) {
            return this.removeFirst();
        }
        this.r();
        int v2 = this.q(this.i + v);
        Object[] arr_object = this.j;
        Object object0 = arr_object[v2];
        if(v < this.k >> 1) {
            int v3 = this.i;
            if(v2 >= v3) {
                n1.i.C(arr_object, arr_object, v3 + 1, v3, v2);
            }
            else {
                n1.i.C(arr_object, arr_object, 1, 0, v2);
                Object[] arr_object1 = this.j;
                arr_object1[0] = arr_object1[arr_object1.length - 1];
                n1.i.C(arr_object1, arr_object1, this.i + 1, this.i, arr_object1.length - 1);
            }
            int v4 = this.i;
            this.j[v4] = null;
            this.i = this.n(v4);
        }
        else {
            int v5 = this.i;
            int v6 = this.q(n.p(this) + v5);
            if(v2 <= v6) {
                n1.i.C(this.j, this.j, v2, v2 + 1, v6 + 1);
            }
            else {
                n1.i.C(this.j, this.j, v2, v2 + 1, this.j.length);
                Object[] arr_object2 = this.j;
                arr_object2[arr_object2.length - 1] = arr_object2[0];
                n1.i.C(arr_object2, arr_object2, 0, 1, v6 + 1);
            }
            this.j[v6] = null;
        }
        --this.k;
        return object0;
    }

    public final void l(int v, Collection collection0) {
        Iterator iterator0 = collection0.iterator();
        while(v < this.j.length && iterator0.hasNext()) {
            Object[] arr_object = this.j;
            Object object0 = iterator0.next();
            arr_object[v] = object0;
            ++v;
        }
        int v1 = this.i;
        for(int v2 = 0; v2 < v1 && iterator0.hasNext(); ++v2) {
            Object[] arr_object1 = this.j;
            Object object1 = iterator0.next();
            arr_object1[v2] = object1;
        }
        this.k = collection0.size() + this.k;
    }

    @Override
    public final int lastIndexOf(Object object0) {
        int v2;
        int v = this.q(this.k + this.i);
        int v1 = this.i;
        if(v1 < v) {
            v2 = v - 1;
            if(v1 <= v2) {
                while(true) {
                    if(i.a(object0, this.j[v2])) {
                        return v2 - this.i;
                    }
                    if(v2 == v1) {
                        break;
                    }
                    --v2;
                }
            }
        }
        else if(v1 > v) {
            for(int v3 = v - 1; -1 < v3; --v3) {
                if(i.a(object0, this.j[v3])) {
                    return v3 + this.j.length - this.i;
                }
            }
            Object[] arr_object = this.j;
            i.e(arr_object, "<this>");
            v2 = arr_object.length - 1;
            int v4 = this.i;
            if(v4 <= v2) {
                while(true) {
                    if(i.a(object0, this.j[v2])) {
                        return v2 - this.i;
                    }
                    if(v2 == v4) {
                        break;
                    }
                    --v2;
                }
            }
        }
        return -1;
    }

    public final void m(int v) {
        if(v < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] arr_object = this.j;
        if(v <= arr_object.length) {
            return;
        }
        if(arr_object == h.l) {
            if(v < 10) {
                v = 10;
            }
            this.j = new Object[v];
            return;
        }
        int v1 = arr_object.length + (arr_object.length >> 1) - v >= 0 ? arr_object.length + (arr_object.length >> 1) : v;
        if(v1 - 0x7FFFFFF7 > 0) {
            v1 = v <= 0x7FFFFFF7 ? 0x7FFFFFF7 : 0x7FFFFFFF;
        }
        Object[] arr_object1 = new Object[v1];
        n1.i.C(arr_object, arr_object1, 0, this.i, arr_object.length);
        n1.i.C(this.j, arr_object1, this.j.length - this.i, 0, this.i);
        this.i = 0;
        this.j = arr_object1;
    }

    public final int n(int v) {
        Object[] arr_object = this.j;
        i.e(arr_object, "<this>");
        return v == arr_object.length - 1 ? 0 : v + 1;
    }

    public final int o(int v) {
        return v >= 0 ? v : v + this.j.length;
    }

    public final void p(int v, int v1) {
        if(v < v1) {
            Object[] arr_object = this.j;
            i.e(arr_object, "<this>");
            Arrays.fill(arr_object, v, v1, null);
            return;
        }
        Arrays.fill(this.j, v, this.j.length, null);
        Object[] arr_object1 = this.j;
        i.e(arr_object1, "<this>");
        Arrays.fill(arr_object1, 0, v1, null);
    }

    public final int q(int v) {
        return v < this.j.length ? v : v - this.j.length;
    }

    public final void r() {
        ++this.modCount;
    }

    @Override
    public final boolean remove(Object object0) {
        int v = this.indexOf(object0);
        if(v == -1) {
            return false;
        }
        this.k(v);
        return true;
    }

    @Override
    public final boolean removeAll(Collection collection0) {
        int v3;
        i.e(collection0, "elements");
        int v = 0;
        if(!this.isEmpty() && this.j.length != 0) {
            int v1 = this.q(this.k + this.i);
            int v2 = this.i;
            if(v2 < v1) {
                v3 = v2;
                while(v2 < v1) {
                    Object object0 = this.j[v2];
                    if(collection0.contains(object0)) {
                        v = 1;
                    }
                    else {
                        this.j[v3] = object0;
                        ++v3;
                    }
                    ++v2;
                }
                Object[] arr_object = this.j;
                i.e(arr_object, "<this>");
                Arrays.fill(arr_object, v3, v1, null);
            }
            else {
                int v4 = v2;
                int v5 = 0;
                while(v2 < this.j.length) {
                    Object[] arr_object1 = this.j;
                    Object object1 = arr_object1[v2];
                    arr_object1[v2] = null;
                    if(collection0.contains(object1)) {
                        v5 = 1;
                    }
                    else {
                        this.j[v4] = object1;
                        ++v4;
                    }
                    ++v2;
                }
                v3 = this.q(v4);
                while(v < v1) {
                    Object[] arr_object2 = this.j;
                    Object object2 = arr_object2[v];
                    arr_object2[v] = null;
                    if(collection0.contains(object2)) {
                        v5 = 1;
                    }
                    else {
                        this.j[v3] = object2;
                        v3 = this.n(v3);
                    }
                    ++v;
                }
                v = v5;
            }
            if(v) {
                this.r();
                this.k = this.o(v3 - this.i);
            }
        }
        return v != 0;
    }

    @Override
    public final Object removeFirst() {
        if(this.isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        this.r();
        Object[] arr_object = this.j;
        int v = this.i;
        Object object0 = arr_object[v];
        arr_object[v] = null;
        this.i = this.n(v);
        this.k = this.d() - 1;
        return object0;
    }

    @Override
    public final Object removeLast() {
        if(this.isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        this.r();
        int v = this.i;
        int v1 = this.q(n.p(this) + v);
        Object[] arr_object = this.j;
        Object object0 = arr_object[v1];
        arr_object[v1] = null;
        this.k = this.d() - 1;
        return object0;
    }

    @Override
    public final void removeRange(int v, int v1) {
        B.d(v, v1, this.k);
        int v2 = v1 - v;
        if(v2 == 0) {
            return;
        }
        if(v2 == this.k) {
            this.clear();
            return;
        }
        if(v2 == 1) {
            this.k(v);
            return;
        }
        this.r();
        if(v < this.k - v1) {
            int v3 = this.q(v - 1 + this.i);
            int v4 = this.q(v1 - 1 + this.i);
            while(v > 0) {
                int v5 = Math.min(v, Math.min(v3 + 1, v4 + 1));
                int v6 = v4 - v5;
                int v7 = v3 - v5;
                n1.i.C(this.j, this.j, v6 + 1, v7 + 1, v3 + 1);
                v3 = this.o(v7);
                v4 = this.o(v6);
                v -= v5;
            }
            int v8 = this.q(this.i + v2);
            this.p(this.i, v8);
            this.i = v8;
        }
        else {
            int v9 = this.q(this.i + v1);
            int v10 = this.q(this.i + v);
            int v11 = this.k;
            while(true) {
                v11 -= v1;
                if(v11 <= 0) {
                    break;
                }
                v1 = Math.min(v11, Math.min(this.j.length - v9, this.j.length - v10));
                int v12 = v9 + v1;
                n1.i.C(this.j, this.j, v10, v9, v12);
                v9 = this.q(v12);
                v10 = this.q(v10 + v1);
            }
            int v13 = this.q(this.k + this.i);
            this.p(this.o(v13 - v2), v13);
        }
        this.k -= v2;
    }

    @Override
    public final boolean retainAll(Collection collection0) {
        int v3;
        i.e(collection0, "elements");
        int v = 0;
        if(!this.isEmpty() && this.j.length != 0) {
            int v1 = this.q(this.k + this.i);
            int v2 = this.i;
            if(v2 < v1) {
                v3 = v2;
                while(v2 < v1) {
                    Object object0 = this.j[v2];
                    if(collection0.contains(object0)) {
                        this.j[v3] = object0;
                        ++v3;
                    }
                    else {
                        v = 1;
                    }
                    ++v2;
                }
                Object[] arr_object = this.j;
                i.e(arr_object, "<this>");
                Arrays.fill(arr_object, v3, v1, null);
            }
            else {
                int v4 = v2;
                int v5 = 0;
                while(v2 < this.j.length) {
                    Object[] arr_object1 = this.j;
                    Object object1 = arr_object1[v2];
                    arr_object1[v2] = null;
                    if(collection0.contains(object1)) {
                        this.j[v4] = object1;
                        ++v4;
                    }
                    else {
                        v5 = 1;
                    }
                    ++v2;
                }
                v3 = this.q(v4);
                while(v < v1) {
                    Object[] arr_object2 = this.j;
                    Object object2 = arr_object2[v];
                    arr_object2[v] = null;
                    if(collection0.contains(object2)) {
                        this.j[v3] = object2;
                        v3 = this.n(v3);
                    }
                    else {
                        v5 = 1;
                    }
                    ++v;
                }
                v = v5;
            }
            if(v) {
                this.r();
                this.k = this.o(v3 - this.i);
            }
        }
        return v != 0;
    }

    @Override
    public final Object set(int v, Object object0) {
        int v1 = this.d();
        if(v < 0 || v >= v1) {
            throw new IndexOutOfBoundsException("index: " + v + ", size: " + v1);
        }
        int v2 = this.q(this.i + v);
        Object[] arr_object = this.j;
        Object object1 = arr_object[v2];
        arr_object[v2] = object0;
        return object1;
    }

    @Override
    public final Object[] toArray() {
        return this.toArray(new Object[this.d()]);
    }

    @Override
    public final Object[] toArray(Object[] arr_object) {
        i.e(arr_object, "array");
        int v = this.k;
        if(arr_object.length < v) {
            Object object0 = Array.newInstance(arr_object.getClass().getComponentType(), v);
            i.c(object0, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            arr_object = (Object[])object0;
        }
        int v1 = this.q(this.k + this.i);
        int v2 = this.i;
        if(v2 < v1) {
            n1.i.D(this.j, arr_object, v2, v1, 2);
        }
        else if(!this.isEmpty()) {
            n1.i.C(this.j, arr_object, 0, this.i, this.j.length);
            n1.i.C(this.j, arr_object, this.j.length - this.i, 0, v1);
        }
        int v3 = this.k;
        if(v3 < arr_object.length) {
            arr_object[v3] = null;
        }
        return arr_object;
    }
}

