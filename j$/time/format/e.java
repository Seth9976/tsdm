package j$.time.format;

import java.util.ArrayList;

final class e implements f {
    private final f[] a;
    private final boolean b;

    e(ArrayList arrayList0, boolean z) {
        this(((f[])arrayList0.toArray(new f[arrayList0.size()])), z);
    }

    e(f[] arr_f, boolean z) {
        this.a = arr_f;
        this.b = z;
    }

    public final e a() {
        return this.b ? new e(this.a, false) : this;
    }

    @Override  // j$.time.format.f
    public final boolean o(t t0, StringBuilder stringBuilder0) {
        int v = stringBuilder0.length();
        boolean z = this.b;
        if(z) {
            t0.g();
        }
        try {
            f[] arr_f = this.a;
            int v1 = 0;
            while(true) {
                if(v1 >= arr_f.length) {
                    goto label_19;
                }
                if(!arr_f[v1].o(t0, stringBuilder0)) {
                    stringBuilder0.setLength(v);
                    break;
                }
                ++v1;
            }
        }
        catch(Throwable throwable0) {
            if(z) {
                t0.a();
            }
            throw throwable0;
        }
        if(z) {
            t0.a();
            return true;
        label_19:
            if(z) {
                t0.a();
            }
        }
        return true;
    }

    @Override  // j$.time.format.f
    public final int q(q q0, CharSequence charSequence0, int v) {
        f[] arr_f = this.a;
        if(this.b) {
            q0.q();
            int v2 = v;
            for(int v3 = 0; v3 < arr_f.length; ++v3) {
                v2 = arr_f[v3].q(q0, charSequence0, v2);
                if(v2 < 0) {
                    q0.e(false);
                    return v;
                }
            }
            q0.e(true);
            return v2;
        }
        for(int v1 = 0; v1 < arr_f.length; ++v1) {
            v = arr_f[v1].q(q0, charSequence0, v);
            if(v < 0) {
                return v;
            }
        }
        return v;
    }

    @Override
    public final String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        f[] arr_f = this.a;
        if(arr_f != null) {
            boolean z = this.b;
            stringBuilder0.append((z ? "[" : "("));
            for(int v = 0; v < arr_f.length; ++v) {
                stringBuilder0.append(arr_f[v]);
            }
            stringBuilder0.append((z ? "]" : ")"));
        }
        return stringBuilder0.toString();
    }
}

