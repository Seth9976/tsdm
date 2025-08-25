package y;

import android.content.res.Resources.Theme;
import android.content.res.Resources;
import j..util.Objects;

public final class j {
    public final Resources a;
    public final Resources.Theme b;

    public j(Resources resources0, Resources.Theme resources$Theme0) {
        this.a = resources0;
        this.b = resources$Theme0;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return j.class == class0 && this.a.equals(((j)object0).a) && Objects.equals(this.b, ((j)object0).b);
        }
        return false;
    }

    @Override
    public final int hashCode() {
        return Objects.hash(new Object[]{this.a, this.b});
    }
}

