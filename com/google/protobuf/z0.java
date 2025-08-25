package com.google.protobuf;

import java.util.Iterator;

public final class z0 implements Iterator {
    public Iterator i;

    @Override
    public final boolean hasNext() {
        return this.i.hasNext();
    }

    @Override
    public final Object next() {
        return this.i.next();
    }

    @Override
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}

