package org.apache.tika.detect;

import java.io.CharArrayWriter;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.mime.MediaType;

public class MagicDetector implements Detector {
    private final boolean isRegex;
    private final boolean isStringIgnoreCase;
    private final int length;
    private final byte[] mask;
    private final int offsetRangeBegin;
    private final int offsetRangeEnd;
    private final byte[] pattern;
    private final int patternLength;
    private final MediaType type;

    public MagicDetector(MediaType mediaType0, byte[] arr_b) {
        this(mediaType0, arr_b, 0);
    }

    public MagicDetector(MediaType mediaType0, byte[] arr_b, int v) {
        this(mediaType0, arr_b, null, v, v);
    }

    public MagicDetector(MediaType mediaType0, byte[] arr_b, byte[] arr_b1, int v, int v1) {
        this(mediaType0, arr_b, arr_b1, false, v, v1);
    }

    public MagicDetector(MediaType mediaType0, byte[] arr_b, byte[] arr_b1, boolean z, int v, int v1) {
        this(mediaType0, arr_b, arr_b1, z, false, v, v1);
    }

    public MagicDetector(MediaType mediaType0, byte[] arr_b, byte[] arr_b1, boolean z, boolean z1, int v, int v1) {
        if(mediaType0 == null) {
            throw new IllegalArgumentException("Matching media type is null");
        }
        if(arr_b == null) {
            throw new IllegalArgumentException("Magic match pattern is null");
        }
        if(v < 0 || v1 < v) {
            throw new IllegalArgumentException("Invalid offset range: [" + v + "," + v1 + "]");
        }
        this.type = mediaType0;
        this.isRegex = z;
        this.isStringIgnoreCase = z1;
        int v2 = Math.max(arr_b.length, (arr_b1 == null ? 0 : arr_b1.length));
        this.patternLength = v2;
        this.length = z ? 0x2000 : v2;
        this.mask = new byte[v2];
        this.pattern = new byte[v2];
        for(int v3 = 0; v3 < this.patternLength; ++v3) {
            this.mask[v3] = arr_b1 == null || v3 >= arr_b1.length ? -1 : arr_b1[v3];
            this.pattern[v3] = v3 < arr_b.length ? ((byte)(arr_b[v3] & this.mask[v3])) : 0;
        }
        this.offsetRangeBegin = v;
        this.offsetRangeEnd = v1;
    }

    private static byte[] decodeString(String s, String s1) {
        int v = 0;
        if(s.startsWith("0x")) {
            int v1 = (s.length() - 2) / 2;
            byte[] arr_b = new byte[v1];
            while(v < v1) {
                arr_b[v] = (byte)Integer.parseInt(s.substring(v * 2 + 2, v * 2 + 4), 16);
                ++v;
            }
            return arr_b;
        }
        CharArrayWriter charArrayWriter0 = new CharArrayWriter();
        for(int v2 = 0; v2 < s.length(); ++v2) {
            if(s.charAt(v2) == 92) {
                switch(s.charAt(v2 + 1)) {
                    case 92: {
                        charArrayWriter0.write(92);
                        ++v2;
                        break;
                    }
                    case 110: {
                        charArrayWriter0.write(10);
                        ++v2;
                        break;
                    }
                    case 0x72: {
                        charArrayWriter0.write(13);
                        ++v2;
                        break;
                    }
                    case 120: {
                        charArrayWriter0.write(Integer.parseInt(s.substring(v2 + 2, v2 + 4), 16));
                        v2 += 3;
                        break;
                    }
                    default: {
                        int v3;
                        for(v3 = v2 + 1; v3 < v2 + 4 && v3 < s.length() && Character.isDigit(s.charAt(v3)); ++v3) {
                        }
                        charArrayWriter0.write(Short.decode(("0" + s.substring(v2 + 1, v3))).byteValue());
                        v2 = v3 - 1;
                    }
                }
            }
            else {
                charArrayWriter0.write(s.charAt(v2));
            }
        }
        char[] arr_c = charArrayWriter0.toCharArray();
        if("unicodeLE".equals(s1)) {
            byte[] arr_b1 = new byte[arr_c.length * 2];
            while(v < arr_c.length) {
                int v4 = arr_c[v];
                arr_b1[v * 2] = (byte)(v4 & 0xFF);
                arr_b1[v * 2 + 1] = (byte)(v4 >> 8);
                ++v;
            }
            return arr_b1;
        }
        if("unicodeBE".equals(s1)) {
            byte[] arr_b2 = new byte[arr_c.length * 2];
            while(v < arr_c.length) {
                int v5 = arr_c[v];
                arr_b2[v * 2] = (byte)(v5 >> 8);
                arr_b2[v * 2 + 1] = (byte)(v5 & 0xFF);
                ++v;
            }
            return arr_b2;
        }
        byte[] arr_b3 = new byte[arr_c.length];
        while(v < arr_c.length) {
            arr_b3[v] = (byte)arr_c[v];
            ++v;
        }
        return arr_b3;
    }

