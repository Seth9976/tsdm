package o;

import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import android.view.View;

public final class i0 implements View.OnTouchListener {
    public final j0 i;

    public i0(j0 j00) {
        this.i = j00;
    }

    @Override  // android.view.View$OnTouchListener
    public final boolean onTouch(View view0, MotionEvent motionEvent0) {
        int v = motionEvent0.getAction();
        int v1 = (int)motionEvent0.getX();
        int v2 = (int)motionEvent0.getY();
        j0 j00 = this.i;
        if(v == 0 && (j00.D != null && j00.D.isShowing() && v1 >= 0 && v1 < j00.D.getWidth() && v2 >= 0 && v2 < j00.D.getHeight())) {
            j00.z.postDelayed(j00.v, 0xFAL);
            return false;
        }
        if(v == 1) {
            j00.z.removeCallbacks(j00.v);
        }
        return false;
    }
}

