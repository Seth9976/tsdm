package T;

import E1.C;
import R.j;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.widget.TextView;

public final class g extends C {
    public final f n;

    public g(TextView textView0) {
        super(13);
        this.n = new f(textView0);
    }

    // 去混淆评级： 低(20)
    @Override  // E1.C
    public final InputFilter[] B(InputFilter[] arr_inputFilter) {
        return j.k == null ? arr_inputFilter : this.n.B(arr_inputFilter);
    }

    @Override  // E1.C
    public final boolean R() {
        return this.n.p;
    }

    @Override  // E1.C
    public final void a0(boolean z) {
        if(j.k == null) {
            return;
        }
        this.n.a0(z);
    }

    @Override  // E1.C
    public final void b0(boolean z) {
        f f0 = this.n;
        if(j.k == null) {
            f0.p = z;
            return;
        }
        f0.b0(z);
    }

    // 去混淆评级： 低(20)
    @Override  // E1.C
    public final TransformationMethod n0(TransformationMethod transformationMethod0) {
        return j.k == null ? transformationMethod0 : this.n.n0(transformationMethod0);
    }
}

