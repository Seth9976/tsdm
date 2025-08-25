package q2;

import C2.x;
import K1.k;
import N1.z;
import java.util.Arrays;
import z1.i;

public final class e extends n {
    @Override  // q2.g
    public final x a(z z0) {
        i.e(z0, "module");
        K1.i i0 = z0.g();
        i0.getClass();
        return i0.s(k.o);
    }

    @Override  // q2.g
    public final String toString() {
        Integer integer0 = (int)((Character)this.a).charValue();
        int v = ((Character)this.a).charValue();
        switch(v) {
            case 8: {
                return String.format("\\u%04X (\'%s\')", Arrays.copyOf(new Object[]{integer0, "\\b"}, 2));
            }
            case 9: {
                return String.format("\\u%04X (\'%s\')", Arrays.copyOf(new Object[]{integer0, "\\t"}, 2));
            }
            case 10: {
                return String.format("\\u%04X (\'%s\')", Arrays.copyOf(new Object[]{integer0, "\\n"}, 2));
            }
            case 12: {
                return String.format("\\u%04X (\'%s\')", Arrays.copyOf(new Object[]{integer0, "\\f"}, 2));
            }
            case 13: {
                return String.format("\\u%04X (\'%s\')", Arrays.copyOf(new Object[]{integer0, "\\r"}, 2));
            }
            default: {
                int v1 = (byte)Character.getType(((char)v));
                return v1 == 0 || v1 == 13 || (v1 == 14 || v1 == 15 || v1 == 16 || v1 == 18 || v1 == 19) ? String.format("\\u%04X (\'%s\')", Arrays.copyOf(new Object[]{integer0, "?"}, 2)) : String.format("\\u%04X (\'%s\')", Arrays.copyOf(new Object[]{integer0, String.valueOf(((char)v))}, 2));
            }
        }
    }
}

