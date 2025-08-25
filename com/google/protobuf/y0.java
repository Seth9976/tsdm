package com.google.protobuf;

import java.util.ListIterator;

public final class y0 implements ListIterator {
    public ListIterator i;

    @Override
    public final void add(Object object0) {
        String s = (String)object0;
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean hasNext() {
        return this.i.hasNext();
    }

    @Override
    public final boolean hasPrevious() {
        return this.i.hasPrevious();
    }

    @Override
    public final Object next() {
        return (String)this.i.next();
    }

    @Override
    public final int nextIndex() {
        return this.i.nextIndex();
    }

    @Override
    public final Object previous() {
        return (String)this.i.previous();
    }

    @Override
    public final int previousIndex() {
        return this.i.previousIndex();
    }

    @Override
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void set(Object object0) {
        String s = (String)object0;
        throw new UnsupportedOperationException();
    }
}

