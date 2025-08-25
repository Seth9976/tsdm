package T;

import I1.u;
import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.View;
import z2.d;

public final class e implements KeyListener {
    public final KeyListener a;
    public final d b;

    public e(KeyListener keyListener0) {
        d d0 = new d(16);
        super();
        this.a = keyListener0;
        this.b = d0;
    }

    @Override  // android.text.method.KeyListener
    public final void clearMetaKeyState(View view0, Editable editable0, int v) {
        this.a.clearMetaKeyState(view0, editable0, v);
    }

    @Override  // android.text.method.KeyListener
    public final int getInputType() {
        return this.a.getInputType();
    }

    @Override  // android.text.method.KeyListener
    public final boolean onKeyDown(View view0, Editable editable0, int v, KeyEvent keyEvent0) {
        boolean z;
        this.b.getClass();
        switch(v) {
            case 67: {
                z = u.u(editable0, keyEvent0, false);
                break;
            }
            case 0x70: {
                z = u.u(editable0, keyEvent0, true);
                break;
            }
            default: {
                z = false;
            }
        }
        if(z) {
            MetaKeyKeyListener.adjustMetaAfterKeypress(editable0);
            return true;
        }
        return this.a.onKeyDown(view0, editable0, v, keyEvent0);
    }

    @Override  // android.text.method.KeyListener
    public final boolean onKeyOther(View view0, Editable editable0, KeyEvent keyEvent0) {
        return this.a.onKeyOther(view0, editable0, keyEvent0);
    }

    @Override  // android.text.method.KeyListener
    public final boolean onKeyUp(View view0, Editable editable0, int v, KeyEvent keyEvent0) {
        return this.a.onKeyUp(view0, editable0, v, keyEvent0);
    }
}

