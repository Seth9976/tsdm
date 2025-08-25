package e2;

import A2.m;
import B2.n;
import C2.f;
import C2.x;
import K1.s;
import N1.N;
import Q1.B;
import Q1.C;
import S1.b;
import W1.w;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff.Mode;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader.TileMode;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import g2.G;
import g2.Q;
import g2.W;
import g2.Z;
import g2.g;
import g2.y;
import j2.k;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import k2.e;
import m2.l;
import n1.j;
import n1.u;
import o.M0;
import o.q;
import o.r0;
import o.x0;
import q2.h;
import y2.a;
import y2.c;
import y2.t;
import y2.v;
import z1.i;

public final class d implements a, c {
    public final Object i;
    public final Object j;
    public final Object k;
    public final Object l;
    public final Object m;
    public Object n;

    public d() {
        this.i = new int[]{0x7F07004C, 0x7F07004A, 0x7F070000};  // drawable:abc_textfield_search_default_mtrl_alpha
        this.j = new int[]{0x7F070018, 0x7F07003B, 0x7F07001F, 0x7F07001A, 0x7F07001B, 0x7F07001E, 0x7F07001D};  // drawable:abc_ic_commit_search_api_mtrl_alpha
        this.k = new int[]{0x7F070049, 0x7F07004B, 0x7F070011, 0x7F070045, 0x7F070046, 0x7F070047, 0x7F070048};  // drawable:abc_textfield_activated_mtrl_alpha
        this.l = new int[]{0x7F070031, 0x7F07000F, 0x7F070030};  // drawable:abc_popup_background_mtrl_mult
        this.m = new int[]{0x7F070043, 0x7F07004D};  // drawable:abc_tab_indicator_material
        this.n = new int[]{0x7F070003, 0x7F070009, 0x7F070004, 0x7F07000A};  // drawable:abc_btn_check_material
    }

    public d(C c0, m m0, n n0, b b0) {
        this.i = b0;
        this.j = n0.b(new f(this, 21));
        this.k = c0;
        this.l = m0;
        this.m = new e2.c(c0, m0);
        this.n = k2.f.g;
    }

    @Override  // y2.c
    public ArrayList E(t t0) {
        i.e(t0, "container");
        S1.c c0 = null;
        o o0 = t0.c instanceof o ? ((o)t0.c) : null;
        if(o0 != null) {
            c0 = o0.i;
        }
        if(c0 == null) {
            throw new IllegalStateException(("Class for loading annotations is not found: " + t0.f.b()).toString());
        }
        ArrayList arrayList0 = new ArrayList(1);
        i.e(c0.a, "klass");
        Annotation[] arr_annotation = c0.a.getDeclaredAnnotations();
        i.d(arr_annotation, "klass.declaredAnnotations");
        for(int v = 0; v < arr_annotation.length; ++v) {
            Annotation annotation0 = arr_annotation[v];
            i.d(annotation0, "annotation");
            Class class0 = j.m(j.l(annotation0));
            M0 m00 = this.p(T1.d.a(class0), new S1.a(annotation0), arrayList0);
            if(m00 != null) {
                android.support.v4.media.session.a.N(m00, annotation0, class0);
            }
        }
        return arrayList0;
    }

    @Override  // y2.c
    public List O(v v0, G g0) {
        i.e(g0, "proto");
        return this.r(v0, g0, 3);
    }

    @Override  // y2.c
    public List R(v v0, l l0, int v1, int v2, Z z0) {
        i.e(l0, "callableProto");
        d2.b.i(v1, "kind");
        p p0 = d.i(l0, v0.a, v0.b, v1, false);
        if(p0 != null) {
            if(l0 instanceof y) {
                int v3 = ((y)l0).k;
                return (v3 & 0x20) != 0x20 && (v3 & 0x40) != 0x40 ? d.h(this, v0, new p(p0.a + '@' + v2), null, false, 60) : d.h(this, v0, new p(p0.a + '@' + (v2 + 1)), null, false, 60);
            }
            if(l0 instanceof G) {
                int v4 = ((G)l0).k;
                return (v4 & 0x20) != 0x20 && (v4 & 0x40) != 0x40 ? d.h(this, v0, new p(p0.a + '@' + v2), null, false, 60) : d.h(this, v0, new p(p0.a + '@' + (v2 + 1)), null, false, 60);
            }
            if(!(l0 instanceof g2.l)) {
                throw new UnsupportedOperationException("Unsupported message: " + l0.getClass());
            }
            if(((t)v0).g == g2.i.l) {
                return d.h(this, v0, new p(p0.a + '@' + (v2 + 2)), null, false, 60);
            }
            return ((t)v0).h ? d.h(this, v0, new p(p0.a + '@' + (v2 + 1)), null, false, 60) : d.h(this, v0, new p(p0.a + '@' + v2), null, false, 60);
        }
        return u.i;
    }

