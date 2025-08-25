package j$.util.concurrent;

import j..util.Collection.-CC;
import j..util.Spliterator.Wrapper;
import j..util.Spliterator;
import j..util.stream.Stream.Wrapper;
import j..util.stream.Stream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream.PutField;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamField;
import java.io.Serializable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ForkJoinPool;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Predicate;

public class ConcurrentHashMap extends AbstractMap implements v, Serializable, ConcurrentMap {
    public static class KeySetView extends b implements j..util.b, Serializable, Set {
        private final Boolean b;
        private static final long serialVersionUID = 0x6499DE129D87293DL;

        KeySetView(ConcurrentHashMap concurrentHashMap0, Boolean boolean0) {
            super(concurrentHashMap0);
            this.b = boolean0;
        }

        @Override
        public final boolean add(Object object0) {
            Boolean boolean0 = this.b;
            if(boolean0 == null) {
                throw new UnsupportedOperationException();
            }
            return this.a.f(object0, boolean0, true) == null;
        }

        @Override
        public boolean addAll(Collection collection0) {
            Boolean boolean0 = this.b;
            if(boolean0 == null) {
                throw new UnsupportedOperationException();
            }
            boolean z = false;
            for(Object object0: collection0) {
                if(this.a.f(object0, boolean0, true) == null) {
                    z = true;
                }
            }
            return z;
        }

        @Override  // j$.util.concurrent.b
        public final boolean contains(Object object0) {
            return this.a.containsKey(object0);
        }

        // 去混淆评级： 低(40)
        @Override
        public final boolean equals(Object object0) {
            return object0 instanceof Set && (((Set)object0) == this || this.containsAll(((Set)object0)) && ((Set)object0).containsAll(this));
        }

        @Override  // j$.util.b
        public final void forEach(Consumer consumer0) {
            consumer0.getClass();
            l[] arr_l = this.a.a;
            if(arr_l != null) {
                p p0 = new p(arr_l, arr_l.length, 0, arr_l.length);
                l l0;
                while((l0 = p0.a()) != null) {
                    consumer0.accept(l0.b);
                }
            }
        }

        @Override
        public final int hashCode() {
            Iterator iterator0 = this.iterator();
            int v;
            for(v = 0; ((a)iterator0).hasNext(); v += ((i)iterator0).next().hashCode()) {
            }
            return v;
        }

        @Override  // j$.util.concurrent.b
        public final Iterator iterator() {
            l[] arr_l = this.a.a;
            return arr_l == null ? new i(null, 0, 0, this.a, 0) : new i(arr_l, arr_l.length, arr_l.length, this.a, 0);
        }

        @Override  // j$.util.b
        public final Stream parallelStream() {
            return Collection.-CC.$default$parallelStream(this);
        }

        @Override
        public final java.util.stream.Stream parallelStream() {
            return Stream.Wrapper.convert(Collection.-CC.$default$parallelStream(this));
        }

        @Override  // j$.util.concurrent.b
        public final boolean remove(Object object0) {
            return this.a.remove(object0) != null;
        }

        @Override  // j$.util.b
        public final boolean removeIf(Predicate predicate0) {
            return Collection.-CC.$default$removeIf(this, predicate0);
        }

        @Override  // j$.util.b
        public final Spliterator spliterator() {
            long v = this.a.j();
            l[] arr_l = this.a.a;
            int v1 = arr_l == null ? 0 : arr_l.length;
            return v >= 0L ? new j(arr_l, v1, 0, v1, v, 0) : new j(arr_l, v1, 0, v1, 0L, 0);
        }

        @Override
        public final java.util.Spliterator spliterator() {
            return Spliterator.Wrapper.convert(this.spliterator());
        }

        @Override  // j$.util.b
        public final Stream stream() {
            return Collection.-CC.$default$stream(this);
        }

        @Override
        public final java.util.stream.Stream stream() {
            return Stream.Wrapper.convert(Collection.-CC.$default$stream(this));
        }

        @Override
        public final Object[] toArray(IntFunction intFunction0) {
            return Collection.-CC.$default$toArray(this, intFunction0);
        }
    }

    volatile transient l[] a;
    private volatile transient l[] b;
    private volatile transient long baseCount;
    private volatile transient c[] c;
    private volatile transient int cellsBusy;
    private transient KeySetView d;
    private transient s e;
    private transient e f;
    static final int g = 0;
    private static final j..sun.misc.a h = null;
    private static final long i = 0L;
    private static final long j = 0L;
    private static final long k = 0L;
    private static final long l = 0L;
    private static final long m = 0L;
    private static final int n = 0;
    private static final int o = 0;
    private static final ObjectStreamField[] serialPersistentFields = null;
    private static final long serialVersionUID = 0x6499DE129D87293DL;
    private volatile transient int sizeCtl;
    private volatile transient int transferIndex;

    static {
        ConcurrentHashMap.g = Runtime.getRuntime().availableProcessors();
        ObjectStreamField objectStreamField0 = new ObjectStreamField("segments", n[].class);
        Class class0 = Integer.TYPE;
        ConcurrentHashMap.serialPersistentFields = new ObjectStreamField[]{objectStreamField0, new ObjectStreamField("segmentMask", class0), new ObjectStreamField("segmentShift", class0)};
        j..sun.misc.a a0 = j..sun.misc.a.h();
        ConcurrentHashMap.h = a0;
        ConcurrentHashMap.i = a0.j(ConcurrentHashMap.class, "sizeCtl");
        ConcurrentHashMap.j = a0.j(ConcurrentHashMap.class, "transferIndex");
        ConcurrentHashMap.k = a0.j(ConcurrentHashMap.class, "baseCount");
        ConcurrentHashMap.l = a0.j(ConcurrentHashMap.class, "cellsBusy");
        ConcurrentHashMap.m = a0.j(c.class, "value");
        ConcurrentHashMap.n = a0.a(l[].class);
        int v = a0.b(l[].class);
        if((v - 1 & v) != 0) {
            throw new ExceptionInInitializerError("array index scale not a power of two");
        }
        ConcurrentHashMap.o = 0x1F - Integer.numberOfLeadingZeros(v);
    }

    public ConcurrentHashMap() {
    }

    public ConcurrentHashMap(int v) {
        this(v, 0.75f, 1);
    }

    public ConcurrentHashMap(int v, float f, int v1) {
        if(f <= 0.0f || v < 0 || v1 <= 0) {
            throw new IllegalArgumentException();
        }
        if(v < v1) {
            v = v1;
        }
        long v2 = (long)(((double)(((float)(((long)v))) / f)) + 1.0);
        this.sizeCtl = v2 < 0x40000000L ? ConcurrentHashMap.l(((int)v2)) : 0x40000000;
    }

