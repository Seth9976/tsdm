package w2;

import C2.x;
import Q1.p;

public final class b extends O1.b {
    public final p j;

    public b(N1.b b0, x x0) {
        if(x0 == null) {
            throw new IllegalArgumentException("Argument for @NotNull parameter \'receiverType\' of kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ExtensionReceiver.<init> must not be null");
        }
        super(x0);
        this.j = (p)b0;
    }

    @Override
    public final String toString() {
        return this.d() + ": Ext {" + this.j + "}";
    }
}