    @Override  // y2.c
    public ArrayList Y(W w0, i2.f f0) {
        i.e(w0, "proto");
        i.e(f0, "nameResolver");
        Object object0 = w0.i(k.h);
        i.d(object0, "proto.getExtension(JvmPr….typeParameterAnnotation)");
        ArrayList arrayList0 = new ArrayList(n1.o.u(((Iterable)object0)));
        for(Object object1: ((Iterable)object0)) {
            i.d(((g)object1), "it");
            arrayList0.add(((e2.c)this.m).B0(((g)object1), f0));
        }
        return arrayList0;
    }

    public static final q2.g a(d d0, l2.f f0, Object object0) {
        q2.g g0 = h.a.b(((C)d0.k), object0);
        if(g0 == null) {
            i.e(("Unsupported annotation argument: " + f0), "message");
            return new q2.j("Unsupported annotation argument: " + f0);
        }
        return g0;
    }

    @Override  // y2.a
    public Object b(v v0, G g0, x x0) {
        i.e(g0, "proto");
        return this.q(v0, g0, 2, x0, e2.b.l);
    }

    public static boolean c(int[] arr_v, int v) {
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            if(arr_v[v1] == v) {
                return true;
            }
        }
        return false;
    }

    @Override  // y2.c
    public List d(v v0, l l0, int v1) {
        i.e(l0, "proto");
        d2.b.i(v1, "kind");
        p p0 = d.i(l0, v0.a, v0.b, v1, false);
        return p0 != null ? d.h(this, v0, new p(d2.b.f(new StringBuilder(), p0.a, "@0")), null, false, 60) : u.i;
    }

    public static ColorStateList e(Context context0, int v) {
        int v1 = x0.c(context0, 0x7F03005F);  // attr:colorControlHighlight
        int v2 = x0.b(context0, 0x7F03005D);  // attr:colorButtonNormal
        int v3 = z.a.b(v1, v);
        int v4 = z.a.b(v1, v);
        return new ColorStateList(new int[][]{x0.b, x0.d, x0.c, x0.f}, new int[]{v2, v3, v4, v});
    }

    @Override  // y2.c
    public List f(v v0, G g0) {
        i.e(g0, "proto");
        return this.r(v0, g0, 2);
    }

    @Override  // y2.a
    public Object f0(v v0, G g0, x x0) {
        i.e(g0, "proto");
        return this.q(v0, g0, 3, x0, e2.b.k);
    }

    public List g(v v0, p p0, boolean z, boolean z1, Boolean boolean0, boolean z2) {
        S1.c c0 = this.k(v0, z, z1, boolean0, z2);
        if(c0 == null) {
            if(v0 instanceof t) {
                N n0 = ((t)v0).c;
                o o0 = n0 instanceof o ? ((o)n0) : null;
                c0 = o0 == null ? null : o0.i;
            }
            else {
                c0 = null;
            }
        }
        List list0 = u.i;
        if(c0 != null) {
            List list1 = (List)((e2.a)((B2.f)this.j).l(c0)).a.get(p0);
            return list1 == null ? list0 : list1;
        }
        return list0;
    }

    public static List h(d d0, v v0, p p0, Boolean boolean0, boolean z, int v1) {
        boolean z1 = (v1 & 4) == 0;
        if((v1 & 16) != 0) {
            boolean0 = null;
        }
        return (v1 & 0x20) == 0 ? d0.g(v0, p0, z1, false, boolean0, z) : d0.g(v0, p0, z1, false, boolean0, false);
    }

    public static p i(l l0, i2.f f0, B b0, int v, boolean z) {
        i.e(l0, "proto");
        i.e(f0, "nameResolver");
        d2.b.i(v, "kind");
        if(l0 instanceof g2.l) {
            e e0 = k2.h.a(((g2.l)l0), f0, b0);
            return e0 == null ? null : android.support.v4.media.session.a.y(e0);
        }
        if(l0 instanceof y) {
            e e1 = k2.h.c(((y)l0), f0, b0);
            return e1 == null ? null : android.support.v4.media.session.a.y(e1);
        }
        if(l0 instanceof G) {
            i.d(k.d, "propertySignature");
            j2.e e2 = (j2.e)b.a.z(l0, k.d);
            if(e2 != null) {
                switch(P.i.b(v)) {
                    case 1: {
                        return b.a.D(((G)l0), f0, b0, true, true, z);
                    }
                    case 2: {
                        if((e2.j & 4) == 4) {
                            j2.c c0 = e2.m;
                            i.d(c0, "signature.getter");
                            return new p(f0.p(c0.k) + f0.p(c0.l));
                        }
                        return null;
                    }
                    case 3: {
                        if((e2.j & 8) == 8) {
                            j2.c c1 = e2.n;
                            i.d(c1, "signature.setter");
                            return new p(f0.p(c1.k) + f0.p(c1.l));
                        }
                        return null;
                    }
                    default: {
                        return null;
                    }
                }
            }
        }
        return null;
    }

    public static LayerDrawable j(r0 r00, Context context0, int v) {
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable1;
        BitmapDrawable bitmapDrawable0;
        int v1 = context0.getResources().getDimensionPixelSize(v);
        Drawable drawable0 = r00.f(context0, 0x7F07003F);  // drawable:abc_star_black_48dp
        Drawable drawable1 = r00.f(context0, 0x7F070040);  // drawable:abc_star_half_black_48dp
        if(!(drawable0 instanceof BitmapDrawable) || drawable0.getIntrinsicWidth() != v1 || drawable0.getIntrinsicHeight() != v1) {
            Bitmap bitmap0 = Bitmap.createBitmap(v1, v1, Bitmap.Config.ARGB_8888);
            Canvas canvas0 = new Canvas(bitmap0);
            drawable0.setBounds(0, 0, v1, v1);
            drawable0.draw(canvas0);
            bitmapDrawable0 = new BitmapDrawable(bitmap0);
            bitmapDrawable1 = new BitmapDrawable(bitmap0);
        }
        else {
            bitmapDrawable0 = (BitmapDrawable)drawable0;
            bitmapDrawable1 = new BitmapDrawable(bitmapDrawable0.getBitmap());
        }
        bitmapDrawable1.setTileModeX(Shader.TileMode.REPEAT);
        if(!(drawable1 instanceof BitmapDrawable) || drawable1.getIntrinsicWidth() != v1 || drawable1.getIntrinsicHeight() != v1) {
            Bitmap bitmap1 = Bitmap.createBitmap(v1, v1, Bitmap.Config.ARGB_8888);
            Canvas canvas1 = new Canvas(bitmap1);
            drawable1.setBounds(0, 0, v1, v1);
            drawable1.draw(canvas1);
            bitmapDrawable2 = new BitmapDrawable(bitmap1);
        }
        else {
            bitmapDrawable2 = (BitmapDrawable)drawable1;
        }
        LayerDrawable layerDrawable0 = new LayerDrawable(new Drawable[]{bitmapDrawable0, bitmapDrawable2, bitmapDrawable1});
        layerDrawable0.setId(0, 0x1020000);
        layerDrawable0.setId(1, 0x102000F);
        layerDrawable0.setId(2, 0x102000D);
        return layerDrawable0;
    }

    public S1.c k(v v0, boolean z, boolean z1, Boolean boolean0, boolean z2) {
        i.e(v0, "container");
        g2.i i0 = g2.i.k;
        b b0 = (b)this.i;
        N n0 = v0.c;
        if(z) {
            if(boolean0 == null) {
                throw new IllegalStateException(("isConst should not be null for property (container=" + v0 + ')').toString());
            }
            if(v0 instanceof t && ((t)v0).g == i0) {
                l2.f f0 = l2.f.e("DefaultImpls");
                return E1.C.x(b0, ((t)v0).f.d(f0), ((k2.f)this.n));
            }
            if(boolean0.booleanValue() && v0 instanceof y2.u) {
                e2.h h0 = n0 instanceof e2.h ? ((e2.h)n0) : null;
                t2.b b1 = h0 == null ? null : h0.j;
                if(b1 != null) {
                    String s = b1.e();
                    i.d(s, "facadeClassName.internalName");
                    return E1.C.x(b0, l2.b.j(new l2.c(N2.m.Z(s, '/', '.'))), ((k2.f)this.n));
                }
            }
        }
        if(z1 && v0 instanceof t && ((t)v0).g == g2.i.n) {
            t t0 = ((t)v0).e;
            if(t0 != null && (t0.g == g2.i.j || t0.g == g2.i.l || z2 && (t0.g == i0 || t0.g == g2.i.m))) {
                o o0 = t0.c instanceof o ? ((o)t0.c) : null;
                return o0 == null ? null : o0.i;
            }
        }
        if(v0 instanceof y2.u && n0 instanceof e2.h) {
            i.c(n0, "null cannot be cast to non-null type org.jetbrains.kotlin.load.kotlin.JvmPackagePartSource");
            S1.c c0 = ((e2.h)n0).k;
            return c0 == null ? E1.C.x(b0, ((e2.h)n0).a(), ((k2.f)this.n)) : c0;
        }
        return null;
    }

    public ColorStateList l(Context context0, int v) {
        switch(v) {
            case 0x7F070002: {  // drawable:abc_btn_borderless_material
                return d.e(context0, 0);
            }
            case 0x7F070007: {  // drawable:abc_btn_colored_material
                return d.e(context0, x0.c(context0, 0x7F03005B));  // attr:colorAccent
            }
            case 0x7F070008: {  // drawable:abc_btn_default_mtrl_shape
                return d.e(context0, x0.c(context0, 0x7F03005D));  // attr:colorButtonNormal
            }
            case 0x7F070014: {  // drawable:abc_edit_text_material
                return E1.C.z(context0, 0x7F050015);  // color:abc_tint_edittext
            }
            case 0x7F07003D:   // drawable:abc_spinner_mtrl_am_alpha
            case 0x7F07003E: {  // drawable:abc_spinner_textfield_background_material
                return E1.C.z(context0, 0x7F050017);  // color:abc_tint_spinner
            }
            case 0x7F070041: {  // drawable:abc_switch_thumb_material
                int[][] arr2_v = new int[3][];
                int[] arr_v = new int[3];
                ColorStateList colorStateList0 = x0.d(context0, 0x7F030064);  // attr:colorSwitchThumbNormal
                if(colorStateList0 != null && colorStateList0.isStateful()) {
                    arr2_v[0] = x0.b;
                    arr_v[0] = colorStateList0.getColorForState(x0.b, 0);
                    arr2_v[1] = x0.e;
                    arr_v[1] = x0.c(context0, 0x7F03005E);  // attr:colorControlActivated
                    arr2_v[2] = x0.f;
                    arr_v[2] = colorStateList0.getDefaultColor();
                    return new ColorStateList(arr2_v, arr_v);
                }
                arr2_v[0] = x0.b;
                arr_v[0] = x0.b(context0, 0x7F030064);  // attr:colorSwitchThumbNormal
                arr2_v[1] = x0.e;
                arr_v[1] = x0.c(context0, 0x7F03005E);  // attr:colorControlActivated
                arr2_v[2] = x0.f;
                arr_v[2] = x0.c(context0, 0x7F030064);  // attr:colorSwitchThumbNormal
                return new ColorStateList(arr2_v, arr_v);
            }
            case 0x7F070042: {  // drawable:abc_switch_track_mtrl_alpha
                return E1.C.z(context0, 0x7F050018);  // color:abc_tint_switch_track
            }
            default: {
                if(d.c(((int[])this.j), v)) {
                    return x0.d(context0, 0x7F030060);  // attr:colorControlNormal
                }
                if(d.c(((int[])this.m), v)) {
                    return E1.C.z(context0, 0x7F050014);  // color:abc_tint_default
                }
                if(d.c(((int[])this.n), v)) {
                    return E1.C.z(context0, 0x7F050013);  // color:abc_tint_btn_checkable
                }
                return v == 0x7F07003A ? E1.C.z(context0, 0x7F050016) : null;  // drawable:abc_seekbar_thumb_material
            }
        }
    }

    public boolean m(l2.b b0) {
        if(b0.f() != null && i.a(b0.i().b(), "Container")) {
            S1.c c0 = E1.C.x(((b)this.i), b0, ((k2.f)this.n));
            if(c0 != null) {
                i.e(c0.a, "klass");
                Annotation[] arr_annotation = c0.a.getDeclaredAnnotations();
                i.d(arr_annotation, "klass.declaredAnnotations");
                boolean z = false;
                for(int v = 0; v < arr_annotation.length; ++v) {
                    Annotation annotation0 = arr_annotation[v];
                    i.d(annotation0, "annotation");
                    if(T1.d.a(j.m(j.l(annotation0))).equals(w.b)) {
                        z = true;
                    }
                }
                return z;
            }
        }
        return false;
    }

    public M0 n(l2.b b0, N n0, List list0) {
        i.e(list0, "result");
        return new M0(this, N1.w.f(((C)this.k), b0, ((m)this.l)), b0, list0, n0);
    }

    @Override  // y2.c
    public List o(v v0, g2.t t0) {
        i.e(v0, "container");
        String s = v0.a.p(t0.l);
        String s1 = k2.b.b(((t)v0).f.c());
        i.e(s1, "desc");
        return d.h(this, v0, new p(s + '#' + s1), null, false, 60);
    }

    public M0 p(l2.b b0, S1.a a0, List list0) {
        i.e(list0, "result");
        return J1.a.a.contains(b0) ? null : this.n(b0, a0, list0);
    }

    public Object q(v v0, G g0, int v1, x x0, y1.c c0) {
        S1.c c1 = this.k(v0, true, true, i2.e.A.c(g0.l), k2.h.d(g0));
        if(c1 == null) {
            if(v0 instanceof t) {
                N n0 = ((t)v0).c;
                o o0 = n0 instanceof o ? ((o)n0) : null;
                c1 = o0 == null ? null : o0.i;
            }
            else {
                c1 = null;
            }
        }
        if(c1 != null) {
            i.e(e2.f.e, "version");
            boolean z = c1.b.b.a(e2.f.e.b, e2.f.e.c, e2.f.e.d);
            p p0 = d.i(g0, v0.a, v0.b, v1, z);
            if(p0 != null) {
                q2.g g1 = c0.k(((B2.f)this.j).l(c1), p0);
                if(g1 != null) {
                    if(s.a(x0)) {
                        if(g1 instanceof q2.d) {
                            return new q2.x(((Number)((q2.d)g1).a).byteValue());
                        }
                        if(g1 instanceof q2.u) {
                            return new q2.x(((Number)((q2.u)g1).a).shortValue());
                        }
                        if(g1 instanceof q2.k) {
                            return new q2.x(((Number)((q2.k)g1).a).intValue());
                        }
                        if(g1 instanceof q2.s) {
                            return new q2.x(((Number)((q2.s)g1).a).longValue());
                        }
                    }
                    return g1;
                }
            }
        }
        return null;
    }

    public List r(v v0, G g0, int v1) {
        Boolean boolean0 = i2.e.A.c(g0.l);
        boolean z = k2.h.d(g0);
        List list0 = u.i;
        boolean z1 = true;
        B b0 = v0.b;
        i2.f f0 = v0.a;
        if(v1 == 1) {
            p p0 = b.a.E(g0, f0, b0, 40);
            return p0 == null ? list0 : d.h(this, v0, p0, boolean0, z, 8);
        }
        p p1 = b.a.E(g0, f0, b0, 0x30);
        if(p1 != null) {
            boolean z2 = N2.m.N(p1.a, "$delegate");
            if(v1 != 3) {
                z1 = false;
            }
            return z2 == z1 ? this.g(v0, p1, true, true, boolean0, z) : list0;
        }
        return list0;
    }

    @Override  // y2.c
    public List s(v v0, l l0, int v1) {
        i.e(l0, "proto");
        d2.b.i(v1, "kind");
        if(v1 == 2) {
            return this.r(v0, ((G)l0), 1);
        }
        p p0 = d.i(l0, v0.a, v0.b, v1, false);
        return p0 == null ? u.i : d.h(this, v0, p0, null, false, 60);
    }

    public static void t(Drawable drawable0, int v, PorterDuff.Mode porterDuff$Mode0) {
        PorterDuffColorFilter porterDuffColorFilter0;
        Drawable drawable1 = drawable0.mutate();
        if(porterDuff$Mode0 == null) {
            porterDuff$Mode0 = q.b;
        }
        synchronized(q.class) {
            porterDuffColorFilter0 = r0.h(v, porterDuff$Mode0);
        }
        drawable1.setColorFilter(porterDuffColorFilter0);
    }

    @Override  // y2.c
    public ArrayList x0(Q q0, i2.f f0) {
        i.e(q0, "proto");
        i.e(f0, "nameResolver");
        Object object0 = q0.i(k.f);
        i.d(object0, "proto.getExtension(JvmProtoBuf.typeAnnotation)");
        ArrayList arrayList0 = new ArrayList(n1.o.u(((Iterable)object0)));
        for(Object object1: ((Iterable)object0)) {
            i.d(((g)object1), "it");
            arrayList0.add(((e2.c)this.m).B0(((g)object1), f0));
        }
        return arrayList0;
    }
}

