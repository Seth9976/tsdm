package org.chromium.net.apihelpers;

import java.text.ParseException;
import java.util.AbstractMap.SimpleEntry;
import java.util.Map.Entry;

final class ContentTypeParametersParser {
    static class ContentTypeParametersParserException extends ParseException {
        public ContentTypeParametersParserException(String s, int v) {
            super(s, v);
        }
    }

    private static final String TOKEN_ALLOWED_SPECIAL_CHARS = "!#$%&\'*+-.^_`|~";
    private int mCurrentPosition;
    private final String mHeaderValue;

    public ContentTypeParametersParser(String s) {
        this.mHeaderValue = s;
        int v = s.indexOf(59);
        this.mCurrentPosition = v == -1 ? s.length() : v + 1;
    }

    private void advance() {
        if(!this.hasMore()) {
            throw new ContentTypeParametersParserException("End of header reached", this.mCurrentPosition);
        }
        ++this.mCurrentPosition;
    }

    private char currentChar() {
        if(!this.hasMore()) {
            throw new ContentTypeParametersParserException("End of header reached", this.mCurrentPosition);
        }
        return this.mHeaderValue.charAt(this.mCurrentPosition);
    }

    public Map.Entry getNextParameter() {
        this.optionallySkipWhitespace();
        String s = this.getNextToken();
        if(this.currentChar() != 61) {
            throw new ContentTypeParametersParserException("Invalid parameter format: expected = at " + this.mCurrentPosition + ": [" + this.mHeaderValue + "]", this.mCurrentPosition);
        }
        this.advance();
        String s1 = this.currentChar() == 34 ? this.getNextQuotedString() : this.getNextToken();
        this.optionallySkipWhitespace();
        if(this.hasMore()) {
            if(this.currentChar() != 59) {
                throw new ContentTypeParametersParserException("Invalid parameter format: expected ; at " + this.mCurrentPosition + ": [" + this.mHeaderValue + "]", this.mCurrentPosition);
            }
            this.advance();
            return new AbstractMap.SimpleEntry(s, s1);
        }
        return new AbstractMap.SimpleEntry(s, s1);
    }

    private String getNextQuotedString() {
        boolean z;
        int v = this.mCurrentPosition;
        if(this.currentChar() != 34) {
            throw new ContentTypeParametersParserException("Not a quoted string: expected \" at " + this.mCurrentPosition + ": [" + this.mHeaderValue + "]", this.mCurrentPosition);
        }
        this.advance();
        StringBuilder stringBuilder0 = new StringBuilder();
        while(true) {
            z = false;
        label_5:
            if(!this.hasMore()) {
                throw new ContentTypeParametersParserException("Unterminated quoted string at " + v + ": [" + this.mHeaderValue + "]", v);
            }
            if(!z) {
                goto label_12;
            }
            if(!ContentTypeParametersParser.isQuotedPairChar(this.currentChar())) {
                break;
            }
            stringBuilder0.append(this.currentChar());
            this.advance();
        }
        throw new ContentTypeParametersParserException("Invalid character at " + this.mCurrentPosition + ": [" + this.mHeaderValue + "]", this.mCurrentPosition);
    label_12:
        switch(this.currentChar()) {
            case 34: {
                this.advance();
                return stringBuilder0.toString();
            label_16:
                if(!ContentTypeParametersParser.isQdtextChar(this.currentChar())) {
                    throw new ContentTypeParametersParserException("Invalid character at " + this.mCurrentPosition + ": [" + this.mHeaderValue + "]", this.mCurrentPosition);
                }
                stringBuilder0.append(this.currentChar());
                this.advance();
                goto label_5;
            }
            case 92: {
                this.advance();
                z = true;
                goto label_5;
            }
            default: {
                goto label_16;
            }
        }
        throw new ContentTypeParametersParserException("Unterminated quoted string at " + v + ": [" + this.mHeaderValue + "]", v);
    }

    private String getNextToken() {
        int v = this.mCurrentPosition;
        while(this.hasMore() && ContentTypeParametersParser.isTokenCharacter(this.currentChar())) {
            this.advance();
        }
        int v1 = this.mCurrentPosition;
        if(v == v1) {
            throw new ContentTypeParametersParserException("Token not found at position " + v + ": [" + this.mHeaderValue + "]", v);
        }
        return this.mHeaderValue.substring(v, v1);
    }

    public boolean hasMore() {
        return this.mCurrentPosition < this.mHeaderValue.length();
    }

    private static boolean isAscii(char c) {
        return c >= 0 && c <= 0x7F;
    }

    private static boolean isQdtextChar(char c) {
        return c != 34 && c != 92 && ContentTypeParametersParser.isQuotedPairChar(c);
    }

    // 去混淆评级： 低(20)
    private static boolean isQuotedPairChar(char c) {
        return ContentTypeParametersParser.isWhitespace(c) || 33 <= c && c <= 0xFF && c != 0x7F;
    }

    // 去混淆评级： 低(20)
    private static boolean isTokenCharacter(char c) {
        return ContentTypeParametersParser.isAscii(c) && (Character.isLetterOrDigit(c) || "!#$%&\'*+-.^_`|~".indexOf(((int)c)) != -1);
    }

    private static boolean isWhitespace(char c) {
        return c == 9 || c == 0x20;
    }

    private void optionallySkipWhitespace() {
        while(this.hasMore() && ContentTypeParametersParser.isWhitespace(this.currentChar())) {
            this.advance();
        }
    }
}

