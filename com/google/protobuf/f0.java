package com.google.protobuf;

public final class F0 extends IllegalArgumentException {
    public F0(int v, int v1) {
        super("Unpaired surrogate at index " + v + " of " + v1);
    }
}

