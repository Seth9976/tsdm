package N0;

import A2.m;
import a;
import c1.f;
import c1.l;
import m1.j;
import z1.i;

public final class d {
    public static final d a;
    public static final j b;

    static {
        d.a = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
        d.b = new j(new a(2));
    }

    public static l a() {
        return (l)d.b.getValue();
    }

    public static void b(d d0, f f0, L0.a a0) {
        d0.getClass();
        i.e(f0, "binaryMessenger");
        m m0 = new m(f0, "dev.flutter.pigeon.quill_native_bridge_android.QuillNativeBridgeApi.getClipboardHtml", d.a(), null, 9);
        if(a0 == null) {
            m0.h(null);
        }
        else {
            m0.h(new c(a0, 0));
        }
        m m1 = new m(f0, "dev.flutter.pigeon.quill_native_bridge_android.QuillNativeBridgeApi.copyHtmlToClipboard", d.a(), null, 9);
        if(a0 == null) {
            m1.h(null);
        }
        else {
            m1.h(new c(a0, 1));
        }
        m m2 = new m(f0, "dev.flutter.pigeon.quill_native_bridge_android.QuillNativeBridgeApi.getClipboardImage", d.a(), null, 9);
        if(a0 == null) {
            m2.h(null);
        }
        else {
            m2.h(new c(a0, 2));
        }
        m m3 = new m(f0, "dev.flutter.pigeon.quill_native_bridge_android.QuillNativeBridgeApi.copyImageToClipboard", d.a(), null, 9);
        if(a0 == null) {
            m3.h(null);
        }
        else {
            m3.h(new c(a0, 3));
        }
        m m4 = new m(f0, "dev.flutter.pigeon.quill_native_bridge_android.QuillNativeBridgeApi.getClipboardGif", d.a(), null, 9);
        if(a0 == null) {
            m4.h(null);
        }
        else {
            m4.h(new c(a0, 4));
        }
        m m5 = new m(f0, "dev.flutter.pigeon.quill_native_bridge_android.QuillNativeBridgeApi.openGalleryApp", d.a(), null, 9);
        if(a0 == null) {
            m5.h(null);
        }
        else {
            m5.h(new c(a0, 5));
        }
        m m6 = new m(f0, "dev.flutter.pigeon.quill_native_bridge_android.QuillNativeBridgeApi.saveImageToGallery", d.a(), null, 9);
        if(a0 != null) {
            m6.h(new c(a0, 6));
            return;
        }
        m6.h(null);
    }
}

