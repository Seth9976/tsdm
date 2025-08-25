package org.chromium.net.impl;

import java.nio.ByteBuffer;

public final class Preconditions {
    public static void checkDirect(ByteBuffer byteBuffer0) {
        if(!byteBuffer0.isDirect()) {
            throw new IllegalArgumentException("byteBuffer must be a direct ByteBuffer.");
        }
    }

    public static void checkHasRemaining(ByteBuffer byteBuffer0) {
        if(!byteBuffer0.hasRemaining()) {
            throw new IllegalArgumentException("ByteBuffer is already full.");
        }
    }
}

