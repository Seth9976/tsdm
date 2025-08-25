package io.flutter.plugin.platform;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.Display;
import android.view.inputmethod.InputMethodManager;

public final class l extends ContextWrapper {
    public final InputMethodManager a;

    public l(Context context0, InputMethodManager inputMethodManager0) {
        super(context0);
        if(inputMethodManager0 == null) {
            inputMethodManager0 = (InputMethodManager)context0.getSystemService("input_method");
        }
        this.a = inputMethodManager0;
    }

    @Override  // android.content.ContextWrapper
    public final Context createDisplayContext(Display display0) {
        return new l(super.createDisplayContext(display0), this.a);
    }

    @Override  // android.content.ContextWrapper
    public final Object getSystemService(String s) {
        return "input_method".equals(s) ? this.a : super.getSystemService(s);
    }
}

