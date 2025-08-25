package n1;

import java.util.Collection;
import z1.i;

public abstract class o extends n {
    public static int u(Iterable iterable0) {
        i.e(iterable0, "<this>");
        return iterable0 instanceof Collection ? ((Collection)iterable0).size() : 10;
    }
}

