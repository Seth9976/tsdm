package I2;

import android.view.KeyCharacterMap;

public final class p {
    public int a;

    public p() {
        this.a = 0;
    }

    public p(int v) {
        this.a = v;
    }

    public Character a(int v) {
        int v1 = (char)v;
        if((0x80000000 & v) != 0) {
            int v2 = this.a;
            if(v2 != 0) {
                this.a = KeyCharacterMap.getDeadChar(v2, v & 0x7FFFFFFF);
                return Character.valueOf(((char)v1));
            }
            this.a = v & 0x7FFFFFFF;
            return Character.valueOf(((char)v1));
        }
        int v3 = this.a;
        if(v3 != 0) {
            int v4 = KeyCharacterMap.getDeadChar(v3, v);
            if(v4 > 0) {
                v1 = (char)v4;
            }
            this.a = 0;
        }
        return Character.valueOf(((char)v1));
    }
}

