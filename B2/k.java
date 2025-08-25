package B2;

import L2.j;
import j..util.concurrent.ConcurrentHashMap;
import y1.b;

public class k implements b {
    public final n i;
    public final ConcurrentHashMap j;
    public final b k;

    public k(n n0, ConcurrentHashMap concurrentHashMap0, b b0) {
        if(n0 != null) {
            super();
            this.i = n0;
            this.j = concurrentHashMap0;
            this.k = b0;
            return;
        }
        k.a(0);
        throw null;
    }

    public static void a(int v) {
        Object[] arr_object = new Object[(v == 3 || v == 4 ? 2 : 3)];
        switch(v) {
            case 1: {
                arr_object[0] = "map";
                break;
            }
            case 2: {
                arr_object[0] = "compute";
                break;
            }
            case 3: 
            case 4: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
                break;
            }
            default: {
                arr_object[0] = "storageManager";
            }
        }
        switch(v) {
            case 3: {
                arr_object[1] = "recursionDetected";
                break;
            }
            case 4: {
                arr_object[1] = "raceCondition";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
            }
        }
        if(v != 3 && v != 4) {
            arr_object[2] = "<init>";
        }
        String s = String.format((v == 3 || v == 4 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalStateException illegalStateException0 = v == 3 || v == 4 ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalStateException0;
    }

    public final AssertionError c(Object object0, Object object1) {
        AssertionError assertionError0 = new AssertionError("Race condition detected on input " + object0 + ". Old value is " + object1 + " under " + this.i);
        n.e(assertionError0);
        return assertionError0;
    }

    @Override  // y1.b
    public Object l(Object object0) {
        Object object2;
        m m1;
        m m0;
        l l2;
        l l1;
        ConcurrentHashMap concurrentHashMap0 = this.j;
        Object object1 = concurrentHashMap0.get(object0);
        l l0 = l.j;
        j j0 = L2.l.a;
        AssertionError assertionError0 = null;
        if(object1 != null && object1 != l0) {
            L2.l.j(object1);
            return object1 == j0 ? null : object1;
        }
        n n0 = this.i;
        p p0 = n0.a;
        n0.a.O();
        try {
            l1 = concurrentHashMap0.get(object0);
            l2 = l.k;
            if(l1 == l0) {
                m0 = n0.d(object0, "");
                if(m0 == null) {
                    k.a(3);
                    throw null;
                }
                goto label_18;
            }
            goto label_22;
        }
        catch(Throwable throwable0) {
            p0.H();
            throw throwable0;
        }
    label_18:
        if(!m0.b) {
            p0.H();
            return m0.c;
        }
        l1 = l2;
        try {
        label_22:
            if(l1 == l2) {
                m1 = n0.d(object0, "");
                if(m1 == null) {
                    k.a(3);
                    throw null;
                }
                goto label_27;
            }
            goto label_30;
        }
        catch(Throwable throwable0) {
            p0.H();
            throw throwable0;
        }
    label_27:
        if(!m1.b) {
            p0.H();
            return m1.c;
        }
        try {
        label_30:
            if(l1 != null) {
                L2.l.j(l1);
                if(l1 != j0) {
                    goto label_33;
                }
                goto label_34;
            }
            goto label_36;
        }
        catch(Throwable throwable0) {
            p0.H();
            throw throwable0;
        }
    label_33:
        assertionError0 = l1;
    label_34:
        p0.H();
        return assertionError0;
        try {
        label_36:
            concurrentHashMap0.put(object0, l0);
            object2 = this.k.l(object0);
            if(object2 != null) {
                j0 = object2;
            }
            Object object3 = concurrentHashMap0.put(object0, j0);
            if(object3 != l0) {
                assertionError0 = this.c(object0, object3);
                throw assertionError0;
            }
        }
        catch(Throwable throwable1) {
            try {
                if(L2.l.h(throwable1)) {
                    concurrentHashMap0.remove(object0);
                    throw (RuntimeException)throwable1;
                }
                B2.b b0 = n0.b;
                if(throwable1 != assertionError0) {
                    Object object4 = concurrentHashMap0.put(object0, new L2.k(throwable1));
                    if(object4 != l0) {
                        throw this.c(object0, object4);
                    }
                    b0.getClass();
                    throw throwable1;
                }
                b0.getClass();
                throw throwable1;
            }
            catch(Throwable throwable0) {
            }
            p0.H();
            throw throwable0;
        }
        p0.H();
        return object2;
    }
}

