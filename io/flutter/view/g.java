package io.flutter.view;

import android.graphics.Rect;
import android.opengl.Matrix;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.LocaleSpan;
import android.text.style.TtsSpan.Builder;
import android.text.style.URLSpan;
import d2.b;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;

public final class g {
    public String A;
    public int B;
    public boolean C;
    public int D;
    public int E;
    public int F;
    public int G;
    public float H;
    public String I;
    public String J;
    public float K;
    public float L;
    public float M;
    public float N;
    public float[] O;
    public g P;
    public final ArrayList Q;
    public final ArrayList R;
    public ArrayList S;
    public e T;
    public e U;
    public boolean V;
    public float[] W;
    public boolean X;
    public float[] Y;
    public Rect Z;
    public final k a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public float l;
    public float m;
    public float n;
    public String o;
    public String p;
    public ArrayList q;
    public String r;
    public ArrayList s;
    public String t;
    public ArrayList u;
    public String v;
    public ArrayList w;
    public String x;
    public ArrayList y;
    public String z;

    public g(k k0) {
        this.b = -1;
        this.B = -1;
        this.C = false;
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.V = true;
        this.X = true;
        this.a = k0;
    }

    public static boolean a(g g0, d d0) {
        return (g0.d & d0.i) != 0;
    }

    public static CharSequence b(g g0) {
        CharSequence[] arr_charSequence = {g.d(g0.r, g0.s), g0.e(), g.d(g0.x, g0.y)};
        CharSequence charSequence0 = null;
        for(int v = 0; v < 3; ++v) {
            CharSequence charSequence1 = arr_charSequence[v];
            if(charSequence1 != null && charSequence1.length() > 0) {
                charSequence0 = charSequence0 == null || charSequence0.length() == 0 ? charSequence1 : TextUtils.concat(new CharSequence[]{charSequence0, ", ", charSequence1});
            }
        }
        return charSequence0;
    }

    public final void c(ArrayList arrayList0) {
        if(this.h(12)) {
            arrayList0.add(this);
        }
        for(Object object0: this.Q) {
            ((g)object0).c(arrayList0);
        }
    }

    public static SpannableString d(String s, ArrayList arrayList0) {
        if(s == null) {
            return null;
        }
        SpannableString spannableString0 = new SpannableString(s);
        if(arrayList0 != null) {
            for(Object object0: arrayList0) {
                i i0 = (i)object0;
                switch(P.i.b(i0.c)) {
                    case 0: {
                        spannableString0.setSpan(new TtsSpan.Builder("android.type.verbatim").build(), i0.a, i0.b, 0);
                        break;
                    }
                    case 1: {
                        spannableString0.setSpan(new LocaleSpan(Locale.forLanguageTag(((f)i0).d)), i0.a, i0.b, 0);
                        break;
                    }
                    case 2: {
                        spannableString0.setSpan(new URLSpan(((j)i0).d), i0.a, i0.b, 0);
                    }
                }
            }
        }
        return spannableString0;
    }

    public final SpannableString e() {
        ArrayList arrayList0 = this.q;
        if(this.A != null && this.A.length() > 0) {
            arrayList0 = arrayList0 == null ? new ArrayList() : new ArrayList(arrayList0);
            j j0 = new j();  // 初始化器: Ljava/lang/Object;-><init>()V
            j0.a = 0;
            j0.b = this.p.length();
            j0.d = this.A;
            j0.c = 3;
            arrayList0.add(j0);
        }
        return g.d(this.p, arrayList0);
    }

    public final String f() {
        if(this.h(13) && (this.p != null && !this.p.isEmpty())) {
            return this.p;
        }
        for(Object object0: this.Q) {
            String s = ((g)object0).f();
            if(s != null && !s.isEmpty()) {
                return s;
            }
            if(false) {
                break;
            }
        }
        return null;
    }

