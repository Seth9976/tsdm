package f2;

import O1.b;

public final class e extends b {
    public final int j;
    public final d k;

    public e(d d0, int v) {
        this.j = v;
        this.k = d0;
        super();
    }

    @Override  // O1.b
    public final void P0(String[] arr_s) {
        if(this.j != 0) {
            if(arr_s == null) {
                throw new IllegalArgumentException("Argument for @NotNull parameter \'data\' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$2.visitEnd must not be null");
            }
            this.k.j.e = arr_s;
            return;
        }
        if(arr_s == null) {
            throw new IllegalArgumentException("Argument for @NotNull parameter \'data\' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$1.visitEnd must not be null");
        }
        this.k.j.d = arr_s;
    }
}

