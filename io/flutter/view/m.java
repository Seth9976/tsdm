package io.flutter.view;

import android.view.View;

public final class m {
    public final View a;
    public final int b;

    public m(View view0, int v) {
        this.a = view0;
        this.b = v;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof m ? this.b == ((m)object0).b && this.a.equals(((m)object0).a) : false;
    }

    @Override
    public final int hashCode() {
        return (this.a.hashCode() + 0x1F) * 0x1F + this.b;
    }
}

