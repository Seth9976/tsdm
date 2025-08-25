package s3;

import java.util.HashMap;
import java.util.Map;

public final class a extends InheritableThreadLocal {
    @Override
    public final Object childValue(Object object0) {
        return ((Map)object0) == null ? null : new HashMap(((Map)object0));
    }
}

