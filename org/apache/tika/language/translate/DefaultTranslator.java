package org.apache.tika.language.translate;

import D.c;
import j..util.List.-EL;
import java.util.List;
import org.apache.tika.config.ServiceLoader;
import org.apache.tika.exception.TikaException;

public class DefaultTranslator implements Translator {
    private final transient ServiceLoader loader;

    public DefaultTranslator() {
        this(new ServiceLoader());
    }

    public DefaultTranslator(ServiceLoader serviceLoader0) {
        this.loader = serviceLoader0;
    }

    private static List getDefaultTranslators(ServiceLoader serviceLoader0) {
        List list0 = serviceLoader0.loadStaticServiceProviders(Translator.class);
        List.-EL.sort(list0, new c(1));
        return list0;
    }

    private static Translator getFirstAvailable(ServiceLoader serviceLoader0) {
        for(Object object0: DefaultTranslator.getDefaultTranslators(serviceLoader0)) {
            Translator translator0 = (Translator)object0;
            if(translator0.isAvailable()) {
                return translator0;
            }
            if(false) {
                break;
            }
        }
        return null;
    }

    public Translator getTranslator() {
        return DefaultTranslator.getFirstAvailable(this.loader);
    }

    public List getTranslators() {
        return DefaultTranslator.getDefaultTranslators(this.loader);
    }

    @Override  // org.apache.tika.language.translate.Translator
    public boolean isAvailable() {
        return DefaultTranslator.getFirstAvailable(this.loader) != null;
    }

    @Override  // org.apache.tika.language.translate.Translator
    public String translate(String s, String s1) {
        Translator translator0 = DefaultTranslator.getFirstAvailable(this.loader);
        if(translator0 == null) {
            throw new TikaException("No translators currently available");
        }
        return translator0.translate(s, s1);
    }

    @Override  // org.apache.tika.language.translate.Translator
    public String translate(String s, String s1, String s2) {
        Translator translator0 = DefaultTranslator.getFirstAvailable(this.loader);
        if(translator0 == null) {
            throw new TikaException("No translators currently available");
        }
        return translator0.translate(s, s1, s2);
    }
}

