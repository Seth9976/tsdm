package org.apache.tika.language.translate;

public interface Translator {
    boolean isAvailable();

    String translate(String arg1, String arg2);

    String translate(String arg1, String arg2, String arg3);
}

