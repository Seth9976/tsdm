package c0;

import android.graphics.drawable.Drawable.Callback;
import android.graphics.drawable.Drawable;

public final class b implements Drawable.Callback {
    public final int i;
    public Object j;

    public b() {
        this.i = 1;
        super();
    }

    public b(e e0) {
        this.i = 0;
        super();
        this.j = e0;
    }

    private final void a(Drawable drawable0) {
    }

    @Override  // android.graphics.drawable.Drawable$Callback
    public final void invalidateDrawable(Drawable drawable0) {
        if(this.i != 0) {
            return;
        }
        ((e)this.j).invalidateSelf();
    }

    @Override  // android.graphics.drawable.Drawable$Callback
    public final void scheduleDrawable(Drawable drawable0, Runnable runnable0, long v) {
        if(this.i != 0) {
            Drawable.Callback drawable$Callback0 = (Drawable.Callback)this.j;
            if(drawable$Callback0 != null) {
                drawable$Callback0.scheduleDrawable(drawable0, runnable0, v);
            }
            return;
        }
        ((e)this.j).scheduleSelf(runnable0, v);
    }

    @Override  // android.graphics.drawable.Drawable$Callback
    public final void unscheduleDrawable(Drawable drawable0, Runnable runnable0) {
        if(this.i != 0) {
            Drawable.Callback drawable$Callback0 = (Drawable.Callback)this.j;
            if(drawable$Callback0 != null) {
                drawable$Callback0.unscheduleDrawable(drawable0, runnable0);
            }
            return;
        }
        ((e)this.j).unscheduleSelf(runnable0);
    }
}

