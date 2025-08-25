package io.flutter.view;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class d extends Enum {
    public static final enum d A;
    public static final enum d B;
    public static final enum d C;
    public static final enum d D;
    public static final enum d E;
    public static final d[] F;
    public final int i;
    public static final enum d j;
    public static final enum d k;
    public static final enum d l;
    public static final enum d m;
    public static final enum d n;
    public static final enum d o;
    public static final enum d p;
    public static final enum d q;
    public static final enum d r;
    public static final enum d s;
    public static final enum d t;
    public static final enum d u;
    public static final enum d v;
    public static final enum d w;
    public static final enum d x;
    public static final enum d y;
    public static final enum d z;

    static {
        d.j = new d("TAP", 0, 1);
        d.k = new d("LONG_PRESS", 1, 2);
        d.l = new d("SCROLL_LEFT", 2, 4);
        d.m = new d("SCROLL_RIGHT", 3, 8);
        d.n = new d("SCROLL_UP", 4, 16);
        d.o = new d("SCROLL_DOWN", 5, 0x20);
        d.p = new d("INCREASE", 6, 0x40);
        d.q = new d("DECREASE", 7, 0x80);
        d.r = new d("SHOW_ON_SCREEN", 8, 0x100);
        d.s = new d("MOVE_CURSOR_FORWARD_BY_CHARACTER", 9, 0x200);
        d.t = new d("MOVE_CURSOR_BACKWARD_BY_CHARACTER", 10, 0x400);
        d.u = new d("SET_SELECTION", 11, 0x800);
        d.v = new d("COPY", 12, 0x1000);
        d.w = new d("CUT", 13, 0x2000);
        d.x = new d("PASTE", 14, 0x4000);
        d.y = new d("DID_GAIN_ACCESSIBILITY_FOCUS", 15, 0x8000);
        d.z = new d("DID_LOSE_ACCESSIBILITY_FOCUS", 16, 0x10000);
        d.A = new d("CUSTOM_ACTION", 17, 0x20000);
        d.B = new d("DISMISS", 18, 0x40000);
        d.C = new d("MOVE_CURSOR_FORWARD_BY_WORD", 19, 0x80000);
        d.D = new d("MOVE_CURSOR_BACKWARD_BY_WORD", 20, 0x100000);
        d.E = new d("SET_TEXT", 21, 0x200000);
        d.F = new d[]{d.j, d.k, d.l, d.m, d.n, d.o, d.p, d.q, d.r, d.s, d.t, d.u, d.v, d.w, d.x, d.y, d.z, d.A, d.B, d.C, d.D, d.E, new d("FOCUS", 22, 0x400000), new d("SCROLL_TO_OFFSET", 23, 0x800000)};
    }

    public d(String s, int v, int v1) {
        super(s, v);
        this.i = v1;
    }

    public static d valueOf(String s) {
        return (d)Enum.valueOf(d.class, s);
    }

    public static d[] values() {
        return (d[])d.F.clone();
    }
}

