package j$.time.format;

final class k extends l {
    @Override  // j$.time.format.l
    protected final boolean b(char c, char c1) {
        return q.b(c, c1);
    }

    @Override  // j$.time.format.l
    protected final l d(String s, String s1, l l0) {
        return new k(s, s1, l0, 0);  // 初始化器: Lj$/time/format/l;-><init>(Ljava/lang/String;Ljava/lang/String;Lj$/time/format/l;I)V
    }

    @Override  // j$.time.format.l
    protected final boolean f(CharSequence charSequence0, int v, int v1) {
        int v2 = this.a.length();
        if(v2 > v1 - v) {
            return false;
        }
        for(int v3 = 0; v2 > 0; ++v3) {
            if(!q.b(this.a.charAt(v3), charSequence0.charAt(v))) {
                return false;
            }
            ++v;
            --v2;
        }
        return true;
    }
}

