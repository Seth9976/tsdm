package io.flutter.embedding.engine.renderer;

import F0.f;
import G.B;
import android.annotation.TargetApi;
import android.media.Image;
import android.media.ImageReader.Builder;
import android.media.ImageReader;
import android.os.Build.VERSION;
import android.view.Surface;
import g.a;
import io.flutter.view.TextureRegistry.ImageConsumer;
import io.flutter.view.TextureRegistry.SurfaceProducer;
import io.flutter.view.o;
import io.flutter.view.p;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

@TargetApi(29)
@a
final class FlutterRenderer.ImageReaderSurfaceProducer implements TextureRegistry.ImageConsumer, TextureRegistry.SurfaceProducer, o {
    private static final boolean CLEANUP_ON_MEMORY_PRESSURE = true;
    private static final int MAX_DEQUEUED_IMAGES = 2;
    private static final int MAX_IMAGES = 6;
    private static final String TAG = "ImageReaderSurfaceProducer";
    private static final boolean VERBOSE_LOGS = false;
    private p callback;
    private boolean createNewReader;
    private final long id;
    private boolean ignoringFence;
    private final ArrayDeque imageReaderQueue;
    private long lastDequeueTime;
    private ArrayList lastDequeuedImage;
    private long lastQueueTime;
    private g lastReaderDequeuedFrom;
    private long lastScheduleTime;
    private final Object lock;
    private boolean notifiedDestroy;
    private int numTrims;
    private final HashMap perImageReaders;
    private boolean released;
    private int requestedHeight;
    private int requestedWidth;
    private static final boolean trimOnMemoryPressure = true;

    public FlutterRenderer.ImageReaderSurfaceProducer(j j0, long v) {
        j.this = j0;
        super();
        this.ignoringFence = false;
        this.requestedWidth = 1;
        this.requestedHeight = 1;
        this.createNewReader = true;
        this.notifiedDestroy = false;
        this.lastDequeueTime = 0L;
        this.lastQueueTime = 0L;
        this.lastScheduleTime = 0L;
        this.numTrims = 0;
        this.lock = new Object();
        this.imageReaderQueue = new ArrayDeque();
        this.perImageReaders = new HashMap();
        this.lastDequeuedImage = new ArrayList();
        this.lastReaderDequeuedFrom = null;
        this.id = v;
    }

    public static p access$200(FlutterRenderer.ImageReaderSurfaceProducer flutterRenderer$ImageReaderSurfaceProducer0) {
        flutterRenderer$ImageReaderSurfaceProducer0.getClass();
        return null;
    }

    public static boolean access$300(FlutterRenderer.ImageReaderSurfaceProducer flutterRenderer$ImageReaderSurfaceProducer0) {
        return flutterRenderer$ImageReaderSurfaceProducer0.notifiedDestroy;
    }

    public static boolean access$302(FlutterRenderer.ImageReaderSurfaceProducer flutterRenderer$ImageReaderSurfaceProducer0, boolean z) {
        flutterRenderer$ImageReaderSurfaceProducer0.notifiedDestroy = z;
        return z;
    }

    @Override  // io.flutter.view.TextureRegistry$ImageConsumer
    @TargetApi(29)
    public Image acquireLatestImage() {
        e e0 = this.dequeueImage();
        if(e0 == null) {
            return null;
        }
        this.maybeWaitOnFence(e0.a);
        return e0.a;
    }

    private void cleanup() {
        synchronized(this.lock) {
            for(Object object1: this.perImageReaders.values()) {
                if(this.lastReaderDequeuedFrom == ((g)object1)) {
                    this.lastReaderDequeuedFrom = null;
                }
                ((g)object1).c = true;
                ((g)object1).a.close();
                ((g)object1).b.clear();
            }
            this.perImageReaders.clear();
            if(this.lastDequeuedImage.size() > 0) {
                for(Object object2: this.lastDequeuedImage) {
                    ((e)object2).a.close();
                }
                this.lastDequeuedImage.clear();
            }
            g g0 = this.lastReaderDequeuedFrom;
            if(g0 != null) {
                g0.c = true;
                g0.a.close();
                g0.b.clear();
                this.lastReaderDequeuedFrom = null;
            }
            this.imageReaderQueue.clear();
        }
    }

