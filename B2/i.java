package B2;

import L2.k;
import y1.a;

public class i implements a {
    public final n i;
    public final a j;
    public volatile Object k;

    public i(n n0, a a0) {
        if(n0 != null) {
            super();
            this.k = l.i;
            this.i = n0;
            this.j = a0;
            return;
        }
        i.a(0);
        throw null;
    }

    public static void a(int v) {
        Object[] arr_object = new Object[(v == 2 || v == 3 ? 2 : 3)];
        switch(v) {
            case 1: {
                arr_object[0] = "computable";
                break;
            }
            case 2: 
            case 3: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
                break;
            }
            default: {
                arr_object[0] = "storageManager";
            }
        }
        switch(v) {
            case 2: {
                arr_object[1] = "recursionDetected";
                break;
            }
            case 3: {
                arr_object[1] = "renderDebugInformation";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
            }
        }
        if(v != 2 && v != 3) {
            arr_object[2] = "<init>";
        }
        String s = String.format((v == 2 || v == 3 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalStateException illegalStateException0 = v == 2 || v == 3 ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalStateException0;
    }

    public void c(Object object0) {
    }

    @Override  // y1.a
    public Object d() {
        Object object0 = this.k;
        if(!(object0 instanceof l)) {
            L2.l.j(object0);
            return object0;
        }
        this.i.a.O();
        try {
            Object object1 = this.k;
            if(object1 instanceof l) {
                l l0 = l.j;
                l l1 = l.k;
                if(object1 == l0) {
                    this.k = l1;
                    m m0 = this.f(true);
                    if(!m0.b) {
                        return m0.c;
                    }
                    goto label_18;
                }
                else {
                label_18:
                    if(object1 == l1) {
                        m m1 = this.f(false);
                        if(!m1.b) {
                            return m1.c;
                        }
                        goto label_23;
                    }
                    else {
                        try {
                        label_23:
                            this.k = l0;
                            object1 = this.j.d();
                            this.c(object1);
                            this.k = object1;
                        }
                        catch(Throwable throwable0) {
                            if(!L2.l.h(throwable0)) {
                                if(this.k == l0) {
                                    this.k = new k(throwable0);
                                }
                                this.i.b.getClass();
                                throw throwable0;
                            }
                            this.k = l.i;
                            throw (RuntimeException)throwable0;
                        }
                    }
                }
            }
            else {
                L2.l.j(object1);
            }
            return object1;
        }
        finally {
            this.i.a.H();
        }
    }

    public m f(boolean z) {
        m m0 = this.i.d(null, "in a lazy value");
        if(m0 != null) {
            return m0;
        }
        i.a(2);
        throw null;
    }
}

