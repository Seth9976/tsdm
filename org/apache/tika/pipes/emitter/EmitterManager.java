package org.apache.tika.pipes.emitter;

import d2.b;
import j..util.concurrent.ConcurrentHashMap;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.tika.config.ConfigBase;

public class EmitterManager extends ConfigBase {
    private final Map emitterMap;

    private EmitterManager() {
        this.emitterMap = new ConcurrentHashMap();
    }

    public EmitterManager(List list0) {
        this.emitterMap = new ConcurrentHashMap();
        for(Object object0: list0) {
            Emitter emitter0 = (Emitter)object0;
            String s = emitter0.getName();
            if(this.emitterMap.containsKey(s)) {
                throw new IllegalArgumentException(b.j("Multiple emitters cannot support the same name: ", emitter0.getName()));
            }
            String s1 = emitter0.getName();
            this.emitterMap.put(s1, emitter0);
        }
    }

    public Emitter getEmitter() {
        if(this.emitterMap.size() == 0) {
            throw new IllegalArgumentException("emitters size must == 1 for the no arg call");
        }
        if(this.emitterMap.size() > 1) {
            throw new IllegalArgumentException("need to specify \'emitterName\' if > 1 emitters are available");
        }
        Iterator iterator0 = this.emitterMap.values().iterator();
        if(!iterator0.hasNext()) {
            throw new IllegalArgumentException("emitters size must == 0");
        }
        return iterator0.next();
    }

    public Emitter getEmitter(String s) {
        Emitter emitter0 = (Emitter)this.emitterMap.get(s);
        if(emitter0 == null) {
            throw new IllegalArgumentException("Can\'t find emitter for prefix: " + s);
        }
        return emitter0;
    }

    public Set getSupported() {
        return this.emitterMap.keySet();
    }

    public static EmitterManager load(Path path0) {
        try(InputStream inputStream0 = Files.newInputStream(path0, new OpenOption[0])) {
            return (EmitterManager)ConfigBase.buildComposite("emitters", EmitterManager.class, "emitter", Emitter.class, inputStream0);
        }
    }
}

