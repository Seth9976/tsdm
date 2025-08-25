package R;

import android.os.Build.VERSION;
import android.os.Handler;
import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.m;
import androidx.lifecycle.r;

public final class k implements DefaultLifecycleObserver {
    public final m a;
    public final EmojiCompatInitializer b;

    public k(EmojiCompatInitializer emojiCompatInitializer0, m m0) {
        this.b = emojiCompatInitializer0;
        this.a = m0;
    }

    @Override  // androidx.lifecycle.DefaultLifecycleObserver
    public final void a(r r0) {
        this.b.getClass();
        (Build.VERSION.SDK_INT < 28 ? new Handler(Looper.getMainLooper()) : b.a(Looper.getMainLooper())).postDelayed(new o(0), 500L);
        this.a.b(this);
    }

    @Override  // androidx.lifecycle.DefaultLifecycleObserver
    public final void b(r r0) {
    }

    @Override  // androidx.lifecycle.DefaultLifecycleObserver
    public final void c(r r0) {
    }

    @Override  // androidx.lifecycle.DefaultLifecycleObserver
    public final void e(r r0) {
    }

    @Override  // androidx.lifecycle.DefaultLifecycleObserver
    public final void f(r r0) {
    }

    @Override  // androidx.lifecycle.DefaultLifecycleObserver
    public final void g(r r0) {
    }
}

