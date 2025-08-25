package org.apache.tika.parser;

import java.util.Map;

public abstract class ParserFactory {
    final Map args;

    public ParserFactory(Map map0) {
        this.args = map0;
    }

    public abstract Parser build();
}

