package org.apache.tika.io;

import java.io.IOException;
import java.io.InputStream;
import org.apache.tika.exception.TikaException;

public class EndianUtils {
    public static class BufferUnderrunException extends TikaException {
        private static final long serialVersionUID = 0x73FE9ADCB3502674L;

        public BufferUnderrunException() {
            super("Insufficient data left in stream for required read");
        }
    }

    private static final int LONG_SIZE = 8;

    public static int getIntBE(byte[] arr_b) {
        return EndianUtils.getIntBE(arr_b, 0);
    }

    public static int getIntBE(byte[] arr_b, int v) {
        return ((arr_b[v] & 0xFF) << 24) + ((arr_b[v + 1] & 0xFF) << 16) + ((arr_b[v + 2] & 0xFF) << 8) + (arr_b[v + 3] & 0xFF);
    }

    public static int getIntLE(byte[] arr_b) {
        return EndianUtils.getIntLE(arr_b, 0);
    }

    public static int getIntLE(byte[] arr_b, int v) {
        return ((arr_b[v + 3] & 0xFF) << 24) + ((arr_b[v + 2] & 0xFF) << 16) + ((arr_b[v + 1] & 0xFF) << 8) + (arr_b[v] & 0xFF);
    }

    public static long getLongLE(byte[] arr_b, int v) {
        int v1 = v + 7;
        long v2 = 0L;
        while(v1 >= v) {
            v2 = v2 << 8 | ((long)(arr_b[v1] & 0xFF));
            --v1;
        }
        return v2;
    }

    public static short getShortBE(byte[] arr_b) {
        return EndianUtils.getShortBE(arr_b, 0);
    }

    public static short getShortBE(byte[] arr_b, int v) {
        return (short)EndianUtils.getUShortBE(arr_b, v);
    }

    public static short getShortLE(byte[] arr_b) {
        return EndianUtils.getShortLE(arr_b, 0);
    }

    public static short getShortLE(byte[] arr_b, int v) {
        return (short)EndianUtils.getUShortLE(arr_b, v);
    }

    public static short getUByte(byte[] arr_b, int v) {
        return (short)(arr_b[v] & 0xFF);
    }

    public static long getUIntBE(byte[] arr_b) {
        return EndianUtils.getUIntBE(arr_b, 0);
    }

    public static long getUIntBE(byte[] arr_b, int v) {
        return ((long)EndianUtils.getIntBE(arr_b, v)) & 0xFFFFFFFFL;
    }

    public static long getUIntLE(byte[] arr_b) {
        return EndianUtils.getUIntLE(arr_b, 0);
    }

    public static long getUIntLE(byte[] arr_b, int v) {
        return ((long)EndianUtils.getIntLE(arr_b, v)) & 0xFFFFFFFFL;
    }

    public static int getUShortBE(byte[] arr_b) {
        return EndianUtils.getUShortBE(arr_b, 0);
    }

    public static int getUShortBE(byte[] arr_b, int v) {
        return ((arr_b[v] & 0xFF) << 8) + (arr_b[v + 1] & 0xFF);
    }

    public static int getUShortLE(byte[] arr_b) {
        return EndianUtils.getUShortLE(arr_b, 0);
    }

    public static int getUShortLE(byte[] arr_b, int v) {
        return ((arr_b[v + 1] & 0xFF) << 8) + (arr_b[v] & 0xFF);
    }

    public static int readIntBE(InputStream inputStream0) {
        int v = inputStream0.read();
        int v1 = inputStream0.read();
        int v2 = inputStream0.read();
        int v3 = inputStream0.read();
        if((v | v1 | v2 | v3) < 0) {
            throw new BufferUnderrunException();
        }
        return (v << 24) + (v1 << 16) + (v2 << 8) + v3;
    }

    public static int readIntLE(InputStream inputStream0) {
        int v = inputStream0.read();
        int v1 = inputStream0.read();
        int v2 = inputStream0.read();
        int v3 = inputStream0.read();
        if((v | v1 | v2 | v3) < 0) {
            throw new BufferUnderrunException();
        }
        return (v3 << 24) + (v2 << 16) + (v1 << 8) + v;
    }

