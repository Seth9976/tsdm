package T;

import R.j;
import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import o.o;

public final class i implements TextWatcher {
    public final o i;
    public h j;
    public boolean k;

    public i(o o0) {
        this.i = o0;
        this.k = true;
    }

    public static void a(EditText editText0, int v) {
        int v3;
        if(v == 1 && editText0 != null && editText0.isAttachedToWindow()) {
            Editable editable0 = editText0.getEditableText();
            int v1 = Selection.getSelectionStart(editable0);
            int v2 = Selection.getSelectionEnd(editable0);
            j j0 = j.a();
            if(editable0 == null) {
                v3 = 0;
            }
            else {
                j0.getClass();
                v3 = editable0.length();
            }
            j0.e(editable0, 0, v3);
            if(v1 >= 0 && v2 >= 0) {
                Selection.setSelection(editable0, v1, v2);
                return;
            }
            if(v1 >= 0) {
                Selection.setSelection(editable0, v1);
                return;
            }
            if(v2 >= 0) {
                Selection.setSelection(editable0, v2);
            }
        }
    }

    @Override  // android.text.TextWatcher
    public final void afterTextChanged(Editable editable0) {
    }

    @Override  // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    @Override  // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
        o o0 = this.i;
        if(!o0.isInEditMode() && this.k && j.k != null && v1 <= v2 && charSequence0 instanceof Spannable) {
            switch(j.a().b()) {
                case 1: {
                    j.a().e(((Spannable)charSequence0), v, v2 + v);
                    return;
                }
                case 0: 
                case 3: {
                    j j0 = j.a();
                    if(this.j == null) {
                        this.j = new h(o0);
                    }
                    j0.f(this.j);
                    break;
                }
            }
        }
    }
}

