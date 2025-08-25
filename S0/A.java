package S0;

import android.content.Context;
import android.graphics.Matrix;
import android.os.Build.VERSION;
import android.util.LongSparseArray;
import android.util.TypedValue;
import android.view.InputDevice.MotionRange;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import io.flutter.embedding.engine.renderer.j;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.PriorityQueue;

public final class a {
    public final j a;
    public final L0.a b;
    public final boolean c;
    public final HashMap d;
    public int e;
    public static final Matrix f;

    static {
        a.f = new Matrix();
    }

    public a(j j0, boolean z) {
        this.d = new HashMap();
        this.a = j0;
        if(L0.a.l == null) {
            L0.a.l = new L0.a(13);
        }
        this.b = L0.a.l;
        this.c = z;
    }

    public final void a(MotionEvent motionEvent0, int v, int v1, int v2, Matrix matrix0, ByteBuffer byteBuffer0, Context context0) {
        double f3;
        double f2;
        double f1;
        double f;
        boolean z1;
        long v7;
        float[] arr_f1;
        int v6;
        long v5;
        if(v1 != -1) {
            int v3 = 3;
            int v4 = motionEvent0.getPointerId(v);
            switch(motionEvent0.getToolType(v)) {
                case 1: {
                    v3 = 0;
                    break;
                }
                case 2: {
                    v3 = 2;
                    break;
                }
                case 3: {
                    v3 = 1;
                    break;
                }
                case 4: {
                    break;
                }
                default: {
                    v3 = 5;
                }
            }
            float[] arr_f = {motionEvent0.getX(v), motionEvent0.getY(v)};
            matrix0.mapPoints(arr_f);
            HashMap hashMap0 = this.d;
            if(v3 == 1) {
                v5 = (long)(motionEvent0.getButtonState() & 0x1F);
                if(v5 == 0L && motionEvent0.getSource() == 0x2002 && v1 == 4) {
                    hashMap0.put(v4, arr_f);
                }
            }
            else {
                v5 = v3 == 2 ? ((long)(motionEvent0.getButtonState() >> 4 & 15)) : 0L;
            }
            boolean z = hashMap0.containsKey(v4);
            if(z) {
                if(v1 == 4) {
                    v6 = 7;
                }
                else if(v1 == 5) {
                    v6 = 8;
                }
                else {
                    v6 = v1 == 0 || v1 == 6 ? 9 : -1;
                }
                if(v6 == -1) {
                    return;
                }
            }
            else {
                v6 = -1;
            }
            if(this.c) {
                this.b.getClass();
                arr_f1 = arr_f;
                v7 = E.b.incrementAndGet();
                MotionEvent motionEvent1 = MotionEvent.obtain(motionEvent0);
                z1 = z;
                ((LongSparseArray)this.b.j).put(v7, motionEvent1);
                ((PriorityQueue)this.b.k).add(v7);
            }
            else {
                z1 = z;
                arr_f1 = arr_f;
                v7 = 0L;
            }
            int v8 = motionEvent0.getActionMasked() == 8 ? 1 : 0;
            long v9 = motionEvent0.getEventTime();
            byteBuffer0.putLong(v7);
            byteBuffer0.putLong(v9 * 1000L);
            if(z1) {
                byteBuffer0.putLong(((long)v6));
                byteBuffer0.putLong(4L);
            }
            else {
                byteBuffer0.putLong(((long)v1));
                byteBuffer0.putLong(((long)v3));
            }
            byteBuffer0.putLong(((long)v8));
            byteBuffer0.putLong(((long)v4));
            byteBuffer0.putLong(0L);
            if(z1) {
                float[] arr_f2 = (float[])hashMap0.get(v4);
                byteBuffer0.putDouble(((double)arr_f2[0]));
                byteBuffer0.putDouble(((double)arr_f2[1]));
            }
            else {
                byteBuffer0.putDouble(((double)arr_f1[0]));
                byteBuffer0.putDouble(((double)arr_f1[1]));
            }
            byteBuffer0.putDouble(0.0);
            byteBuffer0.putDouble(0.0);
            byteBuffer0.putLong(v5);
            byteBuffer0.putLong(0L);
            byteBuffer0.putLong(0L);
            byteBuffer0.putDouble(((double)motionEvent0.getPressure(v)));
            if(motionEvent0.getDevice() == null) {
                f1 = 1.0;
                f = 0.0;
            }
            else {
                InputDevice.MotionRange inputDevice$MotionRange0 = motionEvent0.getDevice().getMotionRange(2);
                if(inputDevice$MotionRange0 == null) {
                    f1 = 1.0;
                    f = 0.0;
                }
                else {
                    f = (double)inputDevice$MotionRange0.getMin();
                    f1 = (double)inputDevice$MotionRange0.getMax();
                }
            }
            byteBuffer0.putDouble(f);
            byteBuffer0.putDouble(f1);
            if(v3 == 2) {
                byteBuffer0.putDouble(((double)motionEvent0.getAxisValue(24, v)));
            }
            else {
                byteBuffer0.putDouble(0.0);
            }
            byteBuffer0.putDouble(0.0);
            byteBuffer0.putDouble(((double)motionEvent0.getSize(v)));
            byteBuffer0.putDouble(((double)motionEvent0.getToolMajor(v)));
            byteBuffer0.putDouble(((double)motionEvent0.getToolMinor(v)));
            byteBuffer0.putDouble(0.0);
            byteBuffer0.putDouble(0.0);
            byteBuffer0.putDouble(((double)motionEvent0.getAxisValue(8, v)));
            if(v3 == 2) {
                byteBuffer0.putDouble(((double)motionEvent0.getAxisValue(25, v)));
            }
            else {
                byteBuffer0.putDouble(0.0);
            }
            byteBuffer0.putLong(((long)v2));
            if(v8 == 1) {
                if(context0 == null) {
                    f2 = 48.0;
                    f3 = 48.0;
                }
                else {
                    int v10 = Build.VERSION.SDK_INT;
                    f2 = (double)(v10 < 26 ? ((float)this.c(context0)) : ViewConfiguration.get(context0).getScaledHorizontalScrollFactor());
                    f3 = (double)(v10 < 26 ? ((float)this.c(context0)) : ViewConfiguration.get(context0).getScaledVerticalScrollFactor());
                }
                float f4 = motionEvent0.getAxisValue(10, v);
                float f5 = motionEvent0.getAxisValue(9, v);
                byteBuffer0.putDouble(f2 * ((double)(-f4)));
                byteBuffer0.putDouble(f3 * ((double)(-f5)));
            }
            else {
                byteBuffer0.putDouble(0.0);
                byteBuffer0.putDouble(0.0);
            }
            if(z1) {
                float[] arr_f3 = (float[])hashMap0.get(v4);
                byteBuffer0.putDouble(((double)(arr_f1[0] - arr_f3[0])));
                byteBuffer0.putDouble(((double)(arr_f1[1] - arr_f3[1])));
            }
            else {
                byteBuffer0.putDouble(0.0);
                byteBuffer0.putDouble(0.0);
            }
            byteBuffer0.putDouble(0.0);
            byteBuffer0.putDouble(0.0);
            byteBuffer0.putDouble(1.0);
            byteBuffer0.putDouble(0.0);
            byteBuffer0.putLong(0L);
            if(z1 && v6 == 9) {
                hashMap0.remove(v4);
            }
        }
    }

    public static int b(int v) {
        switch(v) {
            case 2: {
                return 5;
            }
            case 3: {
                return 0;
            }
            case 0: 
            case 5: {
                return 4;
            }
            case 1: 
            case 6: {
                return 6;
            }
            case 7: 
            case 8: {
                return 3;
            }
            default: {
                return -1;
            }
        }
    }

    public final int c(Context context0) {
        if(this.e == 0) {
            TypedValue typedValue0 = new TypedValue();
            if(!context0.getTheme().resolveAttribute(0x101004D, typedValue0, true)) {
                return 0x30;
            }
            this.e = (int)typedValue0.getDimension(context0.getResources().getDisplayMetrics());
        }
        return this.e;
    }
}

