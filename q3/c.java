package q3;

import java.security.PrivilegedAction;
import java.util.ServiceLoader;

public final class c implements PrivilegedAction {
    public final ClassLoader a;

    public c(ClassLoader classLoader0) {
        this.a = classLoader0;
    }

    @Override
    public final Object run() {
        return ServiceLoader.load(s3.c.class, this.a);
    }
}

