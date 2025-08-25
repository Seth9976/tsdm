package T;

import R.j;
import android.os.Bundle;
import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.EditText;
import java.nio.ByteBuffer;
import z2.d;

public final class b extends InputConnectionWrapper {
    public final EditText a;
    public final d b;

    public b(EditText editText0, InputConnection inputConnection0, EditorInfo editorInfo0) {
        d d0 = new d(15);
        super(inputConnection0, false);
        this.a = editText0;
        this.b = d0;
        if(j.k != null) {
            j j0 = j.a();
            if(j0.b() != 1 || editorInfo0 == null) {
                return;
            }
            if(editorInfo0.extras == null) {
                editorInfo0.extras = new Bundle();
            }
            j0.e.getClass();
            Bundle bundle0 = editorInfo0.extras;
            S.b b0 = (S.b)j0.e.c.j;
            int v = b0.a(4);
            bundle0.putInt("android.support.text.emoji.emojiCompat_metadataVersion", (v == 0 ? 0 : ((ByteBuffer)b0.l).getInt(v + b0.i)));
            Bundle bundle1 = editorInfo0.extras;
            j0.e.a.getClass();
            bundle1.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
        }
    }

    @Override  // android.view.inputmethod.InputConnectionWrapper
    public final boolean deleteSurroundingText(int v, int v1) {
        Editable editable0 = this.a.getEditableText();
        this.b.getClass();
        return d.e(this, editable0, v, v1, false) || super.deleteSurroundingText(v, v1);
    }

    @Override  // android.view.inputmethod.InputConnectionWrapper
    public final boolean deleteSurroundingTextInCodePoints(int v, int v1) {
        Editable editable0 = this.a.getEditableText();
        this.b.getClass();
        return d.e(this, editable0, v, v1, true) || super.deleteSurroundingTextInCodePoints(v, v1);
    }
}