    // This method was un-flattened
    private final void a(long v, int v1) {
        boolean z;
        boolean z3;
        boolean z2;
        long v2;
        c[] arr_c = this.c;
        if(arr_c == null) {
            v2 = this.baseCount + v;
            if(ConcurrentHashMap.h.d(this, ConcurrentHashMap.k, this.baseCount, v2)) {
                goto label_13;
            }
            else {
                goto label_4;
            }
        }
        else {
        label_4:
            if(arr_c == null) {
                z = true;
            label_35:
                int v6 = ThreadLocalRandom.b();
                if(v6 == 0) {
                    ThreadLocalRandom.f();
                    v6 = ThreadLocalRandom.b();
                    z = true;
                }
                boolean z1 = z;
                int v7 = v6;
                while(true) {
                    z2 = false;
                label_43:
                    c[] arr_c1 = this.c;
                    if(arr_c1 == null || arr_c1.length <= 0) {
                        goto label_82;
                    }
                    c c1 = arr_c1[arr_c1.length - 1 & v7];
                    if(c1 == null) {
                        if(this.cellsBusy == 0) {
                            c c2 = new c(v);
                            if(this.cellsBusy != 0 || !ConcurrentHashMap.h.c(this, ConcurrentHashMap.l, 0, 1)) {
                                z2 = false;
                                v7 = ThreadLocalRandom.a(v7);
                                goto label_43;
                            }
                            else {
                                try {
                                    c[] arr_c2 = this.c;
                                    if(arr_c2 != null && arr_c2.length > 0) {
                                        int v8 = arr_c2.length - 1 & v7;
                                        if(arr_c2[v8] == null) {
                                            arr_c2[v8] = c2;
                                            this.cellsBusy = 0;
                                            return;
                                        }
                                    }
                                    this.cellsBusy = 0;
                                    goto label_43;
                                }
                                catch(Throwable throwable0) {
                                    this.cellsBusy = 0;
                                    throw throwable0;
                                }
                            }
                        }
                        else {
                            z2 = false;
                            v7 = ThreadLocalRandom.a(v7);
                            goto label_43;
                        }
                    }
                    if(!z1) {
                        z1 = true;
                        v7 = ThreadLocalRandom.a(v7);
                        goto label_43;
                    }
                    j..sun.misc.a a0 = ConcurrentHashMap.h;
                    if(a0.d(c1, ConcurrentHashMap.m, c1.value, c1.value + v)) {
                        return;
                    }
                    if(this.c != arr_c1 || arr_c1.length >= ConcurrentHashMap.g) {
                        z2 = false;
                        v7 = ThreadLocalRandom.a(v7);
                        goto label_43;
                    }
                    if(!z2) {
                        z2 = true;
                        v7 = ThreadLocalRandom.a(v7);
                        goto label_43;
                    }
                    if(this.cellsBusy != 0 || !a0.c(this, ConcurrentHashMap.l, 0, 1)) {
                        v7 = ThreadLocalRandom.a(v7);
                        goto label_43;
                    }
                    try {
                        if(this.c == arr_c1) {
                            this.c = (c[])Arrays.copyOf(arr_c1, arr_c1.length << 1);
                        }
                        this.cellsBusy = 0;
                        continue;
                    }
                    catch(Throwable throwable1) {
                    }
                    break;
                }
                this.cellsBusy = 0;
                throw throwable1;
            label_82:
                if(this.cellsBusy != 0 || this.c != arr_c1 || !ConcurrentHashMap.h.c(this, ConcurrentHashMap.l, 0, 1)) {
                    if(ConcurrentHashMap.h.d(this, ConcurrentHashMap.k, this.baseCount, this.baseCount + v)) {
                        return;
                    }
                    goto label_43;
                }
                else {
                    try {
                        if(this.c == arr_c1) {
                            c[] arr_c3 = new c[2];
                            arr_c3[v7 & 1] = new c(v);
                            this.c = arr_c3;
                            z3 = true;
                        }
                        else {
                            z3 = false;
                        }
                    }
                    catch(Throwable throwable2) {
                        this.cellsBusy = 0;
                        throw throwable2;
                    }
                    this.cellsBusy = 0;
                    if(!z3) {
                        goto label_43;
                    }
                }
            }
            else {
                int v3 = arr_c.length - 1;
                if(v3 >= 0) {
                    c c0 = arr_c[v3 & ThreadLocalRandom.b()];
                    if(c0 == null) {
                        z = true;
                        goto label_35;
                    }
                    else {
                        z = ConcurrentHashMap.h.d(c0, ConcurrentHashMap.m, c0.value, c0.value + v);
                        if(!z) {
                            goto label_35;
                        }
                        else if(v1 > 1) {
                            v2 = this.j();
                        label_13:
                            if(v1 >= 0) {
                                while(true) {
                                    int v4 = this.sizeCtl;
                                    if(v2 < ((long)v4)) {
                                        break;
                                    }
                                    l[] arr_l = this.a;
                                    if(arr_l == null || arr_l.length >= 0x40000000) {
                                        break;
                                    }
                                    int v5 = Integer.numberOfLeadingZeros(arr_l.length) | 0x8000;
                                    if(v4 < 0) {
                                        if(v4 >>> 16 != v5 || v4 == v5 + 1 || v4 == v5 + 0xFFFF) {
                                            break;
                                        }
                                        l[] arr_l1 = this.b;
                                        if(arr_l1 == null || this.transferIndex <= 0) {
                                            break;
                                        }
                                        if(ConcurrentHashMap.h.c(this, ConcurrentHashMap.i, v4, v4 + 1)) {
                                            this.m(arr_l, arr_l1);
                                        }
                                    }
                                    else if(ConcurrentHashMap.h.c(this, ConcurrentHashMap.i, v4, (v5 << 16) + 2)) {
                                        this.m(arr_l, null);
                                    }
                                    v2 = this.j();
                                }
                            }
                        }
                    }
                }
                else {
                    z = true;
                    goto label_35;
                }
            }
        }
    }

    static final boolean b(l[] arr_l, int v, l l0) {
        return ConcurrentHashMap.h.e(arr_l, (((long)v) << ConcurrentHashMap.o) + ((long)ConcurrentHashMap.n), l0);
    }

    static Class c(Object object0) {
        if(object0 instanceof Comparable) {
            Class class0 = object0.getClass();
            if(class0 == String.class) {
                return class0;
            }
            Type[] arr_type = class0.getGenericInterfaces();
            if(arr_type != null) {
                for(int v = 0; v < arr_type.length; ++v) {
                    Type type0 = arr_type[v];
                    if(type0 instanceof ParameterizedType && ((ParameterizedType)type0).getRawType() == Comparable.class) {
                        Type[] arr_type1 = ((ParameterizedType)type0).getActualTypeArguments();
                        if(arr_type1 == null || arr_type1.length != 1 || arr_type1[0] != class0) {
                            continue;
                        }
                        return class0;
                    }
                }
                return null;
            }
        }
        return null;
    }

