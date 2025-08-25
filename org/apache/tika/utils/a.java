package org.apache.tika.utils;

import j..util.function.Predicate.-CC;
import java.util.function.Predicate;

public final class a implements Predicate {
    public final String a;

    public a(String s) {
        this.a = s;
    }

    @Override
    public final Predicate and(Predicate predicate0) {
        return Predicate.-CC.$default$and(this, predicate0);
    }

    @Override
    public final Predicate negate() {
        return Predicate.-CC.$default$negate(this);
    }

    @Override
    public final Predicate or(Predicate predicate0) {
        return Predicate.-CC.$default$or(this, predicate0);
    }

    @Override
    public final boolean test(Object object0) {
        return this.a.equals(((String)object0));
    }
}

