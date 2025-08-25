package o;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.appcompat.widget.ActionBarOverlayLayout;

public final class b extends AnimatorListenerAdapter {
    public final ActionBarOverlayLayout a;

    public b(ActionBarOverlayLayout actionBarOverlayLayout0) {
        this.a = actionBarOverlayLayout0;
        super();
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public final void onAnimationCancel(Animator animator0) {
        this.a.B = null;
        this.a.q = false;
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public final void onAnimationEnd(Animator animator0) {
        this.a.B = null;
        this.a.q = false;
    }
}