    private ImageReader createImageReader() {
        int v = Build.VERSION.SDK_INT;
        if(v >= 33) {
            return this.createImageReader33();
        }
        if(v < 29) {
            throw new UnsupportedOperationException("ImageReaderPlatformViewRenderTarget requires API version 29+");
        }
        return this.createImageReader29();
    }

    @TargetApi(29)
    private ImageReader createImageReader29() {
        return B.v(this.requestedWidth, this.requestedHeight);
    }

    @TargetApi(33)
    private ImageReader createImageReader33() {
        ImageReader.Builder imageReader$Builder0 = f.i(this.requestedWidth, this.requestedHeight);
        f.r(imageReader$Builder0);
        f.A(imageReader$Builder0);
        f.C(imageReader$Builder0);
        return imageReader$Builder0.build();
    }

    public double deltaMillis(long v) {
        return ((double)v) / 1000000.0;
    }

    public e dequeueImage() {
        e e0;
        boolean z;
        synchronized(this.lock) {
            Iterator iterator0 = this.imageReaderQueue.iterator();
            e0 = null;
            while(true) {
                z = false;
                if(!iterator0.hasNext()) {
                    break;
                }
                Object object1 = iterator0.next();
                g g0 = (g)object1;
                e e1 = g0.b.isEmpty() ? null : ((e)g0.b.removeFirst());
                if(e1 != null) {
                    while(this.lastDequeuedImage.size() > 2) {
                        ((e)this.lastDequeuedImage.remove(0)).a.close();
                    }
                    this.lastDequeuedImage.add(e1);
                    this.lastReaderDequeuedFrom = g0;
                    e0 = e1;
                    break;
                }
            }
            this.pruneImageReaderQueue();
            for(Object object2: this.imageReaderQueue) {
                if(!((g)object2).b.isEmpty()) {
                    z = true;
                    break;
                }
                if(false) {
                    break;
                }
            }
        }
        if(z) {
            d d0 = () -> if(!this.released) {
                j.this.a.scheduleFrame();
            };
            j.this.d.post(d0);
        }
        return e0;
    }

    public void disableFenceForTest() {
        this.ignoringFence = true;
    }

    @Override
    public void finalize() {
        try {
            if(this.released) {
                return;
            }
            this.releaseInternal();
            h h0 = new h(this.id, j.this.a);
            j.this.d.post(h0);
        }
        finally {
            super.finalize();
        }
    }

    private g getActiveReader() {
        synchronized(this.lock) {
            if(this.createNewReader) {
                this.createNewReader = false;
                return this.getOrCreatePerImageReader(this.createImageReader());
            }
        }
        return (g)this.imageReaderQueue.peekLast();
    }

    @Override  // io.flutter.view.TextureRegistry$SurfaceProducer
    public Surface getForcedNewSurface() {
        this.createNewReader = true;
        return this.getSurface();
    }

    @Override  // io.flutter.view.TextureRegistry$SurfaceProducer
    public int getHeight() {
        return this.requestedHeight;
    }

    public g getOrCreatePerImageReader(ImageReader imageReader0) {
        g g0 = (g)this.perImageReaders.get(imageReader0);
        if(g0 == null) {
            g0 = new g(this, imageReader0);
            this.perImageReaders.put(imageReader0, g0);
            this.imageReaderQueue.add(g0);
        }
        return g0;
    }

    @Override  // io.flutter.view.TextureRegistry$SurfaceProducer
    public Surface getSurface() {
        return this.getActiveReader().a.getSurface();
    }

    @Override  // io.flutter.view.TextureRegistry$SurfaceProducer
    public int getWidth() {
        return this.requestedWidth;
    }

    @Override  // io.flutter.view.TextureRegistry$SurfaceProducer
    public boolean handlesCropAndRotation() {
        return false;
    }

