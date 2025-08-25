package z;

import android.graphics.Path;
import android.util.Log;
import n1.B;

public final class d {
    public char a;
    public final float[] b;

    public d(char c, float[] arr_f) {
        this.a = c;
        this.b = arr_f;
    }

    public d(d d0) {
        this.a = d0.a;
        this.b = B.f(d0.b, d0.b.length);
    }

    public static void a(Path path0, float f, float f1, float f2, float f3, float f4, float f5, float f6, boolean z, boolean z1) {
        double f26;
        double f25;
        double f7 = Math.toRadians(f6);
        double f8 = Math.cos(f7);
        double f9 = Math.sin(f7);
        double f10 = (double)f;
        double f11 = (((double)f1) * f9 + f10 * f8) / ((double)f4);
        double f12 = (((double)f1) * f8 + ((double)(-f)) * f9) / ((double)f5);
        double f13 = (((double)f3) * f9 + ((double)f2) * f8) / ((double)f4);
        double f14 = (((double)f3) * f8 + ((double)(-f2)) * f9) / ((double)f5);
        double f15 = f11 - f13;
        double f16 = f12 - f14;
        double f17 = (f11 + f13) / 2.0;
        double f18 = (f12 + f14) / 2.0;
        double f19 = f16 * f16 + f15 * f15;
        if(f19 == 0.0) {
            Log.w("PathParser", " Points are coincident");
            return;
        }
        double f20 = 1.0 / f19 - 0.25;
        if(f20 < 0.0) {
            Log.w("PathParser", "Points are too far apart " + f19);
            double f21 = Math.sqrt(f19);
            d.a(path0, f, f1, f2, f3, f4 * ((float)(f21 / 1.99999)), ((float)(f21 / 1.99999)) * f5, f6, z, z1);
            return;
        }
        double f22 = Math.sqrt(f20);
        double f23 = f22 * f15;
        double f24 = f22 * f16;
        if(z == z1) {
            f25 = f17 - f24;
            f26 = f18 + f23;
        }
        else {
            f25 = f17 + f24;
            f26 = f18 - f23;
        }
        double f27 = Math.atan2(f12 - f26, f11 - f25);
        double f28 = Math.atan2(f14 - f26, f13 - f25) - f27;
        int v = Double.compare(f28, 0.0);
        if(z1 != v >= 0) {
            f28 = v <= 0 ? f28 + 6.283185 : f28 - 6.283185;
        }
        double f29 = f25 * ((double)f4);
        double f30 = f26 * ((double)f5);
        int v1 = (int)Math.ceil(Math.abs(f28 * 4.0 / 3.141593));
        double f31 = Math.cos(f7);
        double f32 = Math.sin(f7);
        double f33 = Math.cos(f27);
        double f34 = Math.sin(f27);
        double f35 = (double)f1;
        double f36 = -((double)f4) * f31;
        double f37 = ((double)f5) * f32;
        double f38 = f36 * f34 - f37 * f33;
        double f39 = -((double)f4) * f32;
        double f40 = ((double)f5) * f31;
        double f41 = f33 * f40 + f34 * f39;
        double f42 = f27;
        int v2 = 0;
        while(v2 < v1) {
            double f43 = f42 + f28 / ((double)v1);
            double f44 = Math.sin(f43);
            double f45 = Math.cos(f43);
            double f46 = ((double)f4) * f31 * f45 + (f29 * f8 - f30 * f9) - f37 * f44;
            double f47 = f40 * f44 + (((double)f4) * f32 * f45 + (f30 * f8 + f29 * f9));
            double f48 = f36 * f44 - f37 * f45;
            double f49 = f45 * f40 + f44 * f39;
            double f50 = f43 - f42;
            double f51 = Math.tan(f50 / 2.0);
            double f52 = (Math.sqrt(f51 * 3.0 * f51 + 4.0) - 1.0) * Math.sin(f50) / 3.0;
            path0.rLineTo(0.0f, 0.0f);
            path0.cubicTo(((float)(f38 * f52 + f10)), ((float)(f41 * f52 + f35)), ((float)(f46 - f52 * f48)), ((float)(f47 - f52 * f49)), ((float)f46), ((float)f47));
            ++v2;
            f10 = f46;
            f35 = f47;
            f42 = f43;
            f41 = f49;
            f38 = f48;
        }
    }

