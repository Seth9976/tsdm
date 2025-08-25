package com.github.dart_lang.jni;

import S0.d;
import Y0.b;
import Z0.a;
import android.app.Activity;
import android.content.Context;
import o.M0;

public class JniPlugin implements b, a {
    static {
        System.loadLibrary("dartjni");
    }

    public native void initializeJni(Context arg1, ClassLoader arg2) {
    }

    @Override  // Z0.a
    public void onAttachedToActivity(Z0.b b0) {
        d d0 = (d)((M0)b0).j;
        this.setJniActivity(d0, d0.getApplicationContext());
    }

    @Override  // Y0.b
    public void onAttachedToEngine(Y0.a a0) {
        this.setup(a0.a);
    }

    @Override  // Z0.a
    public void onDetachedFromActivity() {
    }

    @Override  // Z0.a
    public void onDetachedFromActivityForConfigChanges() {
    }

    @Override  // Y0.b
    public void onDetachedFromEngine(Y0.a a0) {
    }

    @Override  // Z0.a
    public void onReattachedToActivityForConfigChanges(Z0.b b0) {
        d d0 = (d)((M0)b0).j;
        this.setJniActivity(d0, d0.getApplicationContext());
    }

    public native void setJniActivity(Activity arg1, Context arg2) {
    }

    private void setup(Context context0) {
        this.initializeJni(context0, this.getClass().getClassLoader());
    }
}

