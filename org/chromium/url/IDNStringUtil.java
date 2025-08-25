package org.chromium.url;

import java.net.IDN;
import org.chromium.base.annotations.CalledByNative;

public class IDNStringUtil {
    @CalledByNative
    public static String idnToASCII(String s) {
        try {
            return IDN.toASCII(s, 2);
        }
        catch(Exception unused_ex) {
            return null;
        }
    }
}

