package androidx.lifecycle;

public enum k {
    ON_CREATE,
    ON_START,
    ON_RESUME,
    ON_PAUSE,
    ON_STOP,
    ON_DESTROY,
    ON_ANY;

    public static final i Companion;

    static {
        k.Companion = new i();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final l a() {
        switch(this) {
            case 1: 
            case 2: {
                return l.k;
            }
            case 3: 
            case 4: {
                return l.l;
            }
            case 5: {
                return l.m;
            }
            case 6: {
                return l.i;
            }
            default: {
                throw new IllegalArgumentException(this + " has no target state");
            }
        }
    }
}

