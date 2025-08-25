import c1.c;
import c3.a;
import j..util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentSkipListMap;
import org.chromium.net.UrlResponseInfo;
import org.chromium.net.apihelpers.RedirectHandler;
import org.chromium.net.apihelpers.RedirectHandlers;
import x0.n;
import x0.o;
import z1.i;

public final class b implements c, a, c3.b, c3.c, RedirectHandler, o {
    public final int i;

    public b(int v) {
        this.i = v;
        super();
    }

    public b(M2.o o0) {
        this.i = 0;
        super();
    }

    @Override  // c3.b
    public Object a(e3.b b0) {
        return e3.a.i;
    }

    @Override  // c3.a
    public void accept(Object object0) {
        if(this.i != 3) {
            throw (IOException)object0;
        }
        e3.b b0 = (e3.b)object0;
        throw new IllegalArgumentException("Cannot read more than 2,147,483,647 into a byte array");
    }

    @Override  // x0.o
    public Object b() {
        switch(this.i) {
            case 10: {
                return new n(true);
            }
            case 11: {
                return new TreeSet();
            }
            case 12: {
                return new LinkedHashSet();
            }
            case 13: {
                return new ArrayDeque();
            }
            case 14: {
                return new ArrayList();
            }
            case 15: {
                return new ConcurrentSkipListMap();
            }
            case 16: {
                return new ConcurrentHashMap();
            }
            case 17: {
                return new TreeMap();
            }
            default: {
                return new LinkedHashMap();
            }
        }
    }

    @Override  // c1.c
    public void c(Object object0) {
        if(object0 instanceof List) {
            if(((List)object0).size() > 1) {
                Object object1 = ((List)object0).get(0);
                i.c(object1, "null cannot be cast to non-null type kotlin.String");
                Object object2 = ((List)object0).get(1);
                i.c(object2, "null cannot be cast to non-null type kotlin.String");
                b.a.k(new d(((String)object1), ((String)object2), ((String)((List)object0).get(2))));
            }
            return;
        }
        b.a.k(new d("channel-error", "Unable to establish connection on channel: \'dev.flutter.pigeon.chat_bottom_container.FSAChatBottomContainerFlutterApi.keyboardHeight\'.", ""));
    }

    @Override  // org.chromium.net.apihelpers.RedirectHandler
    public boolean shouldFollowRedirect(UrlResponseInfo urlResponseInfo0, String s) {
        return this.i == 8 ? RedirectHandlers.b(urlResponseInfo0, s) : RedirectHandlers.a(urlResponseInfo0, s);
    }
}

