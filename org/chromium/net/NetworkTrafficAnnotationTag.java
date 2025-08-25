package org.chromium.net;

import java.nio.charset.StandardCharsets;

public class NetworkTrafficAnnotationTag {
    public static final NetworkTrafficAnnotationTag MISSING_TRAFFIC_ANNOTATION;
    public static final NetworkTrafficAnnotationTag NO_TRAFFIC_ANNOTATION_YET;
    public static final NetworkTrafficAnnotationTag TRAFFIC_ANNOTATION_FOR_TESTS;
    private final int mHashCode;

    static {
        NetworkTrafficAnnotationTag.NO_TRAFFIC_ANNOTATION_YET = NetworkTrafficAnnotationTag.createComplete("undefined", "Nothing here yet.");
        NetworkTrafficAnnotationTag.MISSING_TRAFFIC_ANNOTATION = NetworkTrafficAnnotationTag.createComplete("undefined", "Function called without traffic annotation.");
        NetworkTrafficAnnotationTag.TRAFFIC_ANNOTATION_FOR_TESTS = NetworkTrafficAnnotationTag.createComplete("test", "Traffic annotation for unit, browser and other tests");
    }

    private NetworkTrafficAnnotationTag(String s) {
        this.mHashCode = NetworkTrafficAnnotationTag.iterativeHash(s);
    }

    public static NetworkTrafficAnnotationTag createComplete(String s, String s1) {
        return new NetworkTrafficAnnotationTag(s);
    }

    public int getHashCode() {
        return this.mHashCode;
    }

    public static int iterativeHash(String s) {
        byte[] arr_b = s.getBytes(StandardCharsets.UTF_8);
        long v = 0L;
        for(int v1 = 0; v1 < arr_b.length; ++v1) {
            v = (v * 0x1FL + ((long)arr_b[v1])) % 138003713L;
        }
        return (int)v;
    }
}

