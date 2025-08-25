package io.flutter.view;

import g.a;
import io.flutter.embedding.engine.FlutterJNI;

@a
public final class FlutterCallbackInformation {
    public final String callbackClassName;
    public final String callbackLibraryPath;
    public final String callbackName;

    private FlutterCallbackInformation(String s, String s1, String s2) {
        this.callbackName = s;
        this.callbackClassName = s1;
        this.callbackLibraryPath = s2;
    }

    public static FlutterCallbackInformation lookupCallbackInformation(long v) {
        return FlutterJNI.nativeLookupCallbackInformation(v);
    }
}

