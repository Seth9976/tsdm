package j$.time.format;

import java.text.ParsePosition;
import java.util.Set;

class l {
    protected String a;
    protected String b;
    protected char c;
    protected l d;
    protected l e;

    private l(String s, String s1, l l0) {
        this.a = s;
        this.b = s1;
        this.d = l0;
        if(s.isEmpty()) {
            this.c = '\uFFFF';
            return;
        }
        this.c = this.a.charAt(0);
    }

    l(String s, String s1, l l0, int v) {
        this(s, s1, l0);
    }

    private boolean a(String s, String s1) {
        int v;
        for(v = 0; v < s.length() && v < this.a.length() && this.b(s.charAt(v), this.a.charAt(v)); ++v) {
        }
        if(v == this.a.length()) {
            if(v < s.length()) {
                String s2 = s.substring(v);
                for(l l0 = this.d; l0 != null; l0 = l0.e) {
                    if(this.b(l0.c, s2.charAt(0))) {
                        return l0.a(s2, s1);
                    }
                }
                l l1 = this.d(s2, s1, null);
                l1.e = this.d;
                this.d = l1;
                return true;
            }
            this.b = s1;
            return true;
        }
        l l2 = this.d(this.a.substring(v), this.b, this.d);
        this.a = s.substring(0, v);
        this.d = l2;
        if(v < s.length()) {
            this.d.e = this.d(s.substring(v), s1, null);
            this.b = null;
            return true;
        }
        this.b = s1;
        return true;
    }

    protected boolean b(char c, char c1) {
        return c == c1;
    }

    public final String c(CharSequence charSequence0, ParsePosition parsePosition0) {
        int v = parsePosition0.getIndex();
        int v1 = charSequence0.length();
        if(!this.f(charSequence0, v, v1)) {
            return null;
        }
        int v2 = this.a.length() + v;
        l l0 = this.d;
        if(l0 != null && v2 != v1) {
            while(true) {
                if(this.b(l0.c, charSequence0.charAt(v2))) {
                    parsePosition0.setIndex(v2);
                    String s = l0.c(charSequence0, parsePosition0);
                    if(s == null) {
                        break;
                    }
                    return s;
                }
                l0 = l0.e;
                if(l0 == null) {
                    break;
                }
            }
        }
        parsePosition0.setIndex(v2);
        return this.b;
    }

    protected l d(String s, String s1, l l0) {
        return new l(s, s1, l0);
    }

    public static l e(Set set0, q q0) {
        l l0 = q0.j() ? new l("", null, null) : new k("", null, null);  // 初始化器: Lj$/time/format/l;-><init>(Ljava/lang/String;Ljava/lang/String;Lj$/time/format/l;)V
        for(Object object0: set0) {
            l0.a(((String)object0), ((String)object0));
        }
        return l0;
    }

    protected boolean f(CharSequence charSequence0, int v, int v1) {
        if(charSequence0 instanceof String) {
            return ((String)charSequence0).startsWith(this.a, v);
        }
        int v2 = this.a.length();
        if(v2 > v1 - v) {
            return false;
        }
        for(int v3 = 0; v2 > 0; ++v3) {
            if(!this.b(this.a.charAt(v3), charSequence0.charAt(v))) {
                return false;
            }
            ++v;
            --v2;
        }
        return true;
    }
}

