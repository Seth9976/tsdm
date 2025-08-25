package org.apache.tika.sax;

public final class a implements Output {
    public final int a;
    public final SafeContentHandler b;

    public a(SafeContentHandler safeContentHandler0, int v) {
        this.a = v;
        this.b = safeContentHandler0;
        super();
    }

    @Override  // org.apache.tika.sax.SafeContentHandler$Output
    public final void write(char[] arr_c, int v, int v1) {
        if(this.a != 0) {
            this.b.lambda$new$1(arr_c, v, v1);
            return;
        }
        this.b.lambda$new$0(arr_c, v, v1);
    }
}

