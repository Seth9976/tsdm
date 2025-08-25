package org.apache.tika.io;

import java.io.InputStream;

public class IOUtils {
    public static long skip(InputStream inputStream0, long v, byte[] arr_b) {
        if(v < 0L) {
            throw new IllegalArgumentException("Skip count must be non-negative, actual: " + v);
        }
        long v1;
        for(v1 = v; v1 > 0L; v1 -= v2) {
            long v2 = (long)inputStream0.read(arr_b, 0, ((int)Math.min(v1, arr_b.length)));
            if(v2 < 0L) {
                break;
            }
        }
        return v - v1;
    }
}

