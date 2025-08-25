package R;

import E1.C;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import java.lang.reflect.Array;
import java.util.ArrayList;

public final class w extends SpannableStringBuilder {
    public final Class i;
    public final ArrayList j;

    public w(Class class0, w w0, int v, int v1) {
        super(w0, v, v1);
        this.j = new ArrayList();
        C.m(class0, "watcherClass cannot be null");
        this.i = class0;
    }

    public w(Class class0, CharSequence charSequence0) {
        super(charSequence0);
        this.j = new ArrayList();
        C.m(class0, "watcherClass cannot be null");
        this.i = class0;
    }

    public final void a() {
        for(int v = 0; true; ++v) {
            ArrayList arrayList0 = this.j;
            if(v >= arrayList0.size()) {
                break;
            }
            ((v)arrayList0.get(v)).j.incrementAndGet();
        }
    }

    @Override  // android.text.SpannableStringBuilder
    public final Editable append(char c) {
        super.append(c);
        return this;
    }

    @Override  // android.text.SpannableStringBuilder
    public final Editable append(CharSequence charSequence0) {
        super.append(charSequence0);
        return this;
    }

    @Override  // android.text.SpannableStringBuilder
    public final Editable append(CharSequence charSequence0, int v, int v1) {
        super.append(charSequence0, v, v1);
        return this;
    }

    @Override  // android.text.SpannableStringBuilder
    public final SpannableStringBuilder append(char c) {
        super.append(c);
        return this;
    }

    @Override  // android.text.SpannableStringBuilder
    public final SpannableStringBuilder append(CharSequence charSequence0) {
        super.append(charSequence0);
        return this;
    }

    @Override  // android.text.SpannableStringBuilder
    public final SpannableStringBuilder append(CharSequence charSequence0, int v, int v1) {
        super.append(charSequence0, v, v1);
        return this;
    }

    @Override  // android.text.SpannableStringBuilder
    public final SpannableStringBuilder append(CharSequence charSequence0, Object object0, int v) {
        super.append(charSequence0, object0, v);
        return this;
    }

    @Override  // android.text.SpannableStringBuilder
    public final Appendable append(char c) {
        super.append(c);
        return this;
    }

    @Override  // android.text.SpannableStringBuilder
    public final Appendable append(CharSequence charSequence0) {
        super.append(charSequence0);
        return this;
    }

    @Override  // android.text.SpannableStringBuilder
    public final Appendable append(CharSequence charSequence0, int v, int v1) {
        super.append(charSequence0, v, v1);
        return this;
    }

    public final void b() {
        this.e();
        for(int v = 0; true; ++v) {
            ArrayList arrayList0 = this.j;
            if(v >= arrayList0.size()) {
                break;
            }
            ((v)arrayList0.get(v)).onTextChanged(this, 0, this.length(), this.length());
        }
    }

    public final v c(Object object0) {
        for(int v = 0; true; ++v) {
            ArrayList arrayList0 = this.j;
            if(v >= arrayList0.size()) {
                break;
            }
            v v1 = (v)arrayList0.get(v);
            if(v1.i == object0) {
                return v1;
            }
        }
        return null;
    }

    public final boolean d(Object object0) {
        if(object0 != null) {
            Class class0 = object0.getClass();
            return this.i == class0;
        }
        return false;
    }

    @Override  // android.text.SpannableStringBuilder
    public final Editable delete(int v, int v1) {
        super.delete(v, v1);
        return this;
    }

    @Override  // android.text.SpannableStringBuilder
    public final SpannableStringBuilder delete(int v, int v1) {
        super.delete(v, v1);
        return this;
    }

    public final void e() {
        for(int v = 0; true; ++v) {
            ArrayList arrayList0 = this.j;
            if(v >= arrayList0.size()) {
                break;
            }
            ((v)arrayList0.get(v)).j.decrementAndGet();
        }
    }

    @Override  // android.text.SpannableStringBuilder
    public final int getSpanEnd(Object object0) {
        if(this.d(object0)) {
            v v0 = this.c(object0);
            if(v0 != null) {
                object0 = v0;
            }
        }
        return super.getSpanEnd(object0);
    }

