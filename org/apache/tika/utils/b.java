package org.apache.tika.utils;

import org.xml.sax.EntityResolver;
import org.xml.sax.InputSource;

public final class b implements EntityResolver {
    @Override  // org.xml.sax.EntityResolver
    public final InputSource resolveEntity(String s, String s1) {
        return XMLReaderUtils.lambda$static$0(s, s1);
    }
}

