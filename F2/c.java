package f2;

import O1.b;
import e2.m;

public final class c extends b {
    public final int j;
    public final m k;

    public c(m m0, int v) {
        this.j = v;
        this.k = m0;
        super();
    }

    @Override  // O1.b
    public final void P0(String[] arr_s) {
        switch(this.j) {
            case 0: {
                if(arr_s == null) {
                    throw new IllegalArgumentException("Argument for @NotNull parameter \'result\' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$1.visitEnd must not be null");
                }
                ((d)this.k).j.d = arr_s;
                return;
            }
            case 1: {
                if(arr_s == null) {
                    throw new IllegalArgumentException("Argument for @NotNull parameter \'result\' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$2.visitEnd must not be null");
                }
                ((d)this.k).j.e = arr_s;
                return;
            }
            default: {
                if(arr_s == null) {
                    throw new IllegalArgumentException("Argument for @NotNull parameter \'result\' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor$1.visitEnd must not be null");
                }
                ((d)this.k).j.h = arr_s;
            }
        }
    }
}

