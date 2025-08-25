package o;

import android.util.Property;
import androidx.appcompat.widget.SwitchCompat;

public final class w0 extends Property {
    @Override  // android.util.Property
    public final Object get(Object object0) {
        return ((SwitchCompat)object0).H;
    }

    @Override  // android.util.Property
    public final void set(Object object0, Object object1) {
        ((SwitchCompat)object0).setThumbPosition(((float)(((Float)object1))));
    }
}

