package j$.util;

import j..util.stream.Stream;
import j..util.stream.x0;

public final class DesugarArrays {
    public static Stream stream(Object[] arr_object) {
        return x0.f0(t0.m(arr_object, 0, arr_object.length), false);
    }
}

