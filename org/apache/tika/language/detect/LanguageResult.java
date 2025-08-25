package org.apache.tika.language.detect;

import java.util.Locale;

public class LanguageResult {
    public static final LanguageResult NULL;
    private final LanguageConfidence confidence;
    private final String language;
    private final float rawScore;

    static {
        LanguageResult.NULL = new LanguageResult("", LanguageConfidence.NONE, 0.0f);
    }

    public LanguageResult(String s, LanguageConfidence languageConfidence0, float f) {
        this.language = s;
        this.confidence = languageConfidence0;
        this.rawScore = f;
    }

    public LanguageConfidence getConfidence() {
        return this.confidence;
    }

    public String getLanguage() {
        return this.language;
    }

    public float getRawScore() {
        return this.rawScore;
    }

    public boolean isLanguage(String s) {
        String[] arr_s = s.split("\\-");
        String[] arr_s1 = this.language.split("\\-");
        int v = Math.min(arr_s.length, arr_s1.length);
        for(int v1 = 0; v1 < v; ++v1) {
            if(!arr_s[v1].equalsIgnoreCase(arr_s1[v1])) {
                return false;
            }
        }
        return true;
    }

    public boolean isReasonablyCertain() {
        return this.confidence == LanguageConfidence.HIGH;
    }

    public boolean isUnknown() {
        return this.confidence == LanguageConfidence.NONE;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s: %s (%f)", this.language, this.confidence, this.rawScore);
    }
}

