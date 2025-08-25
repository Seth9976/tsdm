package org.apache.tika.language.detect;

import org.apache.tika.sax.WriteOutContentHandler;

public class LanguageHandler extends WriteOutContentHandler {
    private final LanguageWriter writer;

    public LanguageHandler() {
        this(new LanguageWriter(LanguageDetector.getDefaultLanguageDetector().loadModels()));
    }

    public LanguageHandler(LanguageDetector languageDetector0) {
        this(new LanguageWriter(languageDetector0));
    }

    public LanguageHandler(LanguageWriter languageWriter0) {
        super(languageWriter0);
        this.writer = languageWriter0;
    }

    public LanguageDetector getDetector() {
        return this.writer.getDetector();
    }

    public LanguageResult getLanguage() {
        return this.writer.getLanguage();
    }
}

