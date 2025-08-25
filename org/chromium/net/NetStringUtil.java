package org.chromium.net;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.text.Normalizer.Form;
import java.text.Normalizer;
import java.util.Locale;
import org.chromium.base.annotations.CalledByNative;

public class NetStringUtil {
    @CalledByNative
    private static String convertToUnicode(ByteBuffer byteBuffer0, String s) {
        try {
            return Charset.forName(s).newDecoder().decode(byteBuffer0).toString();
        }
        catch(Exception unused_ex) {
            return null;
        }
    }

    @CalledByNative
    private static String convertToUnicodeAndNormalize(ByteBuffer byteBuffer0, String s) {
        String s1 = NetStringUtil.convertToUnicode(byteBuffer0, s);
        return s1 == null ? null : Normalizer.normalize(s1, Normalizer.Form.NFC);
    }

    @CalledByNative
    private static String convertToUnicodeWithSubstitutions(ByteBuffer byteBuffer0, String s) {
        try {
            CharsetDecoder charsetDecoder0 = Charset.forName(s).newDecoder();
            CodingErrorAction codingErrorAction0 = CodingErrorAction.REPLACE;
            charsetDecoder0.onMalformedInput(codingErrorAction0);
            charsetDecoder0.onUnmappableCharacter(codingErrorAction0);
            charsetDecoder0.replaceWith("\uFFFD");
            return charsetDecoder0.decode(byteBuffer0).toString();
        }
        catch(Exception unused_ex) {
            return null;
        }
    }

    @CalledByNative
    private static String toUpperCase(String s) {
        try {
            return s.toUpperCase(Locale.getDefault());
        }
        catch(Exception unused_ex) {
            return null;
        }
    }
}

