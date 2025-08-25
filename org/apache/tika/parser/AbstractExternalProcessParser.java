package org.apache.tika.parser;

import j..util.concurrent.ConcurrentHashMap;
import java.util.UUID;
import m3.o;
import org.apache.tika.mime.a;

public abstract class AbstractExternalProcessParser implements Parser {
    private static final ConcurrentHashMap PROCESS_MAP = null;
    private static final long serialVersionUID = 0x63BD4D23A8B90FCFL;

    static {
        AbstractExternalProcessParser.PROCESS_MAP = new ConcurrentHashMap();
        Runtime.getRuntime().addShutdownHook(new Thread(new o(1)));
    }

    private static void lambda$static$0() {
        a a0 = new a(1);
        AbstractExternalProcessParser.PROCESS_MAP.forEachValue(1L, a0);
    }

    public String register(Process process0) {
        String s = UUID.randomUUID().toString();
        AbstractExternalProcessParser.PROCESS_MAP.put(s, process0);
        return s;
    }

    public Process release(String s) {
        return (Process)AbstractExternalProcessParser.PROCESS_MAP.remove(s);
    }
}

