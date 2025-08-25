package io.flutter.embedding.engine.renderer;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.r;

public final class b implements DefaultLifecycleObserver {
    public final j a;

    public b(j j0) {
        this.a = j0;
    }

    @Override  // androidx.lifecycle.DefaultLifecycleObserver
    public final void a(r r0) {
        for(Object object0: this.a.f) {
            FlutterRenderer.ImageReaderSurfaceProducer.access$200(((FlutterRenderer.ImageReaderSurfaceProducer)object0));
        }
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

