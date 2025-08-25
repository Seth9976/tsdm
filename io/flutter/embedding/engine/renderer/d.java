package io.flutter.embedding.engine.renderer;

public final class d implements Runnable {
    public final FlutterRenderer.ImageReaderSurfaceProducer i;

    public d(FlutterRenderer.ImageReaderSurfaceProducer flutterRenderer$ImageReaderSurfaceProducer0) {
        this.i = flutterRenderer$ImageReaderSurfaceProducer0;
    }

    @Override
    public final void run() {
        this.i.lambda$dequeueImage$0();
    }
}

