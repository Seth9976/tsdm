package io.flutter.plugin.editing;

import G.B;
import G.J;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Insets;
import android.view.View.OnApplyWindowInsetsListener;
import android.view.View;
import android.view.WindowInsets.Builder;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation.Callback;
import android.view.WindowInsetsAnimation;
import g.a;
import java.util.List;

@SuppressLint({"NewApi", "Override"})
@TargetApi(30)
@a
class ImeSyncDeferringInsetsCallback {
    @a
    class AnimationCallback extends WindowInsetsAnimation.Callback {
        public AnimationCallback() {
            super(1);
        }

        @Override  // android.view.WindowInsetsAnimation$Callback
        public void onEnd(WindowInsetsAnimation windowInsetsAnimation0) {
            if(ImeSyncDeferringInsetsCallback.this.animating && (windowInsetsAnimation0.getTypeMask() & ImeSyncDeferringInsetsCallback.this.deferredInsetTypes) != 0) {
                ImeSyncDeferringInsetsCallback.this.animating = false;
                if(ImeSyncDeferringInsetsCallback.this.lastWindowInsets != null && ImeSyncDeferringInsetsCallback.this.view != null) {
                    ImeSyncDeferringInsetsCallback.this.view.dispatchApplyWindowInsets(ImeSyncDeferringInsetsCallback.this.lastWindowInsets);
                }
            }
        }

        @Override  // android.view.WindowInsetsAnimation$Callback
        public void onPrepare(WindowInsetsAnimation windowInsetsAnimation0) {
            ImeSyncDeferringInsetsCallback.this.needsSave = true;
            if((windowInsetsAnimation0.getTypeMask() & ImeSyncDeferringInsetsCallback.this.deferredInsetTypes) != 0) {
                ImeSyncDeferringInsetsCallback.this.animating = true;
            }
        }

        @Override  // android.view.WindowInsetsAnimation$Callback
        public WindowInsets onProgress(WindowInsets windowInsets0, List list0) {
            if(ImeSyncDeferringInsetsCallback.this.animating && !ImeSyncDeferringInsetsCallback.this.needsSave) {
                boolean z = false;
                for(Object object0: list0) {
                    if((((WindowInsetsAnimation)object0).getTypeMask() & ImeSyncDeferringInsetsCallback.this.deferredInsetTypes) != 0) {
                        z = true;
                    }
                }
                if(z) {
                    int v = ImeSyncDeferringInsetsCallback.this.view.getWindowSystemUiVisibility();
                    int v1 = (v & 0x200) != 0 || (v & 2) != 0 ? 0 : windowInsets0.getInsets(J.p()).bottom;
                    WindowInsets.Builder windowInsets$Builder0 = B.k(ImeSyncDeferringInsetsCallback.this.lastWindowInsets);
                    Insets insets0 = B.b(Math.max(windowInsets0.getInsets(ImeSyncDeferringInsetsCallback.this.deferredInsetTypes).bottom - v1, 0));
                    windowInsets$Builder0.setInsets(ImeSyncDeferringInsetsCallback.this.deferredInsetTypes, insets0);
                    WindowInsets windowInsets1 = windowInsets$Builder0.build();
                    ImeSyncDeferringInsetsCallback.this.view.onApplyWindowInsets(windowInsets1);
                }
            }
            return windowInsets0;
        }
    }

    private boolean animating;
    private AnimationCallback animationCallback;
    private final int deferredInsetTypes;
    private io.flutter.plugin.editing.a insetsListener;
    private WindowInsets lastWindowInsets;
    private boolean needsSave;
    private View view;

    public ImeSyncDeferringInsetsCallback(View view0) {
        this.deferredInsetTypes = J.v();
        this.animating = false;
        this.needsSave = false;
        this.view = view0;
        this.animationCallback = new AnimationCallback(this);
        this.insetsListener = new io.flutter.plugin.editing.a(this);
    }

    public WindowInsetsAnimation.Callback getAnimationCallback() {
        return this.animationCallback;
    }

    public View.OnApplyWindowInsetsListener getInsetsListener() {
        return this.insetsListener;
    }

    public void install() {
        this.view.setWindowInsetsAnimationCallback(this.animationCallback);
        this.view.setOnApplyWindowInsetsListener(this.insetsListener);
    }

    public void remove() {
        J.l(this.view);
        this.view.setOnApplyWindowInsetsListener(null);
    }
}

