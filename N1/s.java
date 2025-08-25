package n1;

import java.util.Collection;
import z1.i;

public abstract class s extends r {
    public static void w(Iterable iterable0, Collection collection0) {
        i.e(iterable0, "elements");
        if(iterable0 instanceof Collection) {
            collection0.addAll(((Collection)iterable0));
            return;
        }
        for(Object object0: iterable0) {
            collection0.add(object0);
        }
    }
}

