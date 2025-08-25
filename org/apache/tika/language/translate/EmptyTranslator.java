package org.apache.tika.language.translate;

public class EmptyTranslator implements Translator {
    @Override  // org.apache.tika.language.translate.Translator
    public boolean isAvailable() {
        return true;
    }

    @Override  // org.apache.tika.language.translate.Translator
    public String translate(String s, String s1) {
        return null;
    }

    @Override  // org.apache.tika.language.translate.Translator
    public String translate(String s, String s1, String s2) {
        return null;
    }
}

