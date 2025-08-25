package b1;

import org.json.JSONObject;

public final class p {
    public final String a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    public p(String s, int v, int v1, int v2, int v3) {
        if((v != -1 || v1 != -1) && (v < 0 || v1 < 0)) {
            throw new IndexOutOfBoundsException("invalid selection: (" + v + ", " + v1 + ")");
        }
        if((v2 != -1 || v3 != -1) && (v2 < 0 || v2 > v3)) {
            throw new IndexOutOfBoundsException("invalid composing range: (" + v2 + ", " + v3 + ")");
        }
        if(v3 > s.length()) {
            throw new IndexOutOfBoundsException("invalid composing start: " + v2);
        }
        if(v > s.length()) {
            throw new IndexOutOfBoundsException("invalid selection start: " + v);
        }
        if(v1 > s.length()) {
            throw new IndexOutOfBoundsException("invalid selection end: " + v1);
        }
        this.a = s;
        this.b = v;
        this.c = v1;
        this.d = v2;
        this.e = v3;
    }

    public static p a(JSONObject jSONObject0) {
        return new p(jSONObject0.getString("text"), jSONObject0.getInt("selectionBase"), jSONObject0.getInt("selectionExtent"), jSONObject0.getInt("composingBase"), jSONObject0.getInt("composingExtent"));
    }
}