    public static void b(d[] arr_d, Path path0) {
        int v5;
        float f18;
        d d1;
        float f15;
        float f14;
        float f39;
        float f38;
        float f37;
        float f36;
        float f35;
        boolean z;
        d d2;
        float f24;
        float f22;
        float f19;
        int v7;
        int v6;
        int v3;
        float f = 0.0f;
        float f1 = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        int v = 109;
        int v1 = 0;
        while(v1 < arr_d.length) {
            d d0 = arr_d[v1];
            int v2 = d0.a;
            float f6 = f;
            float f7 = f1;
            float f8 = f2;
            float f9 = f3;
            switch(v2) {
                case 65: 
                case 97: {
                    v3 = 7;
                    break;
                }
                case 67: 
                case 99: {
                    v3 = 6;
                    break;
                }
                case 81: 
                case 83: 
                case 0x71: 
                case 0x73: {
                    v3 = 4;
                    break;
                }
                case 72: 
                case 86: 
                case 104: 
                case 0x76: {
                    v3 = 1;
                    break;
                }
                case 90: 
                case 0x7A: {
                    path0.close();
                    path0.moveTo(f4, f5);
                    f6 = f4;
                    f8 = f6;
                    f7 = f5;
                    f9 = f7;
                    v3 = 2;
                    break;
                }
                default: {
                    v3 = 2;
                }
            }
            float f10 = f7;
            float f11 = f4;
            float f12 = f5;
            float f13 = f6;
            int v4 = 0;
            while(true) {
                float[] arr_f = d0.b;
                if(v4 >= arr_f.length) {
                    break;
                }
                switch(v2) {
                    case 65: {
                    label_60:
                        v5 = v4;
                        d1 = d0;
                        v6 = v1;
                        v7 = 65;
                        d.a(path0, f13, f10, arr_f[v5 + 5], arr_f[v5 + 6], arr_f[v5], arr_f[v5 + 1], arr_f[v5 + 2], arr_f[v5 + 3] != 0.0f, arr_f[v5 + 4] != 0.0f);
                        f8 = arr_f[v5 + 5];
                        f19 = arr_f[v5 + 6];
                        f9 = f19;
                        f18 = f8;
                        goto label_243;
                    }
                    case 67: {
                        v5 = v4;
                        v6 = v1;
                        d1 = d0;
                        v7 = 67;
                        path0.cubicTo(arr_f[v5], arr_f[v5 + 1], arr_f[v5 + 2], arr_f[v5 + 3], arr_f[v5 + 4], arr_f[v5 + 5]);
                        float f20 = arr_f[v5 + 4];
                        float f21 = arr_f[v5 + 5];
                        f8 = arr_f[v5 + 2];
                        f9 = arr_f[v5 + 3];
                        f19 = f21;
                        f18 = f20;
                        goto label_243;
                    }
                    case 72: {
                        v5 = v4;
                        d1 = d0;
                        v7 = 72;
                        f19 = f10;
                        v6 = v1;
                        path0.lineTo(arr_f[v5], f19);
                        f18 = arr_f[v5];
                        goto label_243;
                    }
                    case 76: {
                        v5 = v4;
                        path0.lineTo(arr_f[v5], arr_f[v5 + 1]);
                        f18 = arr_f[v5];
                        f19 = arr_f[v5 + 1];
                        v6 = v1;
                        d1 = d0;
                        goto label_242;
                    }
                    case 77: {
                        v5 = v4;
                        f18 = arr_f[v5];
                        f19 = arr_f[v5 + 1];
                        if(v5 > 0) {
                            path0.lineTo(f18, f19);
                        }
                        else {
                            path0.moveTo(f18, f19);
                            f11 = f18;
                            f12 = f19;
                        }
                        v6 = v1;
                        d1 = d0;
                        goto label_242;
                    }
                    case 81: {
                        v5 = v4;
                        v6 = v1;
                        d1 = d0;
                        v7 = 81;
                        path0.quadTo(arr_f[v5], arr_f[v5 + 1], arr_f[v5 + 2], arr_f[v5 + 3]);
                        f22 = arr_f[v5];
                        float f23 = arr_f[v5 + 1];
                        f24 = arr_f[v5 + 2];
                        f9 = f23;
                        f19 = arr_f[v5 + 3];
                        f8 = f22;
                        f18 = f24;
                        goto label_243;
                    }
                    case 83: {
                        v5 = v4;
                        if(v == 99 || v == 0x73 || v == 67 || v == 83) {
                            f13 = f13 * 2.0f - f8;
                            f10 = f10 * 2.0f - f9;
                        }
                        path0.cubicTo(f13, f10, arr_f[v5], arr_f[v5 + 1], arr_f[v5 + 2], arr_f[v5 + 3]);
                        f22 = arr_f[v5];
                        float f25 = arr_f[v5 + 1];
                        f24 = arr_f[v5 + 2];
                        f9 = f25;
                        f19 = arr_f[v5 + 3];
                        v6 = v1;
                        d1 = d0;
                        v7 = 83;
                        f8 = f22;
                        f18 = f24;
                        goto label_243;
                    }
                    case 84: {
                        v5 = v4;
                        if(v == 81 || v == 84 || v == 0x71 || v == 0x74) {
                            f13 = f13 * 2.0f - f8;
                            f10 = f10 * 2.0f - f9;
                        }
                        path0.quadTo(f13, f10, arr_f[v5], arr_f[v5 + 1]);
                        f9 = f10;
                        f18 = arr_f[v5];
                        f19 = arr_f[v5 + 1];
                        v6 = v1;
                        d1 = d0;
                        f8 = f13;
                        goto label_242;
                    }
                    case 86: {
                        v5 = v4;
                        v6 = v1;
                        d1 = d0;
                        f18 = f13;
                        v7 = 86;
                        path0.lineTo(f18, arr_f[v5]);
                        f19 = arr_f[v5];
                        goto label_243;
                    }
                    case 97: {
                        v5 = v4;
                        float f26 = arr_f[v5 + 5] + f13;
                        float f27 = arr_f[v5 + 6] + f10;
                        float f28 = arr_f[v5];
                        float f29 = arr_f[v5 + 1];
                        float f30 = arr_f[v5 + 2];
                        if(arr_f[v5 + 3] == 0.0f) {
                            d2 = d0;
                            z = false;
                        }
                        else {
                            d2 = d0;
                            z = true;
                        }
                        d1 = d2;
                        v7 = 97;
                        v6 = v1;
                        d.a(path0, f13, f10, f26, f27, f28, f29, f30, z, Float.compare(arr_f[v5 + 4], 0.0f) != 0);
                        f18 = f13 + arr_f[v5 + 5];
                        f19 = f10 + arr_f[v5 + 6];
                        f8 = f18;
                        f9 = f19;
                        goto label_243;
                    }
                    case 99: {
                        v5 = v4;
                        path0.rCubicTo(arr_f[v5], arr_f[v5 + 1], arr_f[v5 + 2], arr_f[v5 + 3], arr_f[v5 + 4], arr_f[v5 + 5]);
                        float f31 = arr_f[v5 + 2] + f13;
                        float f32 = f10 + arr_f[v5 + 3];
                        f13 += arr_f[v5 + 4];
                        f10 += arr_f[v5 + 5];
                        f8 = f31;
                        f9 = f32;
                        break;
                    }
                    case 104: {
                        v5 = v4;
                        path0.rLineTo(arr_f[v5], 0.0f);
                        f13 += arr_f[v5];
                        break;
                    }
                    case 108: {
                        v5 = v4;
                        path0.rLineTo(arr_f[v5], arr_f[v5 + 1]);
                        f13 += arr_f[v5];
                        f10 += arr_f[v5 + 1];
                        break;
                    }
                    case 109: {
                        v5 = v4;
                        float f33 = arr_f[v5];
                        f13 += f33;
                        float f34 = arr_f[v5 + 1];
                        f10 += f34;
                        if(v5 > 0) {
                            path0.rLineTo(f33, f34);
                            break;
                        }
                        else {
                            path0.rMoveTo(f33, f34);
                            d1 = d0;
                            f18 = f13;
                            f11 = f18;
                            f19 = f10;
                            f12 = f19;
                            goto label_241;
                        }
                        goto label_212;
                    }
                    case 0x71: {
                    label_212:
                        v5 = v4;
                        path0.rQuadTo(arr_f[v5], arr_f[v5 + 1], arr_f[v5 + 2], arr_f[v5 + 3]);
                        f35 = arr_f[v5] + f13;
                        f36 = f10 + arr_f[v5 + 1];
                        f13 += arr_f[v5 + 2];
                        f37 = arr_f[v5 + 3];
                        f10 += f37;
                        f8 = f35;
                        f9 = f36;
                        break;
                    }
                    case 0x73: {
                        if(v == 99 || v == 0x73 || v == 67 || v == 83) {
                            f39 = f10 - f9;
                            f38 = f13 - f8;
                        }
                        else {
                            f38 = 0.0f;
                            f39 = 0.0f;
                        }
                        v5 = v4;
                        path0.rCubicTo(f38, f39, arr_f[v4], arr_f[v4 + 1], arr_f[v4 + 2], arr_f[v4 + 3]);
                        f35 = arr_f[v5] + f13;
                        f36 = f10 + arr_f[v4 + 1];
                        f13 += arr_f[v4 + 2];
                        f37 = arr_f[v4 + 3];
                        f10 += f37;
                        f8 = f35;
                        f9 = f36;
                        break;
                    }
                    case 0x76: {
                        v5 = v4;
                        path0.rLineTo(0.0f, arr_f[v5]);
                        f10 += arr_f[v5];
                        break;
                    }
                    default: {
                        if(v2 == 0x74) {
                            if(v == 0x71 || v == 0x74 || v == 81 || v == 84) {
                                f15 = f13 - f8;
                                f14 = f10 - f9;
                            }
                            else {
                                f14 = 0.0f;
                                f15 = 0.0f;
                            }
                            path0.rQuadTo(f15, f14, arr_f[v4], arr_f[v4 + 1]);
                            float f16 = f10 + f14;
                            float f17 = f13 + arr_f[v4];
                            f10 += arr_f[v4 + 1];
                            f9 = f16;
                            v5 = v4;
                            d1 = d0;
                            f18 = f17;
                            f8 = f15 + f13;
                            goto label_240;
                        }
                        else {
                            v5 = v4;
                            break;
                        }
                        goto label_60;
                    }
                }
                d1 = d0;
                f18 = f13;
            label_240:
                f19 = f10;
            label_241:
                v6 = v1;
            label_242:
                v7 = v2;
            label_243:
                v2 = v7;
                d0 = d1;
                v1 = v6;
                f13 = f18;
                f10 = f19;
                v = v2;
                v4 = v5 + v3;
            }
            f = f13;
            f1 = f10;
            f2 = f8;
            f3 = f9;
            f4 = f11;
            f5 = f12;
            v = d0.a;
            ++v1;
        }
    }
}