    public static int readIntME(InputStream inputStream0) {
        int v = inputStream0.read();
        int v1 = inputStream0.read();
        int v2 = inputStream0.read();
        int v3 = inputStream0.read();
        if((v | v1 | v2 | v3) < 0) {
            throw new BufferUnderrunException();
        }
        return (v1 << 24) + (v << 16) + (v3 << 8) + v2;
    }

    public static long readLongBE(InputStream inputStream0) {
        int v = inputStream0.read();
        int v1 = inputStream0.read();
        int v2 = inputStream0.read();
        int v3 = inputStream0.read();
        int v4 = inputStream0.read();
        int v5 = inputStream0.read();
        int v6 = inputStream0.read();
        int v7 = inputStream0.read();
        if((v | v1 | v2 | v3 | v4 | v5 | v6 | v7) < 0) {
            throw new BufferUnderrunException();
        }
        return (((long)v) << 56) + (((long)v1) << 0x30) + (((long)v2) << 40) + (((long)v3) << 0x20) + (((long)v4) << 24) + ((long)(v5 << 16)) + ((long)(v6 << 8)) + ((long)v7);
    }

    public static long readLongLE(InputStream inputStream0) {
        int v = inputStream0.read();
        int v1 = inputStream0.read();
        int v2 = inputStream0.read();
        int v3 = inputStream0.read();
        int v4 = inputStream0.read();
        int v5 = inputStream0.read();
        int v6 = inputStream0.read();
        int v7 = inputStream0.read();
        if((v | v1 | v2 | v3 | v4 | v5 | v6 | v7) < 0) {
            throw new BufferUnderrunException();
        }
        return (((long)v7) << 56) + (((long)v6) << 0x30) + (((long)v5) << 40) + (((long)v4) << 0x20) + (((long)v3) << 24) + ((long)(v2 << 16)) + ((long)(v1 << 8)) + ((long)v);
    }

    public static short readShortBE(InputStream inputStream0) {
        return (short)EndianUtils.readUShortBE(inputStream0);
    }

    public static short readShortLE(InputStream inputStream0) {
        return (short)EndianUtils.readUShortLE(inputStream0);
    }

    public static long readUE7(InputStream inputStream0) {
        long v = 0L;
        for(int v1 = 0; true; ++v1) {
            int v2 = inputStream0.read();
            if(v2 < 0 || v1 >= 6) {
                break;
            }
            if((v2 & 0x80) != 0x80) {
                v = (v << 7) + ((long)v2);
                break;
            }
            v = (v << 7) + ((long)(v2 & 0x7F));
        }
        if(v2 < 0) {
            throw new IOException("Buffer underun; expected one more byte");
        }
        return v;
    }

    public static long readUIntBE(InputStream inputStream0) {
        int v = inputStream0.read();
        int v1 = inputStream0.read();
        int v2 = inputStream0.read();
        int v3 = inputStream0.read();
        if((v | v1 | v2 | v3) < 0) {
            throw new BufferUnderrunException();
        }
        return ((long)((v << 24) + (v1 << 16) + (v2 << 8) + v3)) & 0xFFFFFFFFL;
    }

    public static long readUIntLE(InputStream inputStream0) {
        int v = inputStream0.read();
        int v1 = inputStream0.read();
        int v2 = inputStream0.read();
        int v3 = inputStream0.read();
        if((v | v1 | v2 | v3) < 0) {
            throw new BufferUnderrunException();
        }
        return ((long)((v3 << 24) + (v2 << 16) + (v1 << 8) + v)) & 0xFFFFFFFFL;
    }

    public static int readUShortBE(InputStream inputStream0) {
        int v = inputStream0.read();
        int v1 = inputStream0.read();
        if((v | v1) < 0) {
            throw new BufferUnderrunException();
        }
        return (v << 8) + v1;
    }

    public static int readUShortLE(InputStream inputStream0) {
        int v = inputStream0.read();
        int v1 = inputStream0.read();
        if((v | v1) < 0) {
            throw new BufferUnderrunException();
        }
        return (v1 << 8) + v;
    }

    public static int ubyteToInt(byte b) {
        return b & 0xFF;
    }
}

