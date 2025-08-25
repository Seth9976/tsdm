package T;

import E1.C;
import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

public final class f extends C {
    public final TextView n;
    public final d o;
    public boolean p;

    public f(TextView textView0) {
        super(13);
        this.n = textView0;
        this.p = true;
        this.o = new d(textView0);
    }

    @Override  // E1.C
    public final InputFilter[] B(InputFilter[] arr_inputFilter) {
        d d0;
        if(!this.p) {
            SparseArray sparseArray0 = new SparseArray(1);
            for(int v1 = 0; v1 < arr_inputFilter.length; ++v1) {
                InputFilter inputFilter0 = arr_inputFilter[v1];
                if(inputFilter0 instanceof d) {
                    sparseArray0.put(v1, inputFilter0);
                }
            }
            if(sparseArray0.size() == 0) {
                return arr_inputFilter;
            }
            InputFilter[] arr_inputFilter1 = new InputFilter[arr_inputFilter.length - sparseArray0.size()];
            int v2 = 0;
            for(int v = 0; v < arr_inputFilter.length; ++v) {
                if(sparseArray0.indexOfKey(v) < 0) {
                    arr_inputFilter1[v2] = arr_inputFilter[v];
                    ++v2;
                }
            }
            return arr_inputFilter1;
        }
        for(int v3 = 0; true; ++v3) {
            d0 = this.o;
            if(v3 >= arr_inputFilter.length) {
                break;
            }
            if(arr_inputFilter[v3] == d0) {
                return arr_inputFilter;
            }
        }
        InputFilter[] arr_inputFilter2 = new InputFilter[arr_inputFilter.length + 1];
        System.arraycopy(arr_inputFilter, 0, arr_inputFilter2, 0, arr_inputFilter.length);
        arr_inputFilter2[arr_inputFilter.length] = d0;
        return arr_inputFilter2;
    }

    @Override  // E1.C
    public final boolean R() {
        return this.p;
    }

    @Override  // E1.C
    public final void a0(boolean z) {
        if(z) {
            TransformationMethod transformationMethod0 = this.n0(this.n.getTransformationMethod());
            this.n.setTransformationMethod(transformationMethod0);
        }
    }

    @Override  // E1.C
    public final void b0(boolean z) {
        this.p = z;
        TransformationMethod transformationMethod0 = this.n0(this.n.getTransformationMethod());
        this.n.setTransformationMethod(transformationMethod0);
        InputFilter[] arr_inputFilter = this.B(this.n.getFilters());
        this.n.setFilters(arr_inputFilter);
    }

    @Override  // E1.C
    public final TransformationMethod n0(TransformationMethod transformationMethod0) {
        if(this.p) {
            if(transformationMethod0 instanceof j) {
                return transformationMethod0;
            }
            return transformationMethod0 instanceof PasswordTransformationMethod ? transformationMethod0 : new j(transformationMethod0);
        }
        return transformationMethod0 instanceof j ? ((j)transformationMethod0).a : transformationMethod0;
    }
}