    private static byte[] decodeValue(String s, String s1) {
        int v;
        String s2;
        if(s != null && s1 != null) {
            if(s.startsWith("0x")) {
                s2 = s.substring(2);
                v = 16;
            }
            else {
                s2 = s;
                v = 8;
            }
            switch(s1) {
                case "big16": {
                    int v1 = Integer.parseInt(s2, v);
                    return new byte[]{((byte)(v1 >> 8)), ((byte)(v1 & 0xFF))};
                }
                case "big32": {
                    long v2 = Long.parseLong(s2, v);
                    return new byte[]{((byte)(((int)((v2 & 0xFFFFFFFFFF000000L) >> 24)))), ((byte)(((int)((v2 & 0xFF0000L) >> 16)))), ((byte)(((int)((v2 & 0xFF00L) >> 8)))), ((byte)(((int)(v2 & 0xFFL))))};
                }
                case "byte": {
                    return s2.getBytes(StandardCharsets.UTF_8);
                }
                case "host16": 
                case "little16": {
                    int v3 = Integer.parseInt(s2, v);
                    return new byte[]{((byte)(v3 & 0xFF)), ((byte)(v3 >> 8))};
                }
                case "host32": 
                case "little32": {
                    long v4 = Long.parseLong(s2, v);
                    return new byte[]{((byte)(((int)(v4 & 0xFFL)))), ((byte)(((int)((v4 & 0xFF00L) >> 8)))), ((byte)(((int)((v4 & 0xFF0000L) >> 16)))), ((byte)(((int)((v4 & 0xFFFFFFFFFF000000L) >> 24))))};
                }
                case "regex": {
                    return MagicDetector.decodeString(s, s1);
                }
                case "string": {
                    return MagicDetector.decodeString(s, s1);
                }
                case "stringignorecase": {
                    return MagicDetector.decodeString(s.toLowerCase(Locale.ROOT), s1);
                }
                case "unicodeBE": {
                    return MagicDetector.decodeString(s, s1);
                }
                case "unicodeLE": {
                    return MagicDetector.decodeString(s, s1);
                }
                default: {
                    return null;
                }
            }
        }
        return null;
    }

    @Override  // org.apache.tika.detect.Detector
    public MediaType detect(InputStream inputStream0, Metadata metadata0) {
        int v3;
        if(inputStream0 == null) {
            return MediaType.OCTET_STREAM;
        }
        inputStream0.mark(this.offsetRangeEnd + this.length);
        int v1 = 0;
        try {
            while(true) {
                v3 = this.offsetRangeBegin;
                if(v1 >= v3) {
                    break;
                }
                long v4 = inputStream0.skip(((long)(v3 - v1)));
                if(v4 > 0L) {
                    v1 = (int)(((long)v1) + v4);
                    continue;
                }
                if(inputStream0.read() != -1) {
                    ++v1;
                    continue;
                }
                return MediaType.OCTET_STREAM;
            }
            int v5 = this.offsetRangeEnd - v3 + this.length;
            byte[] arr_b = new byte[v5];
            int v6 = inputStream0.read(arr_b);
            if(v6 > 0) {
                v1 += v6;
            }
            while(v6 != -1 && v1 < this.offsetRangeEnd + this.length) {
                int v7 = v1 - this.offsetRangeBegin;
                v6 = inputStream0.read(arr_b, v7, v5 - v7);
                if(v6 > 0) {
                    v1 += v6;
                }
            }
            if(this.isRegex) {
                Pattern pattern0 = Pattern.compile(new String(this.pattern, StandardCharsets.UTF_8), (this.isStringIgnoreCase ? 2 : 0));
                ByteBuffer byteBuffer0 = ByteBuffer.wrap(arr_b);
                Matcher matcher0 = pattern0.matcher(StandardCharsets.ISO_8859_1.decode(byteBuffer0));
                for(int v = 0; v <= this.offsetRangeEnd - this.offsetRangeBegin; ++v) {
                    matcher0.region(v, this.length + v);
                    if(matcher0.lookingAt()) {
                        return this.type;
                    }
                }
            }
            else {
                if(v1 < this.offsetRangeBegin + this.length) {
                    return MediaType.OCTET_STREAM;
                }
                for(int v8 = 0; v8 <= this.offsetRangeEnd - this.offsetRangeBegin; ++v8) {
                    boolean z = true;
                    for(int v9 = 0; z && v9 < this.length; ++v9) {
                        int v10 = arr_b[v8 + v9] & this.mask[v9];
                        if(this.isStringIgnoreCase) {
                            v10 = Character.toLowerCase(v10);
                        }
                        z = v10 == this.pattern[v9];
                    }
                    if(z) {
                        return this.type;
                    }
                }
            }
            return MediaType.OCTET_STREAM;
        }
        finally {
            inputStream0.reset();
        }
    }

    public int getLength() {
        return this.patternLength;
    }

    public static MagicDetector parse(MediaType mediaType0, String s, String s1, String s2, String s3) {
        int v2;
        int v1;
        if(s1 == null) {
            v1 = 0;
            v2 = 0;
        }
        else {
            int v = s1.indexOf(58);
            if(v == -1) {
                v1 = Integer.parseInt(s1);
                v2 = v1;
            }
            else {
                int v3 = Integer.parseInt(s1.substring(0, v));
                v2 = Integer.parseInt(s1.substring(v + 1));
                v1 = v3;
            }
        }
        byte[] arr_b = MagicDetector.decodeValue(s2, s);
        return s3 == null ? new MagicDetector(mediaType0, arr_b, null, s.equals("regex"), s.equals("stringignorecase"), v1, v2) : new MagicDetector(mediaType0, arr_b, MagicDetector.decodeValue(s3, s), s.equals("regex"), s.equals("stringignorecase"), v1, v2);
    }

    @Override
    public String toString() {
        String s = Arrays.toString(this.pattern);
        String s1 = Arrays.toString(this.mask);
        return "Magic Detection for " + this.type + " looking for " + this.pattern.length + " bytes = " + s + " mask = " + s1;
    }
}