    public static ArrayList g(ByteBuffer byteBuffer0, ByteBuffer[] arr_byteBuffer) {
        int v = byteBuffer0.getInt();
        if(v == -1) {
            return null;
        }
        ArrayList arrayList0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = byteBuffer0.getInt();
            int v3 = byteBuffer0.getInt();
            int[] arr_v = P.i.c(3);
            int v4 = arr_v[byteBuffer0.getInt()];
            switch(P.i.b(v4)) {
                case 0: {
                    byteBuffer0.getInt();
                    h h0 = new h();  // 初始化器: Ljava/lang/Object;-><init>()V
                    h0.a = v2;
                    h0.b = v3;
                    h0.c = v4;
                    arrayList0.add(h0);
                    break;
                }
                case 1: {
                    ByteBuffer byteBuffer1 = arr_byteBuffer[byteBuffer0.getInt()];
                    f f0 = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
                    f0.a = v2;
                    f0.b = v3;
                    f0.c = v4;
                    f0.d = Charset.forName("UTF-8").decode(byteBuffer1).toString();
                    arrayList0.add(f0);
                }
            }
        }
        return arrayList0;
    }

    public final boolean h(int v) {
        int v1 = this.c;
        return (b.b(v) & v1) != 0;
    }

    public final g i(float[] arr_f, boolean z) {
        float f = arr_f[3];
        boolean z1 = false;
        float f1 = arr_f[0] / f;
        float f2 = arr_f[1] / f;
        if(f1 >= this.K && f1 < this.M && f2 >= this.L && f2 < this.N) {
            float[] arr_f1 = new float[4];
            for(Object object0: this.R) {
                g g0 = (g)object0;
                if(!g0.h(14)) {
                    if(g0.V) {
                        g0.V = false;
                        if(g0.W == null) {
                            g0.W = new float[16];
                        }
                        if(!Matrix.invertM(g0.W, 0, g0.O, 0)) {
                            Arrays.fill(g0.W, 0.0f);
                        }
                    }
                    Matrix.multiplyMV(arr_f1, 0, g0.W, 0, arr_f, 0);
                    g g1 = g0.i(arr_f1, z);
                    if(g1 != null) {
                        return g1;
                    }
                    if(false) {
                        break;
                    }
                }
            }
            if(z && this.i != -1) {
                z1 = true;
            }
            return !this.j() && !z1 ? null : this;
        }
        return null;
    }

    // 去混淆评级： 中等(80)
    public final boolean j() {
        return !this.h(12) && (this.h(22) || (this.d & -61) != 0 || (this.c & 0xA301F7) != 0 || this.p != null && !this.p.isEmpty() || this.r != null && !this.r.isEmpty() || this.x != null && !this.x.isEmpty());
    }

    public static void k(float[] arr_f, float[] arr_f1, float[] arr_f2) {
        Matrix.multiplyMV(arr_f, 0, arr_f1, 0, arr_f2, 0);
        float f = arr_f[3];
        arr_f[0] /= f;
        arr_f[1] /= f;
        arr_f[2] /= f;
        arr_f[3] = 0.0f;
    }

    public final void l(float[] arr_f, HashSet hashSet0, boolean z) {
        hashSet0.add(this);
        if(this.X) {
            z = true;
        }
        if(z) {
            if(this.Y == null) {
                this.Y = new float[16];
            }
            if(this.O == null) {
                this.O = new float[16];
            }
            Matrix.multiplyMM(this.Y, 0, arr_f, 0, this.O, 0);
            float[] arr_f1 = {0.0f, 0.0f, 0.0f, 1.0f};
            float[] arr_f2 = new float[4];
            float[] arr_f3 = new float[4];
            float[] arr_f4 = new float[4];
            float[] arr_f5 = new float[4];
            arr_f1[0] = this.K;
            arr_f1[1] = this.L;
            g.k(arr_f2, this.Y, arr_f1);
            arr_f1[0] = this.M;
            arr_f1[1] = this.L;
            g.k(arr_f3, this.Y, arr_f1);
            arr_f1[0] = this.M;
            arr_f1[1] = this.N;
            g.k(arr_f4, this.Y, arr_f1);
            arr_f1[0] = this.K;
            arr_f1[1] = this.N;
            g.k(arr_f5, this.Y, arr_f1);
            if(this.Z == null) {
                this.Z = new Rect();
            }
            this.Z.set(Math.round(Math.min(arr_f2[0], Math.min(arr_f3[0], Math.min(arr_f4[0], arr_f5[0])))), Math.round(Math.min(arr_f2[1], Math.min(arr_f3[1], Math.min(arr_f4[1], arr_f5[1])))), Math.round(Math.max(arr_f2[0], Math.max(arr_f3[0], Math.max(arr_f4[0], arr_f5[0])))), Math.round(Math.max(arr_f2[1], Math.max(arr_f3[1], Math.max(arr_f4[1], arr_f5[1])))));
            this.X = false;
        }
        int v = -1;
        for(Object object0: this.Q) {
            ((g)object0).B = v;
            v = ((g)object0).b;
            ((g)object0).l(this.Y, hashSet0, z);
        }
    }
}