    @Override
    public void clear() {
        l l1;
        l[] arr_l = this.a;
        long v = 0L;
        while(true) {
            int v1 = 0;
        label_3:
            if(arr_l == null || v1 >= arr_l.length) {
                break;
            }
            l l0 = ConcurrentHashMap.k(arr_l, v1);
            if(l0 == null) {
                ++v1;
                goto label_3;
            }
            int v2 = l0.a;
            if(v2 == -1) {
                arr_l = this.d(arr_l, l0);
                continue;
            }
            synchronized(l0) {
                if(ConcurrentHashMap.k(arr_l, v1) == l0) {
                    if(v2 >= 0) {
                        l1 = l0;
                    }
                    else if(l0 instanceof q) {
                        l1 = ((q)l0).f;
                    }
                    else {
                        l1 = null;
                    }
                    while(l1 != null) {
                        --v;
                        l1 = l1.d;
                    }
                    ConcurrentHashMap.h(arr_l, v1, null);
                    ++v1;
                }
            }
            goto label_3;
        }
        if(v != 0L) {
            this.a(v, -1);
        }
    }

    @Override  // j$.util.Map
    public final Object compute(Object object0, BiFunction biFunction0) {
        l l1;
        if(object0 == null || biFunction0 == null) {
            throw null;
        }
        int v = ConcurrentHashMap.i(object0.hashCode());
        l[] arr_l = this.a;
        int v1 = 0;
        Object object1 = null;
        int v2 = 0;
        while(true) {
            if(arr_l == null || arr_l.length == 0) {
                arr_l = this.e();
                continue;
            }
            int v3 = arr_l.length - 1 & v;
            l l0 = ConcurrentHashMap.k(arr_l, v3);
            if(l0 == null) {
                m m0 = new m();
                synchronized(m0) {
                    if(ConcurrentHashMap.b(arr_l, v3, m0)) {
                        goto label_15;
                    }
                    goto label_27;
                }
                try {
                label_15:
                    object1 = biFunction0.apply(object0, null);
                    if(object1 == null) {
                        l1 = null;
                    }
                    else {
                        l1 = new l(v, object0, object1);
                        v2 = 1;
                    }
                    goto label_25;
                }
                catch(Throwable throwable1) {
                    ConcurrentHashMap.h(arr_l, v3, null);
                    throw throwable1;
                label_25:
                    ConcurrentHashMap.h(arr_l, v3, l1);
                    v1 = 1;
                }
            label_27:
                if(v1 == 0) {
                    continue;
                }
                break;
            }
            int v4 = l0.a;
            if(v4 == -1) {
                arr_l = this.d(arr_l, l0);
                continue;
            }
            synchronized(l0) {
                if(ConcurrentHashMap.k(arr_l, v3) == l0) {
                    if(v4 >= 0) {
                        l l2 = null;
                        l l3 = l0;
                        v1 = 1;
                        while(true) {
                            if(l3.a == v && (l3.b == object0 || l3.b != null && object0.equals(l3.b))) {
                                Object object2 = biFunction0.apply(object0, l3.c);
                                if(object2 == null) {
                                    l l4 = l3.d;
                                    if(l2 == null) {
                                        ConcurrentHashMap.h(arr_l, v3, l4);
                                    }
                                    else {
                                        l2.d = l4;
                                    }
                                    object1 = null;
                                    v2 = -1;
                                }
                                else {
                                    l3.c = object2;
                                    object1 = object2;
                                }
                                break;
                            }
                            l l5 = l3.d;
                            if(l5 == null) {
                                Object object3 = biFunction0.apply(object0, null);
                                if(object3 == null) {
                                    object1 = null;
                                }
                                else {
                                    if(l3.d != null) {
                                        throw new IllegalStateException("Recursive update");
                                    }
                                    l3.d = new l(v, object0, object3);
                                    object1 = object3;
                                    v2 = 1;
                                }
                                break;
                            }
                            ++v1;
                            l2 = l3;
                            l3 = l5;
                        }
                    }
                    else if(l0 instanceof q) {
                        r r0 = ((q)l0).e;
                        r r1 = r0 == null ? null : r0.b(v, object0, null);
                        Object object4 = biFunction0.apply(object0, (r1 == null ? null : r1.c));
                        if(object4 == null) {
                            if(r1 != null) {
                                if(((q)l0).f(r1)) {
                                    ConcurrentHashMap.h(arr_l, v3, ConcurrentHashMap.p(((q)l0).f));
                                }
                                v2 = -1;
                            }
                        }
                        else if(r1 == null) {
                            ((q)l0).e(v, object0, object4);
                            v2 = 1;
                        }
                        else {
                            r1.c = object4;
                        }
                        object1 = object4;
                        v1 = 1;
                    }
                    else if(l0 instanceof m) {
                        throw new IllegalStateException("Recursive update");
                    }
                }
            }
            if(v1 == 0) {
                continue;
            }
            else if(v1 >= 8) {
                this.n(arr_l, v3);
                break;
            }
            else {
                break;
            }
            return object1;
        }
        if(v2 != 0) {
            this.a(((long)v2), v1);
        }
        return object1;
    }

    @Override  // j$.util.Map
    public final Object computeIfAbsent(Object object0, Function function0) {
        l l1;
        if(object0 == null || function0 == null) {
            throw null;
        }
        int v = ConcurrentHashMap.i(object0.hashCode());
        l[] arr_l = this.a;
        Object object1 = null;
        int v1 = 0;
        while(true) {
            if(arr_l == null || arr_l.length == 0) {
                arr_l = this.e();
                continue;
            }
            int v2 = arr_l.length - 1 & v;
            l l0 = ConcurrentHashMap.k(arr_l, v2);
            boolean z = true;
            if(l0 == null) {
                m m0 = new m();
                synchronized(m0) {
                    if(ConcurrentHashMap.b(arr_l, v2, m0)) {
                        object1 = function0.apply(object0);
                        l1 = object1 == null ? null : new l(v, object0, object1);
                        goto label_24;
                    }
                    goto label_26;
                }
                try {
                    object1 = function0.apply(object0);
                    l1 = object1 == null ? null : new l(v, object0, object1);
                    goto label_24;
                }
                catch(Throwable throwable1) {
                    ConcurrentHashMap.h(arr_l, v2, null);
                    throw throwable1;
                label_24:
                    ConcurrentHashMap.h(arr_l, v2, l1);
                    v1 = 1;
                }
            label_26:
                if(v1 == 0) {
                    continue;
                }
                break;
            }
            int v3 = l0.a;
            if(v3 == -1) {
                arr_l = this.d(arr_l, l0);
                continue;
            }
            if(v3 == v && (l0.b == object0 || l0.b != null && object0.equals(l0.b))) {
                Object object2 = l0.c;
                if(object2 != null) {
                    return object2;
                }
            }
            synchronized(l0) {
                if(ConcurrentHashMap.k(arr_l, v2) == l0) {
                    if(v3 >= 0) {
                        l l2 = l0;
                        v1 = 1;
                        while(true) {
                            if(l2.a == v && (l2.b == object0 || l2.b != null && object0.equals(l2.b))) {
                                object1 = l2.c;
                                break;
                            }
                            l l3 = l2.d;
                            if(l3 == null) {
                                Object object3 = function0.apply(object0);
                                if(object3 == null) {
                                    object1 = null;
                                    break;
                                }
                                else {
                                    if(l2.d != null) {
                                        throw new IllegalStateException("Recursive update");
                                    }
                                    l2.d = new l(v, object0, object3);
                                    object1 = object3;
                                    goto label_82;
                                }
                            }
                            ++v1;
                            l2 = l3;
                        }
                    }
                    else if(l0 instanceof q) {
                        r r0 = ((q)l0).e;
                        if(r0 == null) {
                            object1 = function0.apply(object0);
                            if(object1 != null) {
                                ((q)l0).e(v, object0, object1);
                                v1 = 2;
                                goto label_82;
                            }
                        }
                        else {
                            r r1 = r0.b(v, object0, null);
                            if(r1 != null) {
                                object1 = r1.c;
                            }
                        }
                        z = false;
                        v1 = 2;
                        goto label_82;
                    }
                    else if(l0 instanceof m) {
                        throw new IllegalStateException("Recursive update");
                    }
                }
                z = false;
            }
        label_82:
            if(v1 == 0) {
                continue;
            }
            else {
                if(v1 >= 8) {
                    this.n(arr_l, v2);
                }
                if(z) {
                    break;
                }
                return object1;
            }
            return object1;
        }
        if(object1 != null) {
            this.a(1L, v1);
        }
        return object1;
    }

