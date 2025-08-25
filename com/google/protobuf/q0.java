package com.google.protobuf;

import j..util.concurrent.ConcurrentHashMap;

public final class q0 {
    public final b0 a;
    public final ConcurrentHashMap b;
    public static final q0 c;

    static {
        q0.c = new q0();
    }

    public q0() {
        this.b = new ConcurrentHashMap();
        this.a = new b0();
    }

    public final t0 a(Class class0) {
        t0 t01;
        P.a(class0, "messageType");
        ConcurrentHashMap concurrentHashMap0 = this.b;
        t0 t00 = (t0)concurrentHashMap0.get(class0);
        if(t00 == null) {
            b0 b00 = this.a;
            b00.getClass();
            Class class1 = G.class;
            if(!class1.isAssignableFrom(class0) && (u0.a != null && !u0.a.isAssignableFrom(class0))) {
                throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
            }
            s0 s00 = ((a0)b00.a).b(class0);
            if((s00.d & 2) == 2) {
                h0 h00 = s00.a;
                if(class1.isAssignableFrom(class0)) {
                    t01 = new l0(u0.d, x.a, h00);
                }
                else {
                    x0 x00 = u0.b;
                    w w0 = x.b;
                    if(w0 == null) {
                        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                    }
                    t01 = new l0(x00, w0, h00);
                }
            }
            else if(!class1.isAssignableFrom(class0)) {
                if((s00.d & 1) == 1) {
                    m0 m00 = n0.a;
                    W w1 = Y.a;
                    x0 x01 = u0.b;
                    w w2 = x.b;
                    if(w2 == null) {
                        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                    }
                    t01 = k0.B(s00, m00, w1, x01, w2, e0.a);
                }
                else {
                    t01 = k0.B(s00, n0.a, Y.a, u0.c, null, e0.a);
                }
            }
            else if((s00.d & 1) == 1) {
                t01 = k0.B(s00, n0.b, Y.b, u0.d, x.a, e0.b);
            }
            else {
                t01 = k0.B(s00, n0.b, Y.b, u0.d, null, e0.b);
            }
            t0 t02 = (t0)concurrentHashMap0.putIfAbsent(class0, t01);
            return t02 == null ? t01 : t02;
        }
        return t00;
    }

    public final t0 b(Object object0) {
        return this.a(object0.getClass());
    }
}

