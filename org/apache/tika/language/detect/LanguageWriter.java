package org.apache.tika.language.detect;

import java.io.Writer;

public class LanguageWriter extends Writer {
    private final LanguageDetector detector;

    public LanguageWriter(LanguageDetector languageDetector0) {
        this.detector = languageDetector0;
        languageDetector0.reset();
    }

    @Override
    public void close() {
    }

    @Override
    public void flush() {
    }

    public LanguageDetector getDetector() {
        return this.detector;
    }

    public LanguageResult getLanguage() {
        return this.detector.detect();
    }

    public void reset() {
        this.detector.reset();
    }

    @Override
    public void write(char[] arr_c, int v, int v1) {
        this.detector.addText(arr_c, v, v1);
    }
}

