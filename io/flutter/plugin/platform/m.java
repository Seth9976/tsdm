package io.flutter.plugin.platform;

import android.content.Context;
import android.content.ContextWrapper;

public final class m extends ContextWrapper {
    public final p a;
    public p b;
    public final Context c;

    public m(Context context0, p p0, Context context1) {
        super(context0);
        this.a = p0;
        this.c = context1;
    }

    @Override  // android.content.ContextWrapper
    public final Object getSystemService(String s) {
        if("window".equals(s)) {
            StackTraceElement[] arr_stackTraceElement = Thread.currentThread().getStackTrace();
            for(int v = 0; v < arr_stackTraceElement.length && v < 11; ++v) {
                if(arr_stackTraceElement[v].getClassName().equals("android.app.AlertDialog") && arr_stackTraceElement[v].getMethodName().equals("<init>")) {
                    return this.c.getSystemService(s);
                }
            }
            if(this.b == null) {
                this.b = this.a;
            }
            return this.b;
        }
        return super.getSystemService(s);
    }
}

