package org.apache.tika.detect;

public class TextStatistics {
    static final boolean $assertionsDisabled;
    private final int[] counts;
    private int total;

    public TextStatistics() {
        this.counts = new int[0x100];
        this.total = 0;
    }

    public void addData(byte[] arr_b, int v, int v1) {
        for(int v2 = 0; v2 < v1; ++v2) {
            int v3 = arr_b[v + v2] & 0xFF;
            ++this.counts[v3];
            ++this.total;
        }
    }

    private int count(int v, int v1) {
        int v2 = 0;
        while(v < v1) {
            v2 += this.counts[v];
            ++v;
        }
        return v2;
    }

    public int count() {
        return this.total;
    }

    public int count(int v) {
        return this.counts[v & 0xFF];
    }

    public int countControl() {
        return this.count(0, 0x20) - this.countSafeControl();
    }

    public int countEightBit() {
        return this.count(0x80, 0x100);
    }

    public int countSafeAscii() {
        return this.count(0x20, 0x80) + this.countSafeControl();
    }

    private int countSafeControl() {
        return this.count(27) + (this.count(12) + (this.count(13) + (this.count(10) + this.count(9))));
    }

    public boolean isMostlyAscii() {
        int v = this.count(0, 0x20);
        int v1 = this.count(0x20, 0x80);
        int v2 = this.countSafeControl();
        return this.total > 0 && (v - v2) * 100 < this.total * 2 && (v1 + v2) * 100 > this.total * 90;
    }

    public boolean looksLikeUTF8() {
        int v = this.count(0, 0x20);
        int v1 = this.count(0x20, 0x80);
        int v2 = this.countSafeControl();
        int[] arr_v = {this.count(0xC0, 0xE0), this.count(0xE0, 0xF0), this.count(0xF0, 0xF8)};
        int v3 = 0;
        int v4 = 0;
        while(v4 < 3) {
            int v5 = arr_v[v4];
            v1 += v5;
            ++v4;
            v3 += v5 * v4;
        }
        int v6 = this.count(0x80, 0xC0);
        return v1 > 0 && v6 <= v3 && v6 >= v3 - 3 && this.count(0xF8, 0x100) == 0 && (v - v2) * 100 < v1 * 2;
    }
}

