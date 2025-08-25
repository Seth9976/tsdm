package org.apache.tika.fork;

import java.io.Serializable;
import java.util.Map;
import org.apache.tika.exception.TikaException;
import org.apache.tika.parser.ParserFactory;

public class ParserFactoryFactory implements Serializable {
    private final Map args;
    private final String className;
    private static final long serialVersionUID = 0x4160BEAF377AEAB2L;

    public ParserFactoryFactory(String s, Map map0) {
        this.className = s;
        this.args = map0;
    }

    public ParserFactory build() {
        try {
            return (ParserFactory)Class.forName(this.className).getConstructor(Map.class).newInstance(this.args);
        }
        catch(ReflectiveOperationException | IllegalStateException reflectiveOperationException0) {
            throw new TikaException("Couldn\'t create factory", reflectiveOperationException0);
        }
    }
}