    @Override  // j$.util.Map
    public final Object computeIfPresent(Object object0, BiFunction biFunction0) {
        if(object0 == null || biFunction0 == null) {
            throw null;
        }
        int v = ConcurrentHashMap.i(object0.hashCode());
        l[] arr_l = this.a;
        int v1 = 0;
        Object object1 = null;
        int v2 = 0;
        while(true) {
            if(arr_l == null || arr_l.length == 0) {
                arr_l = this.e();
            }
            else {
                int v3 = arr_l.length - 1 & v;
                l l0 = ConcurrentHashMap.k(arr_l, v3);
                if(l0 == null) {
                    break;
                }
                int v4 = l0.a;
                if(v4 == -1) {
                    arr_l = this.d(arr_l, l0);
                }
                else {
                    synchronized(l0) {
                        if(ConcurrentHashMap.k(arr_l, v3) == l0) {
                            if(v4 >= 0) {
                                v2 = 1;
                                l l1 = null;
                                for(l l2 = l0; true; l2 = l4) {
                                    if(l2.a == v && (l2.b == object0 || l2.b != null && object0.equals(l2.b))) {
                                        object1 = biFunction0.apply(object0, l2.c);
                                        if(object1 == null) {
                                            l l3 = l2.d;
                                            if(l1 == null) {
                                                ConcurrentHashMap.h(arr_l, v3, l3);
                                            }
                                            else {
                                                l1.d = l3;
                                            }
                                            v1 = -1;
                                        }
                                        else {
                                            l2.c = object1;
                                        }
                                        break;
                                    }
                                    l l4 = l2.d;
                                    if(l4 == null) {
                                        break;
                                    }
                                    ++v2;
                                    l1 = l2;
                                }
                            }
                            else if(l0 instanceof q) {
                                r r0 = ((q)l0).e;
                                if(r0 != null) {
                                    r r1 = r0.b(v, object0, null);
                                    if(r1 != null) {
                                        object1 = biFunction0.apply(object0, r1.c);
                                        if(object1 == null) {
                                            if(((q)l0).f(r1)) {
                                                ConcurrentHashMap.h(arr_l, v3, ConcurrentHashMap.p(((q)l0).f));
                                            }
                                            v1 = -1;
                                        }
                                        else {
                                            r1.c = object1;
                                        }
                                    }
                                }
                                v2 = 2;
                            }
                            else if(l0 instanceof m) {
                                throw new IllegalStateException("Recursive update");
                            }
                        }
                    }
                    if(v2 != 0) {
                        break;
                    }
                }
            }
        }
        if(v1 != 0) {
            this.a(((long)v1), v2);
        }
        return object1;
    }

    @Override
    public final boolean containsKey(Object object0) {
        return this.get(object0) != null;
    }

    @Override
    public final boolean containsValue(Object object0) {
        object0.getClass();
        l[] arr_l = this.a;
        if(arr_l != null) {
            p p0 = new p(arr_l, arr_l.length, 0, arr_l.length);
            l l0;
            while((l0 = p0.a()) != null) {
                if(l0.c == object0 || l0.c != null && object0.equals(l0.c)) {
                    return true;
                }
            }
        }
        return false;
    }

    final l[] d(l[] arr_l, l l0) {
        if(l0 instanceof h) {
            l[] arr_l1 = ((h)l0).e;
            int v = Integer.numberOfLeadingZeros(arr_l.length);
            while(arr_l1 == this.b && this.a == arr_l) {
                int v1 = this.sizeCtl;
                if(v1 >= 0 || v1 >>> 16 != (v | 0x8000) || v1 == (v | 0x8000) + 1 || v1 == 0xFFFF + (v | 0x8000) || this.transferIndex <= 0) {
                    break;
                }
                if(ConcurrentHashMap.h.c(this, ConcurrentHashMap.i, v1, v1 + 1)) {
                    this.m(arr_l, arr_l1);
                    return arr_l1;
                }
                if(false) {
                    break;
                }
            }
            return arr_l1;
        }
        return this.a;
    }

    private final l[] e() {
        int v;
        while(true) {
            l[] arr_l = this.a;
            if(arr_l != null && arr_l.length != 0) {
                return arr_l;
            }
            v = this.sizeCtl;
            if(v < 0) {
                Thread.yield();
            }
            else if(ConcurrentHashMap.h.c(this, ConcurrentHashMap.i, v, -1)) {
                break;
            }
        }
        try {
            l[] arr_l1 = this.a;
            if(arr_l1 == null || arr_l1.length == 0) {
                int v2 = v <= 0 ? 16 : v;
                l[] arr_l2 = new l[v2];
                this.a = arr_l2;
                v = v2 - (v2 >>> 2);
                arr_l1 = arr_l2;
            }
            return arr_l1;
        }
        finally {
            this.sizeCtl = v;
        }
    }

    @Override
    public final Set entrySet() {
        Set set0 = this.f;
        if(set0 != null) {
            return set0;
        }
        e e0 = new e(this);  // 初始化器: Lj$/util/concurrent/b;-><init>(Lj$/util/concurrent/ConcurrentHashMap;)V
        this.f = e0;
        return e0;
    }

    @Override
    public final boolean equals(Object object0) {
        if(object0 != this) {
            if(!(object0 instanceof Map)) {
                return false;
            }
            int v = this.a == null ? 0 : this.a.length;
            p p0 = new p(this.a, v, 0, v);
            l l0;
            while((l0 = p0.a()) != null) {
                Object object1 = l0.c;
                Object object2 = ((Map)object0).get(l0.b);
                if(object2 == null || object2 != object1 && !object2.equals(object1)) {
                    return false;
                }
            }
            for(Object object3: ((Map)object0).entrySet()) {
                Object object4 = ((Map.Entry)object3).getKey();
                if(object4 != null) {
                    Object object5 = ((Map.Entry)object3).getValue();
                    if(object5 == null) {
                        return false;
                    }
                    Object object6 = this.get(object4);
                    if(object6 == null || object5 != object6 && !object5.equals(object6)) {
                        return false;
                    }
                    continue;
                }
                return false;
            }
        }
        return true;
    }

