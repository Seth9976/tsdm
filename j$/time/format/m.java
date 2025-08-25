package j$.time.format;

enum m implements f {
    SENSITIVE,
    INSENSITIVE,
    STRICT,
    LENIENT;

    @Override  // j$.time.format.f
    public final boolean o(t t0, StringBuilder stringBuilder0) {
        return true;
    }

    @Override  // j$.time.format.f
    public final int q(q q0, CharSequence charSequence0, int v) {
        switch(this.ordinal()) {
            case 0: {
                q0.l(true);
                return v;
            }
            case 1: {
                q0.l(false);
                return v;
            }
            case 2: {
                q0.p(true);
                return v;
            }
            case 3: {
                q0.p(false);
                return v;
            }
            default: {
                return v;
            }
        }
    }

    @Override
    public final String toString() {
        switch(this.ordinal()) {
            case 0: {
                return "ParseCaseSensitive(true)";
            }
            case 1: {
                return "ParseCaseSensitive(false)";
            }
            case 2: {
                return "ParseStrict(true)";
            }
            case 3: {
                return "ParseStrict(false)";
            }
            default: {
                throw new IllegalStateException("Unreachable");
            }
        }
    }
}

