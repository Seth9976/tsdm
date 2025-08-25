package R;

import I1.u;
import L0.a;
import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import s.f;
import z2.d;

public final class j {
    public final ReentrantReadWriteLock a;
    public final f b;
    public volatile int c;
    public final Handler d;
    public final R.f e;
    public final i f;
    public final d g;
    public final int h;
    public final R.d i;
    public static final Object j;
    public static volatile j k;

    static {
        j.j = new Object();
    }

    public j(t t0) {
        ReentrantReadWriteLock reentrantReadWriteLock0 = new ReentrantReadWriteLock();
        this.a = reentrantReadWriteLock0;
        this.c = 3;
        i i0 = t0.a;
        this.f = i0;
        int v = t0.b;
        this.h = v;
        this.i = t0.c;
        this.d = new Handler(Looper.getMainLooper());
        this.b = new f(0);
        this.g = new d(11);
        R.f f0 = new R.f(this);
        this.e = f0;
        reentrantReadWriteLock0.writeLock().lock();
        if(v == 0) {
            this.c = 0;
        }
        reentrantReadWriteLock0.writeLock().unlock();
        if(this.b() == 0) {
            try {
                i0.a(new e(f0));
            }
            catch(Throwable throwable0) {
                this.d(throwable0);
            }
        }
    }

    public static j a() {
        synchronized(j.j) {
            j j0 = j.k;
            if(j0 != null) {
                return j0;
            }
        }
        throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK\'s manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
    }

    public final int b() {
        this.a.readLock().lock();
        int v = this.c;
        this.a.readLock().unlock();
        return v;
    }

    public final void c() {
        if(this.h != 1) {
            throw new IllegalStateException("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        }
        if(this.b() != 1) {
            this.a.writeLock().lock();
            if(this.c == 0) {
                this.a.writeLock().unlock();
                return;
            }
            this.c = 0;
            this.a.writeLock().unlock();
            j j0 = this.e.a;
            try {
                e e0 = new e(this.e);
                j0.f.a(e0);
            }
            catch(Throwable throwable0) {
                j0.d(throwable0);
            }
        }
    }

    public final void d(Throwable throwable0) {
        ArrayList arrayList0 = new ArrayList();
        this.a.writeLock().lock();
        try {
            this.c = 2;
            arrayList0.addAll(this.b);
            this.b.clear();
        }
        finally {
            this.a.writeLock().unlock();
        }
        h h0 = new h(arrayList0, this.c, throwable0);
        this.d.post(h0);
    }

    public final CharSequence e(CharSequence charSequence0, int v, int v1) {
        C c1;
        d d0;
        Throwable throwable2;
        C c0 = null;
        if(this.b() != 1) {
            throw new IllegalStateException("Not initialized yet");
        }
        if(v < 0) {
            throw new IllegalArgumentException("start cannot be negative");
        }
        if(v1 < 0) {
            throw new IllegalArgumentException("end cannot be negative");
        }
        if(v > v1) {
            throw new IllegalArgumentException("start should be <= than end");
        }
        if(charSequence0 == null) {
            return null;
        }
        if(v > charSequence0.length()) {
            throw new IllegalArgumentException("start should be < than charSequence length");
        }
        if(v1 > charSequence0.length()) {
            throw new IllegalArgumentException("end should be < than charSequence length");
        }
        if(charSequence0.length() != 0 && v != v1) {
            u u0 = this.e.b;
            u0.getClass();
            if(charSequence0 instanceof w) {
                ((w)charSequence0).a();
            }
            Class class0 = y.class;
            if(charSequence0 instanceof w) {
                c0 = new C(((Spannable)charSequence0));
            }
            else {
                try {
                    if(charSequence0 instanceof Spannable) {
                        c0 = new C(((Spannable)charSequence0));
                    }
                    else if(charSequence0 instanceof Spanned && ((Spanned)charSequence0).nextSpanTransition(v - 1, v1 + 1, class0) <= v1) {
                        c0 = new C();  // 初始化器: Ljava/lang/Object;-><init>()V
                        c0.i = false;
                        c0.j = new SpannableString(charSequence0);
                    }
                    goto label_26;
                }
                catch(Throwable throwable0) {
                    throwable2 = throwable0;
                    goto label_54;
                }
                try {
                    c0 = new C(((Spannable)charSequence0));
                }
                catch(Throwable throwable1) {
                    goto label_53;
                }
            }
            try {
            label_26:
                if(c0 != null) {
                    y[] arr_y = (y[])c0.j.getSpans(v, v1, class0);
                    if(arr_y != null && arr_y.length > 0) {
                        for(int v2 = 0; v2 < arr_y.length; ++v2) {
                            y y0 = arr_y[v2];
                            int v3 = c0.j.getSpanStart(y0);
                            int v4 = c0.j.getSpanEnd(y0);
                            if(v3 != v1) {
                                c0.removeSpan(y0);
                            }
                            v = Math.min(v3, v);
                            v1 = Math.max(v4, v1);
                        }
                    }
                }
            }
            catch(Throwable throwable0) {
                throwable2 = throwable0;
                goto label_54;
            }
            if(v == v1) {
            label_63:
                if(charSequence0 instanceof w) {
                    ((w)charSequence0).b();
                    return charSequence0;
                }
            }
            else {
                try {
                    if(v < charSequence0.length()) {
                        goto label_44;
                    }
                    else {
                        goto label_63;
                    }
                    return charSequence0;
                }
                catch(Throwable throwable1) {
                    goto label_53;
                }
                try {
                label_44:
                    d0 = (d)u0.j;
                }
                catch(Throwable throwable3) {
                    throwable2 = throwable3;
                    goto label_54;
                }
                try {
                    c1 = (C)u0.N(charSequence0, v, v1, 0x7FFFFFFF, false, new a(c0, d0, 8));
                    if(c1 != null) {
                        goto label_57;
                    }
                    goto label_61;
                }
                catch(Throwable throwable1) {
                label_53:
                    throwable2 = throwable1;
                }
            label_54:
                if(charSequence0 instanceof w) {
                    ((w)charSequence0).b();
                }
                throw throwable2;
            label_57:
                CharSequence charSequence1 = c1.j;
                if(charSequence0 instanceof w) {
                    ((w)charSequence0).b();
                }
                return charSequence1;
            label_61:
                if(charSequence0 instanceof w) {
                    ((w)charSequence0).b();
                    return charSequence0;
                }
            }
        }
        return charSequence0;
    }

    public final void f(g g0) {
        E1.C.m(g0, "initCallback cannot be null");
        this.a.writeLock().lock();
        try {
            if(this.c == 1 || this.c == 2) {
                int v1 = this.c;
                h h0 = new h(Arrays.asList(new g[]{g0}), v1, null);
                this.d.post(h0);
            }
            else {
                this.b.add(g0);
            }
        }
        finally {
            this.a.writeLock().unlock();
        }
    }
}

