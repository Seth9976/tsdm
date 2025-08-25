package org.apache.tika.language.detect;

import D.c;
import j..util.List.-EL;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.tika.config.ServiceLoader;

public abstract class LanguageDetector {
    private static final int BUFFER_LENGTH = 0x1000;
    private static final ServiceLoader DEFAULT_SERVICE_LOADER;
    protected boolean mixedLanguages;
    protected boolean shortText;

    static {
        LanguageDetector.DEFAULT_SERVICE_LOADER = new ServiceLoader();
    }

    public LanguageDetector() {
        this.mixedLanguages = false;
        this.shortText = false;
    }

    public void addText(CharSequence charSequence0) {
        int v = charSequence0.length();
        if(v < 0x1000) {
            char[] arr_c = charSequence0.toString().toCharArray();
            this.addText(arr_c, 0, arr_c.length);
            return;
        }
        for(int v1 = 0; v1 < v; v1 += 0x1000) {
            char[] arr_c1 = charSequence0.subSequence(v1, Math.min(v1 + 0x1000, v)).toString().toCharArray();
            this.addText(arr_c1, 0, arr_c1.length);
        }
    }

    public abstract void addText(char[] arg1, int arg2, int arg3);

    public LanguageResult detect() {
        return (LanguageResult)this.detectAll().get(0);
    }

    public LanguageResult detect(CharSequence charSequence0) {
        this.reset();
        this.addText(charSequence0);
        return this.detect();
    }

    public abstract List detectAll();

    public List detectAll(String s) {
        this.reset();
        this.addText(s);
        return this.detectAll();
    }

    public static LanguageDetector getDefaultLanguageDetector() {
        List list0 = LanguageDetector.getLanguageDetectors();
        if(list0.isEmpty()) {
            throw new IllegalStateException("No language detectors available");
        }
        return (LanguageDetector)list0.get(0);
    }

    public static List getLanguageDetectors() {
        return LanguageDetector.getLanguageDetectors(LanguageDetector.DEFAULT_SERVICE_LOADER);
    }

    public static List getLanguageDetectors(ServiceLoader serviceLoader0) {
        List list0 = serviceLoader0.loadStaticServiceProviders(LanguageDetector.class);
        List.-EL.sort(list0, new c(2));
        return list0;
    }

    public boolean hasEnoughText() [...] // Inlined contents

    public abstract boolean hasModel(String arg1);

    public boolean isMixedLanguages() {
        return this.mixedLanguages;
    }

    public boolean isShortText() {
        return this.shortText;
    }

    public abstract LanguageDetector loadModels();

    public abstract LanguageDetector loadModels(Set arg1);

    public abstract void reset();

    public LanguageDetector setMixedLanguages(boolean z) {
        this.mixedLanguages = z;
        return this;
    }

    public abstract LanguageDetector setPriors(Map arg1);

    public LanguageDetector setShortText(boolean z) {
        this.shortText = z;
        return this;
    }
}