    @Override  // io.flutter.view.TextureRegistry$SurfaceProducer
    public long id() {
        return this.id;
    }

    // 检测为 Lambda 实现
    private void lambda$dequeueImage$0() [...]

    private void maybeWaitOnFence(Image image0) {
        if(image0 == null || this.ignoringFence) {
            return;
        }
        if(Build.VERSION.SDK_INT >= 33) {
            this.waitOnFence(image0);
            return;
        }
        this.ignoringFence = true;
    }

    public int numImageReaders() {
        synchronized(this.lock) {
        }
        return this.imageReaderQueue.size();
    }

    public int numImages() {
        synchronized(this.lock) {
            int v1 = 0;
            for(Object object1: this.imageReaderQueue) {
                v1 += ((g)object1).b.size();
            }
            return v1;
        }
    }

    public int numTrims() {
        synchronized(this.lock) {
        }
        return this.numTrims;
    }

    public void onImage(ImageReader imageReader0, Image image0) {
        e e0;
        synchronized(this.lock) {
            g g0 = this.getOrCreatePerImageReader(imageReader0);
            if(g0.c) {
                e0 = null;
            }
            else {
                e e1 = new e(g0.d, image0);
                ArrayDeque arrayDeque0 = g0.b;
                arrayDeque0.add(e1);
                while(arrayDeque0.size() > 2) {
                    ((e)arrayDeque0.removeFirst()).a.close();
                }
                e0 = e1;
            }
        }
        if(e0 == null) {
            return;
        }
        j.this.a.scheduleFrame();
    }

    @Override  // io.flutter.view.o
    public void onTrimMemory(int v) {
        if(v < 40) {
            return;
        }
        synchronized(this.lock) {
            ++this.numTrims;
        }
        this.cleanup();
        this.createNewReader = true;
    }

    public int pendingDequeuedImages() {
        return this.lastDequeuedImage.size();
    }

    public void pruneImageReaderQueue() {
        while(this.imageReaderQueue.size() > 1) {
            g g0 = (g)this.imageReaderQueue.peekFirst();
            if(g0 == null) {
                break;
            }
            ArrayDeque arrayDeque0 = g0.b;
            if(!arrayDeque0.isEmpty() || g0.d.lastReaderDequeuedFrom == g0) {
                break;
            }
            this.imageReaderQueue.removeFirst();
            this.perImageReaders.remove(g0.a);
            g0.c = true;
            g0.a.close();
            arrayDeque0.clear();
        }
    }

    @Override  // io.flutter.view.TextureRegistry$SurfaceProducer
    public void release() {
        if(this.released) {
            return;
        }
        this.releaseInternal();
        j.this.a.unregisterTexture(this.id);
    }

    private void releaseInternal() {
        this.cleanup();
        this.released = true;
        HashSet hashSet0 = j.this.e;
        for(Object object0: hashSet0) {
            WeakReference weakReference0 = (WeakReference)object0;
            if(weakReference0.get() == this) {
                hashSet0.remove(weakReference0);
                break;
            }
            if(false) {
                break;
            }
        }
        j.this.f.remove(this);
    }

    @Override  // io.flutter.view.TextureRegistry$SurfaceProducer
    public void scheduleFrame() {
        j.this.a.scheduleFrame();
    }

    @Override  // io.flutter.view.TextureRegistry$SurfaceProducer
    public void setCallback(p p0) {
    }

    @Override  // io.flutter.view.TextureRegistry$SurfaceProducer
    public void setSize(int v, int v1) {
        int v2 = Math.max(1, v);
        int v3 = Math.max(1, v1);
        if(this.requestedWidth == v2 && this.requestedHeight == v3) {
            return;
        }
        this.createNewReader = true;
        this.requestedHeight = v3;
        this.requestedWidth = v2;
    }

    @TargetApi(33)
    private void waitOnFence(Image image0) {
        try {
            image0.getFence().awaitForever();
        }
        catch(IOException unused_ex) {
        }
    }
}