    final Object f(Object object0, Object object1, boolean z) {
        Object object3;
        if(object0 == null || object1 == null) {
            throw null;
        }
        int v = ConcurrentHashMap.i(object0.hashCode());
        l[] arr_l = this.a;
        int v1 = 0;
        while(true) {
            if(arr_l == null || arr_l.length == 0) {
                arr_l = this.e();
            }
            else {
                int v2 = arr_l.length - 1 & v;
                l l0 = ConcurrentHashMap.k(arr_l, v2);
                if(l0 == null) {
                    if(!ConcurrentHashMap.b(arr_l, v2, new l(v, object0, object1))) {
                        continue;
                    }
                    break;
                }
                int v3 = l0.a;
                if(v3 == -1) {
                    arr_l = this.d(arr_l, l0);
                }
                else {
                    if(z && v3 == v && (l0.b == object0 || l0.b != null && object0.equals(l0.b))) {
                        Object object2 = l0.c;
                        if(object2 != null) {
                            return object2;
                        }
                    }
                    synchronized(l0) {
                        if(ConcurrentHashMap.k(arr_l, v2) == l0) {
                            if(v3 >= 0) {
                                v1 = 1;
                                l l1 = l0;
                                while(true) {
                                    if(l1.a == v && (l1.b == object0 || l1.b != null && object0.equals(l1.b))) {
                                        object3 = l1.c;
                                        if(!z) {
                                            l1.c = object1;
                                        }
                                        goto label_53;
                                    }
                                    l l2 = l1.d;
                                    if(l2 == null) {
                                        l1.d = new l(v, object0, object1);
                                        break;
                                    }
                                    ++v1;
                                    l1 = l2;
                                }
                            }
                            else if(l0 instanceof q) {
                                r r0 = ((q)l0).e(v, object0, object1);
                                if(r0 == null) {
                                    object3 = null;
                                }
                                else {
                                    Object object4 = r0.c;
                                    if(!z) {
                                        r0.c = object1;
                                    }
                                    object3 = object4;
                                }
                                v1 = 2;
                                goto label_53;
                            }
                            else if(l0 instanceof m) {
                                throw new IllegalStateException("Recursive update");
                            }
                        }
                        object3 = null;
                    }
                label_53:
                    if(v1 != 0) {
                        if(v1 >= 8) {
                            this.n(arr_l, v2);
                        }
                        if(object3 == null) {
                            break;
                        }
                        return object3;
                    }
                }
            }
        }
        this.a(1L, v1);
        return null;
    }

    @Override  // j$.util.Map
    public final void forEach(BiConsumer biConsumer0) {
        biConsumer0.getClass();
        l[] arr_l = this.a;
        if(arr_l != null) {
            p p0 = new p(arr_l, arr_l.length, 0, arr_l.length);
            l l0;
            while((l0 = p0.a()) != null) {
                biConsumer0.accept(l0.b, l0.c);
            }
        }
    }

    public void forEachValue(long v, Consumer consumer0) {
        int v4;
        consumer0.getClass();
        if(v == 0x7FFFFFFFFFFFFFFFL) {
            v4 = 0;
        }
        else {
            long v1 = this.j();
            if(v1 <= 1L || v1 < v) {
                v4 = 0;
            }
            else {
                int v2 = ForkJoinPool.getCommonPoolParallelism() << 2;
                if(v > 0L) {
                    long v3 = v1 / v;
                    if(v3 < ((long)v2)) {
                        v2 = (int)v3;
                    }
                }
                v4 = v2;
            }
        }
        new g(null, v4, 0, 0, this.a, consumer0).invoke();
    }

    final Object g(Object object0, Object object1, Object object2) {
        Object object3;
        int v = ConcurrentHashMap.i(object0.hashCode());
        l[] arr_l = this.a;
        while(arr_l != null && arr_l.length != 0) {
            int v1 = arr_l.length - 1 & v;
            l l0 = ConcurrentHashMap.k(arr_l, v1);
            if(l0 == null) {
                break;
            }
            int v2 = l0.a;
            if(v2 == -1) {
                arr_l = this.d(arr_l, l0);
            }
            else {
                boolean z = true;
                synchronized(l0) {
                    if(ConcurrentHashMap.k(arr_l, v1) != l0) {
                        z = false;
                        object3 = null;
                    }
                    else if(v2 >= 0) {
                        l l1 = null;
                        l l2 = l0;
                        while(true) {
                            if(l2.a == v && (l2.b == object0 || l2.b != null && object0.equals(l2.b))) {
                                object3 = l2.c;
                                if(object2 != null && object2 != object3 && (object3 == null || !object2.equals(object3))) {
                                    break;
                                }
                                else if(object1 != null) {
                                    l2.c = object1;
                                    goto label_62;
                                }
                                else {
                                    if(l1 == null) {
                                        ConcurrentHashMap.h(arr_l, v1, l2.d);
                                    }
                                    else {
                                        l1.d = l2.d;
                                    }
                                    goto label_62;
                                }
                            }
                            l l3 = l2.d;
                            if(l3 == null) {
                                break;
                            }
                            l1 = l2;
                            l2 = l3;
                        }
                        object3 = null;
                    }
                    else if(l0 instanceof q) {
                        r r0 = ((q)l0).e;
                        if(r0 == null) {
                            object3 = null;
                        }
                        else {
                            r r1 = r0.b(v, object0, null);
                            if(r1 == null) {
                                object3 = null;
                            }
                            else {
                                object3 = r1.c;
                                if(object2 != null && object2 != object3 && (object3 == null || !object2.equals(object3))) {
                                    object3 = null;
                                }
                                else if(object1 != null) {
                                    r1.c = object1;
                                }
                                else if(((q)l0).f(r1)) {
                                    ConcurrentHashMap.h(arr_l, v1, ConcurrentHashMap.p(((q)l0).f));
                                }
                            }
                        }
                    }
                    else {
                        if(l0 instanceof m) {
                            throw new IllegalStateException("Recursive update");
                        }
                        z = false;
                        object3 = null;
                    }
                }
            label_62:
                if(z) {
                    if(object3 == null) {
                        break;
                    }
                    if(object1 == null) {
                        this.a(-1L, -1);
                    }
                    return object3;
                }
                if(false) {
                    break;
                }
            }
        }
        return null;
    }

    @Override
    public Object get(Object object0) {
        int v = ConcurrentHashMap.i(object0.hashCode());
        l[] arr_l = this.a;
        if(arr_l != null && arr_l.length > 0) {
            l l0 = ConcurrentHashMap.k(arr_l, arr_l.length - 1 & v);
            if(l0 != null) {
                int v1 = l0.a;
                if(v1 == v) {
                    if(l0.b == object0 || l0.b != null && object0.equals(l0.b)) {
                        return l0.c;
                    }
                }
                else if(v1 < 0) {
                    l l1 = l0.a(v, object0);
                    return l1 == null ? null : l1.c;
                }
                while(true) {
                    l0 = l0.d;
                    if(l0 == null) {
                        break;
                    }
                    if(l0.a == v && (l0.b == object0 || l0.b != null && object0.equals(l0.b))) {
                        return l0.c;
                    }
                }
            }
        }
        return null;
    }

