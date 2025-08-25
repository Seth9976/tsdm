package io.flutter.plugin.editing;

import android.text.Editable;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;

public final class c extends BaseInputConnection {
    public final e a;

    public c(View view0, e e0) {
        this.a = e0;
        super(view0, true);
    }

    @Override  // android.view.inputmethod.BaseInputConnection
    public final Editable getEditable() {
        return this.a;
    }
}