    @Override  // android.text.SpannableStringBuilder
    public final int getSpanFlags(Object object0) {
        if(this.d(object0)) {
            v v0 = this.c(object0);
            if(v0 != null) {
                object0 = v0;
            }
        }
        return super.getSpanFlags(object0);
    }

    @Override  // android.text.SpannableStringBuilder
    public final int getSpanStart(Object object0) {
        if(this.d(object0)) {
            v v0 = this.c(object0);
            if(v0 != null) {
                object0 = v0;
            }
        }
        return super.getSpanStart(object0);
    }

    @Override  // android.text.SpannableStringBuilder
    public final Object[] getSpans(int v, int v1, Class class0) {
        if(this.i == class0) {
            v[] arr_v = (v[])super.getSpans(v, v1, v.class);
            Object[] arr_object = (Object[])Array.newInstance(class0, arr_v.length);
            for(int v2 = 0; v2 < arr_v.length; ++v2) {
                arr_object[v2] = arr_v[v2].i;
            }
            return arr_object;
        }
        return super.getSpans(v, v1, class0);
    }

    @Override  // android.text.SpannableStringBuilder
    public final Editable insert(int v, CharSequence charSequence0) {
        super.insert(v, charSequence0);
        return this;
    }

    @Override  // android.text.SpannableStringBuilder
    public final Editable insert(int v, CharSequence charSequence0, int v1, int v2) {
        super.insert(v, charSequence0, v1, v2);
        return this;
    }

    @Override  // android.text.SpannableStringBuilder
    public final SpannableStringBuilder insert(int v, CharSequence charSequence0) {
        super.insert(v, charSequence0);
        return this;
    }

    @Override  // android.text.SpannableStringBuilder
    public final SpannableStringBuilder insert(int v, CharSequence charSequence0, int v1, int v2) {
        super.insert(v, charSequence0, v1, v2);
        return this;
    }

    @Override  // android.text.SpannableStringBuilder
    public final int nextSpanTransition(int v, int v1, Class class0) {
        if(class0 == null || this.i == class0) {
            class0 = v.class;
        }
        return super.nextSpanTransition(v, v1, class0);
    }

    @Override  // android.text.SpannableStringBuilder
    public final void removeSpan(Object object0) {
        v v0;
        if(this.d(object0)) {
            v0 = this.c(object0);
            if(v0 != null) {
                object0 = v0;
            }
        }
        else {
            v0 = null;
        }
        super.removeSpan(object0);
        if(v0 != null) {
            this.j.remove(v0);
        }
    }

    @Override  // android.text.SpannableStringBuilder
    public final Editable replace(int v, int v1, CharSequence charSequence0) {
        this.replace(v, v1, charSequence0);
        return this;
    }

    @Override  // android.text.SpannableStringBuilder
    public final Editable replace(int v, int v1, CharSequence charSequence0, int v2, int v3) {
        this.replace(v, v1, charSequence0, v2, v3);
        return this;
    }

    @Override  // android.text.SpannableStringBuilder
    public final SpannableStringBuilder replace(int v, int v1, CharSequence charSequence0) {
        this.a();
        super.replace(v, v1, charSequence0);
        this.e();
        return this;
    }

    @Override  // android.text.SpannableStringBuilder
    public final SpannableStringBuilder replace(int v, int v1, CharSequence charSequence0, int v2, int v3) {
        this.a();
        super.replace(v, v1, charSequence0, v2, v3);
        this.e();
        return this;
    }

    @Override  // android.text.SpannableStringBuilder
    public final void setSpan(Object object0, int v, int v1, int v2) {
        if(this.d(object0)) {
            v v3 = new v(object0);
            this.j.add(v3);
            object0 = v3;
        }
        super.setSpan(object0, v, v1, v2);
    }

    @Override  // android.text.SpannableStringBuilder
    public final CharSequence subSequence(int v, int v1) {
        return new w(this.i, this, v, v1);
    }
}