    @Override  // j$.util.Map
    public final Object getOrDefault(Object object0, Object object1) {
        Object object2 = this.get(object0);
        return object2 == null ? object1 : object2;
    }

    static final void h(l[] arr_l, int v, l l0) {
        ConcurrentHashMap.h.l(arr_l, (((long)v) << ConcurrentHashMap.o) + ((long)ConcurrentHashMap.n), l0);
    }

    @Override
    public final int hashCode() {
        l[] arr_l = this.a;
        int v = 0;
        if(arr_l != null) {
            p p0 = new p(arr_l, arr_l.length, 0, arr_l.length);
            l l0;
            while((l0 = p0.a()) != null) {
                v += l0.c.hashCode() ^ l0.b.hashCode();
            }
        }
        return v;
    }

    static final int i(int v) {
        return (v ^ v >>> 16) & 0x7FFFFFFF;
    }

    @Override
    public final boolean isEmpty() {
        return this.j() <= 0L;
    }

    final long j() {
        c[] arr_c = this.c;
        long v = this.baseCount;
        if(arr_c != null) {
            for(int v1 = 0; v1 < arr_c.length; ++v1) {
                c c0 = arr_c[v1];
                if(c0 != null) {
                    v += c0.value;
                }
            }
        }
        return v;
    }

    static final l k(l[] arr_l, int v) {
        return (l)ConcurrentHashMap.h.g(arr_l, (((long)v) << ConcurrentHashMap.o) + ((long)ConcurrentHashMap.n));
    }

    @Override
    public final Set keySet() {
        Set set0 = this.d;
        if(set0 != null) {
            return set0;
        }
        KeySetView concurrentHashMap$KeySetView0 = new KeySetView(this, null);
        this.d = concurrentHashMap$KeySetView0;
        return concurrentHashMap$KeySetView0;
    }

    private static final int l(int v) {
        int v1 = Integer.numberOfLeadingZeros(v - 1);
        if(-1 >>> v1 < 0) {
            return 1;
        }
        return -1 >>> v1 < 0x40000000 ? (-1 >>> v1) + 1 : 0x40000000;
    }

    private final void m(l[] arr_l, l[] arr_l1) {
        l l8;
        l l7;
        int v16;
        l l4;
        int v10;
        int v8;
        int v7;
        int v6;
        l[] arr_l3;
        int v = ConcurrentHashMap.g <= 1 ? arr_l.length : (arr_l.length >>> 3) / ConcurrentHashMap.g;
        int v1 = v >= 16 ? v : 16;
        if(arr_l1 == null) {
            try {
                l[] arr_l2 = new l[arr_l.length << 1];
                this.b = arr_l2;
                this.transferIndex = arr_l.length;
                arr_l3 = arr_l2;
            }
            catch(Throwable unused_ex) {
                this.sizeCtl = 0x7FFFFFFF;
                return;
            }
        }
        else {
            arr_l3 = arr_l1;
        }
        h h0 = new h(arr_l3);
        int v2 = 0;
        int v3 = 0;
        boolean z = true;
        boolean z1 = false;
        while(true) {
            l l0 = null;
            if(!z) {
                if(v2 >= 0 && v2 < arr_l.length) {
                    int v9 = v2 + arr_l.length;
                    if(v9 < arr_l3.length) {
                        l l1 = ConcurrentHashMap.k(arr_l, v2);
                        if(l1 == null) {
                            z = ConcurrentHashMap.b(arr_l, v2, h0);
                            v10 = v1;
                        }
                        else {
                            int v11 = l1.a;
                            if(v11 == -1) {
                                v10 = v1;
                                z = true;
                            }
                            else {
                                synchronized(l1) {
                                    if(ConcurrentHashMap.k(arr_l, v2) != l1) {
                                        v10 = v1;
                                    }
                                    else if(v11 >= 0) {
                                        int v13 = v11 & arr_l.length;
                                        l l2 = l1.d;
                                        l l3 = l1;
                                        while(l2 != null) {
                                            int v14 = l2.a & arr_l.length;
                                            if(v14 != v13) {
                                                l3 = l2;
                                                v13 = v14;
                                            }
                                            l2 = l2.d;
                                        }
                                        if(v13 == 0) {
                                            l4 = null;
                                            l0 = l3;
                                        }
                                        else {
                                            l4 = l3;
                                        }
                                        l l5 = l1;
                                        while(l5 != l3) {
                                            int v15 = l5.a;
                                            Object object0 = l5.b;
                                            Object object1 = l5.c;
                                            if((v15 & arr_l.length) == 0) {
                                                v16 = v1;
                                                l0 = new l(v15, object0, object1, l0);
                                            }
                                            else {
                                                v16 = v1;
                                                l4 = new l(v15, object0, object1, l4);
                                            }
                                            l5 = l5.d;
                                            v1 = v16;
                                        }
                                        v10 = v1;
                                        ConcurrentHashMap.h(arr_l3, v2, l0);
                                        ConcurrentHashMap.h(arr_l3, v9, l4);
                                        ConcurrentHashMap.h(arr_l, v2, h0);
                                        z = true;
                                    }
                                    else {
                                        v10 = v1;
                                        if(l1 instanceof q) {
                                            r r0 = null;
                                            r r1 = null;
                                            l l6 = ((q)l1).f;
                                            int v17 = 0;
                                            int v18 = 0;
                                            r r2 = null;
                                            while(l6 != null) {
                                                r r3 = new r(l6.a, l6.b, l6.c, null, null);
                                                if((l6.a & arr_l.length) == 0) {
                                                    r3.h = r1;
                                                    if(r1 == null) {
                                                        l0 = r3;
                                                    }
                                                    else {
                                                        r1.d = r3;
                                                    }
                                                    ++v17;
                                                    r1 = r3;
                                                }
                                                else {
                                                    r3.h = r0;
                                                    if(r0 == null) {
                                                        r2 = r3;
                                                    }
                                                    else {
                                                        r0.d = r3;
                                                    }
                                                    ++v18;
                                                    r0 = r3;
                                                }
                                                l6 = l6.d;
                                            }
                                            if(v17 <= 6) {
                                                l7 = ConcurrentHashMap.p(((r)l0));
                                            }
                                            else {
                                                l7 = v18 == 0 ? ((q)l1) : new q(((r)l0));
                                            }
                                            if(v18 <= 6) {
                                                l8 = ConcurrentHashMap.p(r2);
                                            }
                                            else {
                                                l8 = v17 == 0 ? ((q)l1) : new q(r2);
                                            }
                                            ConcurrentHashMap.h(arr_l3, v2, l7);
                                            ConcurrentHashMap.h(arr_l3, v9, l8);
                                            ConcurrentHashMap.h(arr_l, v2, h0);
                                            z = true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                else {
                    v10 = v1;
                    if(z1) {
                        this.b = null;
                        this.a = arr_l3;
                        this.sizeCtl = (arr_l.length << 1) - (arr_l.length >>> 1);
                        return;
                    }
                    int v19 = this.sizeCtl;
                    if(ConcurrentHashMap.h.c(this, ConcurrentHashMap.i, v19, v19 - 1)) {
                        if(v19 - 2 != (Integer.numberOfLeadingZeros(arr_l.length) | 0x8000) << 16) {
                            return;
                        }
                        v2 = arr_l.length;
                        z = true;
                        z1 = true;
                    }
                }
                v1 = v10;
            }
            else if(v2 - 1 < v3 && !z1) {
                int v4 = this.transferIndex;
                if(v4 <= 0) {
                    v2 = -1;
                    z = false;
                }
                else {
                    j..sun.misc.a a0 = ConcurrentHashMap.h;
                    long v5 = ConcurrentHashMap.j;
                    if(v4 > v1) {
                        v6 = v3;
                        v7 = v4 - v1;
                        v8 = v2 - 1;
                    }
                    else {
                        v8 = v2 - 1;
                        v6 = v3;
                        v7 = 0;
                    }
                    v3 = v7;
                    if(a0.c(this, v5, v4, v7)) {
                        v2 = v4 - 1;
                        z = false;
                    }
                    else {
                        v3 = v6;
                        v2 = v8;
                    }
                }
            }
            else {
                --v2;
                z = false;
            }
        }
    }

    @Override  // j$.util.Map
    public final Object merge(Object object0, Object object1, BiFunction biFunction0) {
        int v4;
        if(object0 == null || object1 == null || biFunction0 == null) {
            throw null;
        }
        int v = ConcurrentHashMap.i(object0.hashCode());
        l[] arr_l = this.a;
        int v1 = 0;
        Object object2 = null;
        int v2 = 0;
        while(true) {
            if(arr_l == null || arr_l.length == 0) {
                arr_l = this.e();
                continue;
            }
            int v3 = arr_l.length - 1 & v;
            l l0 = ConcurrentHashMap.k(arr_l, v3);
            v4 = 1;
            if(l0 == null) {
                if(!ConcurrentHashMap.b(arr_l, v3, new l(v, object0, object1))) {
                    continue;
                }
                break;
            }
            int v5 = l0.a;
            if(v5 == -1) {
                arr_l = this.d(arr_l, l0);
                continue;
            }
            synchronized(l0) {
                if(ConcurrentHashMap.k(arr_l, v3) == l0) {
                    if(v5 >= 0) {
                        l l1 = null;
                        l l2 = l0;
                        v1 = 1;
                        while(true) {
                            if(l2.a == v && (l2.b == object0 || l2.b != null && object0.equals(l2.b))) {
                                Object object3 = biFunction0.apply(l2.c, object1);
                                if(object3 == null) {
                                    l l3 = l2.d;
                                    if(l1 == null) {
                                        ConcurrentHashMap.h(arr_l, v3, l3);
                                    }
                                    else {
                                        l1.d = l3;
                                    }
                                    object2 = null;
                                    v2 = -1;
                                }
                                else {
                                    l2.c = object3;
                                    object2 = object3;
                                }
                                break;
                            }
                            l l4 = l2.d;
                            if(l4 == null) {
                                l2.d = new l(v, object0, object1);
                                object2 = object1;
                                v2 = 1;
                                break;
                            }
                            ++v1;
                            l1 = l2;
                            l2 = l4;
                        }
                    }
                    else if(l0 instanceof q) {
                        r r0 = ((q)l0).e;
                        r r1 = r0 == null ? null : r0.b(v, object0, null);
                        Object object4 = r1 == null ? object1 : biFunction0.apply(r1.c, object1);
                        if(object4 == null) {
                            if(r1 != null) {
                                if(((q)l0).f(r1)) {
                                    ConcurrentHashMap.h(arr_l, v3, ConcurrentHashMap.p(((q)l0).f));
                                }
                                v2 = -1;
                            }
                        }
                        else if(r1 == null) {
                            ((q)l0).e(v, object0, object4);
                            v2 = 1;
                        }
                        else {
                            r1.c = object4;
                        }
                        v1 = 2;
                        object2 = object4;
                    }
                    else if(l0 instanceof m) {
                        throw new IllegalStateException("Recursive update");
                    }
                }
            }
            if(v1 == 0) {
                continue;
            }
            else {
                if(v1 >= 8) {
                    this.n(arr_l, v3);
                }
                v4 = v2;
                object1 = object2;
                break;
            }
            return object1;
        }
        if(v4 != 0) {
            this.a(((long)v4), v1);
        }
        return object1;
    }

    private final void n(l[] arr_l, int v) {
        if(arr_l.length < 0x40) {
            this.o(arr_l.length << 1);
            return;
        }
        l l0 = ConcurrentHashMap.k(arr_l, v);
        if(l0 != null && l0.a >= 0) {
            synchronized(l0) {
                if(ConcurrentHashMap.k(arr_l, v) == l0) {
                    r r0 = null;
                    l l1 = l0;
                    for(r r1 = null; l1 != null; r1 = r2) {
                        r r2 = new r(l1.a, l1.b, l1.c, null, null);
                        r2.h = r1;
                        if(r1 == null) {
                            r0 = r2;
                        }
                        else {
                            r1.d = r2;
                        }
                        l1 = l1.d;
                    }
                    ConcurrentHashMap.h(arr_l, v, new q(r0));
                }
            }
        }
    }

    public static KeySetView newKeySet(int v) {
        return new KeySetView(new ConcurrentHashMap(v), Boolean.TRUE);
    }

    private final void o(int v) {
        int v1 = v < 0x20000000 ? ConcurrentHashMap.l(v + (v >>> 1) + 1) : 0x40000000;
        int v2;
        while((v2 = this.sizeCtl) >= 0) {
            l[] arr_l = this.a;
            if(arr_l != null && arr_l.length != 0) {
                if(v1 <= v2 || arr_l.length >= 0x40000000) {
                    break;
                }
                if(arr_l != this.a || !ConcurrentHashMap.h.c(this, ConcurrentHashMap.i, v2, ((Integer.numberOfLeadingZeros(arr_l.length) | 0x8000) << 16) + 2)) {
                    continue;
                }
                this.m(arr_l, null);
            }
            else {
                int v3 = v2 <= v1 ? v1 : v2;
                if(ConcurrentHashMap.h.c(this, ConcurrentHashMap.i, v2, -1)) {
                    try {
                        if(this.a == arr_l) {
                            this.a = new l[v3];
                            v2 = v3 - (v3 >>> 2);
                        }
                    }
                    finally {
                        this.sizeCtl = v2;
                    }
                }
            }
        }
    }

    static l p(r r0) {
        l l0 = null;
        for(l l1 = null; r0 != null; l1 = l2) {
            l l2 = new l(r0.a, r0.b, r0.c);
            if(l1 == null) {
                l0 = l2;
            }
            else {
                l1.d = l2;
            }
            r0 = r0.d;
        }
        return l0;
    }

    @Override
    public Object put(Object object0, Object object1) {
        return this.f(object0, object1, false);
    }

    @Override
    public void putAll(Map map0) {
        this.o(map0.size());
        for(Object object0: map0.entrySet()) {
            this.f(((Map.Entry)object0).getKey(), ((Map.Entry)object0).getValue(), false);
        }
    }

    @Override  // j$.util.Map
    public Object putIfAbsent(Object object0, Object object1) {
        return this.f(object0, object1, true);
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        this.sizeCtl = -1;
        objectInputStream0.defaultReadObject();
        long v = 0L;
        long v1 = 0L;
        l l0;
        for(l0 = null; true; l0 = new l(ConcurrentHashMap.i(object0.hashCode()), object0, object1, l0)) {
            Object object0 = objectInputStream0.readObject();
            Object object1 = objectInputStream0.readObject();
            if(object0 == null || object1 == null) {
                break;
            }
            ++v1;
        }
        if(v1 == 0L) {
            this.sizeCtl = 0;
            return;
        }
        long v2 = (long)(((double)(((float)v1) / 0.75f)) + 1.0);
        int v3 = v2 < 0x40000000L ? ConcurrentHashMap.l(((int)v2)) : 0x40000000;
        l[] arr_l = new l[v3];
        while(l0 != null) {
            l l1 = l0.d;
            int v4 = l0.a;
            int v5 = v4 & v3 - 1;
            l l2 = ConcurrentHashMap.k(arr_l, v5);
            boolean z = true;
            if(l2 != null) {
                Object object2 = l0.b;
                if(l2.a < 0) {
                    if(((q)l2).e(v4, object2, l0.c) == null) {
                        ++v;
                    }
                    z = false;
                }
                else {
                    l l3 = l2;
                    int v6 = 0;
                    while(l3 != null) {
                        if(l3.a == v4 && (l3.b == object2 || l3.b != null && object2.equals(l3.b))) {
                            z = false;
                            break;
                        }
                        ++v6;
                        l3 = l3.d;
                    }
                    if(z && v6 >= 8) {
                        ++v;
                        l0.d = l2;
                        l l4 = l0;
                        r r0 = null;
                        for(r r1 = null; l4 != null; r1 = r2) {
                            r r2 = new r(l4.a, l4.b, l4.c, null, null);
                            r2.h = r1;
                            if(r1 == null) {
                                r0 = r2;
                            }
                            else {
                                r1.d = r2;
                            }
                            l4 = l4.d;
                        }
                        ConcurrentHashMap.h(arr_l, v5, new q(r0));
                        z = false;
                    }
                }
            }
            if(z) {
                ++v;
                l0.d = l2;
                ConcurrentHashMap.h(arr_l, v5, l0);
            }
            l0 = l1;
        }
        this.a = arr_l;
        this.sizeCtl = v3 - (v3 >>> 2);
        this.baseCount = v;
    }

    @Override
    public Object remove(Object object0) {
        return this.g(object0, null, null);
    }

    @Override  // j$.util.Map
    public boolean remove(Object object0, Object object1) {
        object0.getClass();
        return object1 != null && this.g(object0, null, object1) != null;
    }

    @Override  // j$.util.Map
    public final Object replace(Object object0, Object object1) {
        if(object0 == null || object1 == null) {
            throw null;
        }
        return this.g(object0, object1, null);
    }

    @Override  // j$.util.Map
    public final boolean replace(Object object0, Object object1, Object object2) {
        if(object0 == null || object1 == null || object2 == null) {
            throw null;
        }
        return this.g(object0, object2, object1) != null;
    }

    @Override  // j$.util.Map
    public final void replaceAll(BiFunction biFunction0) {
        Object object3;
        Object object0;
        biFunction0.getClass();
        l[] arr_l = this.a;
        if(arr_l != null) {
            p p0 = new p(arr_l, arr_l.length, 0, arr_l.length);
        alab1:
            while(true) {
                do {
                    l l0 = p0.a();
                    if(l0 == null) {
                        break alab1;
                    }
                    object0 = l0.c;
                    Object object1 = l0.b;
                label_8:
                    Object object2 = biFunction0.apply(object1, object0);
                    object2.getClass();
                    if(this.g(object1, object2, object0) != null) {
                        continue alab1;
                    }
                    object3 = this.get(object1);
                }
                while(object3 == null);
                object0 = object3;
                goto label_8;
            }
        }
    }

    @Override
    public final int size() {
        long v = this.j();
        if(v < 0L) {
            return 0;
        }
        return v <= 0x7FFFFFFFL ? ((int)v) : 0x7FFFFFFF;
    }

    @Override
    public final String toString() {
        int v = this.a == null ? 0 : this.a.length;
        p p0 = new p(this.a, v, 0, v);
        StringBuilder stringBuilder0 = new StringBuilder("{");
        l l0 = p0.a();
        if(l0 != null) {
            while(true) {
                String s = l0.b;
                String s1 = l0.c;
                if(s == this) {
                    s = "(this Map)";
                }
                stringBuilder0.append(s);
                stringBuilder0.append('=');
                if(s1 == this) {
                    s1 = "(this Map)";
                }
                stringBuilder0.append(s1);
                l0 = p0.a();
                if(l0 == null) {
                    break;
                }
                stringBuilder0.append(", ");
            }
        }
        stringBuilder0.append('}');
        return stringBuilder0.toString();
    }

    @Override
    public Collection values() {
        Collection collection0 = this.e;
        if(collection0 != null) {
            return collection0;
        }
        s s0 = new s(this);  // 初始化器: Lj$/util/concurrent/b;-><init>(Lj$/util/concurrent/ConcurrentHashMap;)V
        this.e = s0;
        return s0;
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) {
        int v = 0;
        int v1;
        for(v1 = 1; v1 < 16; v1 <<= 1) {
            ++v;
        }
        n[] arr_n = new n[16];
        for(int v2 = 0; v2 < 16; ++v2) {
            arr_n[v2] = new n();  // 初始化器: Ljava/util/concurrent/locks/ReentrantLock;-><init>()V
        }
        ObjectOutputStream.PutField objectOutputStream$PutField0 = objectOutputStream0.putFields();
        objectOutputStream$PutField0.put("segments", arr_n);
        objectOutputStream$PutField0.put("segmentShift", 0x20 - v);
        objectOutputStream$PutField0.put("segmentMask", v1 - 1);
        objectOutputStream0.writeFields();
        l[] arr_l = this.a;
        if(arr_l != null) {
            p p0 = new p(arr_l, arr_l.length, 0, arr_l.length);
            l l0;
            while((l0 = p0.a()) != null) {
                objectOutputStream0.writeObject(l0.b);
                objectOutputStream0.writeObject(l0.c);
            }
        }
        objectOutputStream0.writeObject(null);
        objectOutputStream0.writeObject(null);
    }
}

