package X;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.os.Build.VERSION;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Map.Entry;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import jeb.synthetic.TWR;
import z2.d;

public abstract class e {
    public static final d a;
    public static final byte[] b;
    public static final byte[] c;
    public static final byte[] d;
    public static final byte[] e;
    public static final byte[] f;
    public static final byte[] g;
    public static final byte[] h;
    public static final byte[] i;
    public static final byte[] j;

    static {
        e.a = new d(22);
        e.b = new byte[]{0x70, 0x72, 0x6F, 0};
        e.c = new byte[]{0x70, 0x72, 109, 0};
        e.d = new byte[]{0x30, 49, 53, 0};
        e.e = new byte[]{0x30, 49, 0x30, 0};
        e.f = new byte[]{0x30, 0x30, 57, 0};
        e.g = new byte[]{0x30, 0x30, 53, 0};
        e.h = new byte[]{0x30, 0x30, 49, 0};
        e.i = new byte[]{0x30, 0x30, 49, 0};
        e.j = new byte[]{0x30, 0x30, 50, 0};
    }

    public static byte[] a(byte[] arr_b) {
        Deflater deflater0 = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        try(DeflaterOutputStream deflaterOutputStream0 = new DeflaterOutputStream(byteArrayOutputStream0, deflater0)) {
            deflaterOutputStream0.write(arr_b);
        }
        finally {
            deflater0.end();
        }
        return byteArrayOutputStream0.toByteArray();
    }

    public static byte[] b(b[] arr_b, byte[] arr_b1) {
        int v = 0;
        int v2 = 0;
        for(int v1 = 0; v1 < arr_b.length; ++v1) {
            b b0 = arr_b[v1];
            byte[] arr_b2 = e.d(b0.a, b0.b, arr_b1).getBytes(StandardCharsets.UTF_8);
            v2 += (b0.g * 2 + 7 & -8) / 8 + (b0.e * 2 + (arr_b2.length + 16) + b0.f);
        }
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream(v2);
        if(Arrays.equals(arr_b1, e.f)) {
            while(v < arr_b.length) {
                b b1 = arr_b[v];
                e.q(byteArrayOutputStream0, b1, e.d(b1.a, b1.b, arr_b1));
                e.p(byteArrayOutputStream0, b1);
                ++v;
            }
        }
        else {
            for(int v3 = 0; v3 < arr_b.length; ++v3) {
                b b2 = arr_b[v3];
                e.q(byteArrayOutputStream0, b2, e.d(b2.a, b2.b, arr_b1));
            }
            while(v < arr_b.length) {
                e.p(byteArrayOutputStream0, arr_b[v]);
                ++v;
            }
        }
        if(byteArrayOutputStream0.size() != v2) {
            throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream0.size() + " expected=" + v2);
        }
        return byteArrayOutputStream0.toByteArray();
    }

    public static boolean c(File file0) {
        if(file0.isDirectory()) {
            File[] arr_file = file0.listFiles();
            if(arr_file == null) {
                return false;
            }
            boolean z = true;
            for(int v = 0; v < arr_file.length; ++v) {
                z = e.c(arr_file[v]) && z;
            }
            return z;
        }
        file0.delete();
        return true;
    }

    public static String d(String s, String s1, byte[] arr_b) {
        byte[] arr_b1 = e.h;
        boolean z = Arrays.equals(arr_b, arr_b1);
        byte[] arr_b2 = e.g;
        String s2 = "!";
        String s3 = !z && !Arrays.equals(arr_b, arr_b2) ? "!" : ":";
        if(s.length() <= 0) {
            if("!".equals(s3)) {
                return s1.replace(":", "!");
            }
            return ":".equals(s3) ? s1.replace("!", ":") : s1;
        }
        if(s1.equals("classes.dex")) {
            return s;
        }
        if(!s1.contains("!") && !s1.contains(":")) {
            if(!s1.endsWith(".apk")) {
                StringBuilder stringBuilder0 = new StringBuilder();
                stringBuilder0.append(s);
                if(Arrays.equals(arr_b, arr_b1) || Arrays.equals(arr_b, arr_b2)) {
                    s2 = ":";
                }
                return d2.b.f(stringBuilder0, s2, s1);
            }
            return s1;
        }
        if("!".equals(s3)) {
            return s1.replace(":", "!");
        }
        return ":".equals(s3) ? s1.replace("!", ":") : s1;
    }

    public static void e(PackageInfo packageInfo0, File file0) {
        File file1 = new File(file0, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
        try(DataOutputStream dataOutputStream0 = new DataOutputStream(new FileOutputStream(file1))) {
            dataOutputStream0.writeLong(packageInfo0.lastUpdateTime);
        }
        catch(IOException unused_ex) {
        }
    }

    public static byte[] f(InputStream inputStream0, int v) {
        byte[] arr_b = new byte[v];
        for(int v1 = 0; v1 < v; v1 += v2) {
            int v2 = inputStream0.read(arr_b, v1, v - v1);
            if(v2 < 0) {
                throw new IllegalStateException("Not enough bytes to read: " + v);
            }
        }
        return arr_b;
    }

    public static int[] g(ByteArrayInputStream byteArrayInputStream0, int v) {
        int[] arr_v = new int[v];
        int v2 = 0;
        for(int v1 = 0; v1 < v; ++v1) {
            v2 += (int)e.m(byteArrayInputStream0, 2);
            arr_v[v1] = v2;
        }
        return arr_v;
    }

    public static byte[] h(FileInputStream fileInputStream0, int v, int v1) {
        int v3;
        Inflater inflater0 = new Inflater();
        try {
            byte[] arr_b = new byte[v1];
            byte[] arr_b1 = new byte[0x800];
            v3 = 0;
            int v4 = 0;
            while(!inflater0.finished() && !inflater0.needsDictionary() && v3 < v) {
                int v5 = fileInputStream0.read(arr_b1);
                if(v5 < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + v + " bytes");
                }
                inflater0.setInput(arr_b1, 0, v5);
                try {
                    v4 += inflater0.inflate(arr_b, v4, v1 - v4);
                    v3 += v5;
                }
                catch(DataFormatException dataFormatException0) {
                    throw new IllegalStateException(dataFormatException0.getMessage());
                }
            }
            if(v3 == v) {
                if(!inflater0.finished()) {
                    throw new IllegalStateException("Inflater did not finish");
                }
                return arr_b;
            }
        }
        finally {
            inflater0.end();
        }
        throw new IllegalStateException("Didn\'t read enough bytes during decompression. expected=" + v + " actual=" + v3);
    }

    public static b[] i(FileInputStream fileInputStream0, byte[] arr_b, byte[] arr_b1, b[] arr_b2) {
        byte[] arr_b3 = e.i;
        if(Arrays.equals(arr_b, arr_b3)) {
            if(Arrays.equals(e.d, arr_b1)) {
                throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            }
            if(!Arrays.equals(arr_b, arr_b3)) {
                throw new IllegalStateException("Unsupported meta version");
            }
            int v = (int)e.m(fileInputStream0, 1);
            long v1 = e.m(fileInputStream0, 4);
            byte[] arr_b4 = e.h(fileInputStream0, ((int)e.m(fileInputStream0, 4)), ((int)v1));
            if(fileInputStream0.read() <= 0) {
                try(ByteArrayInputStream byteArrayInputStream0 = new ByteArrayInputStream(arr_b4)) {
                    return e.j(byteArrayInputStream0, v, arr_b2);
                }
            }
            throw new IllegalStateException("Content found after the end of file");
        }
        if(!Arrays.equals(arr_b, e.j)) {
            throw new IllegalStateException("Unsupported meta version");
        }
        int v2 = (int)e.m(fileInputStream0, 2);
        long v3 = e.m(fileInputStream0, 4);
        byte[] arr_b5 = e.h(fileInputStream0, ((int)e.m(fileInputStream0, 4)), ((int)v3));
        if(fileInputStream0.read() <= 0) {
            try(ByteArrayInputStream byteArrayInputStream1 = new ByteArrayInputStream(arr_b5)) {
                return e.k(byteArrayInputStream1, arr_b1, v2, arr_b2);
            }
        }
        throw new IllegalStateException("Content found after the end of file");
    }

    public static b[] j(ByteArrayInputStream byteArrayInputStream0, int v, b[] arr_b) {
        if(byteArrayInputStream0.available() == 0) {
            return new b[0];
        }
        if(v != arr_b.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        String[] arr_s = new String[v];
        int[] arr_v = new int[v];
        for(int v2 = 0; v2 < v; ++v2) {
            int v3 = (int)e.m(byteArrayInputStream0, 2);
            arr_v[v2] = (int)e.m(byteArrayInputStream0, 2);
            arr_s[v2] = new String(e.f(byteArrayInputStream0, v3), StandardCharsets.UTF_8);
        }
        for(int v1 = 0; v1 < v; ++v1) {
            b b0 = arr_b[v1];
            if(!b0.b.equals(arr_s[v1])) {
                throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
            }
            int v4 = arr_v[v1];
            b0.e = v4;
            b0.h = e.g(byteArrayInputStream0, v4);
        }
        return arr_b;
    }

    public static b[] k(ByteArrayInputStream byteArrayInputStream0, byte[] arr_b, int v, b[] arr_b1) {
        if(byteArrayInputStream0.available() == 0) {
            return new b[0];
        }
        if(v != arr_b1.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        for(int v1 = 0; v1 < v; ++v1) {
            e.m(byteArrayInputStream0, 2);
            String s = new String(e.f(byteArrayInputStream0, ((int)e.m(byteArrayInputStream0, 2))), StandardCharsets.UTF_8);
            long v2 = e.m(byteArrayInputStream0, 4);
            int v3 = (int)e.m(byteArrayInputStream0, 2);
            b b0 = null;
            if(arr_b1.length > 0) {
                int v4 = s.indexOf("!") >= 0 ? s.indexOf("!") : s.indexOf(":");
                String s1 = v4 <= 0 ? s : s.substring(v4 + 1);
                for(int v5 = 0; v5 < arr_b1.length; ++v5) {
                    if(arr_b1[v5].b.equals(s1)) {
                        b0 = arr_b1[v5];
                        break;
                    }
                }
            }
            if(b0 == null) {
                throw new IllegalStateException("Missing profile key: " + s);
            }
            b0.d = v2;
            int[] arr_v = e.g(byteArrayInputStream0, v3);
            if(Arrays.equals(arr_b, e.h)) {
                b0.e = v3;
                b0.h = arr_v;
            }
        }
        return arr_b1;
    }

    public static b[] l(FileInputStream fileInputStream0, byte[] arr_b, String s) {
        if(!Arrays.equals(arr_b, e.e)) {
            throw new IllegalStateException("Unsupported version");
        }
        int v = (int)e.m(fileInputStream0, 1);
        long v1 = e.m(fileInputStream0, 4);
        byte[] arr_b1 = e.h(fileInputStream0, ((int)e.m(fileInputStream0, 4)), ((int)v1));
        if(fileInputStream0.read() <= 0) {
            try(ByteArrayInputStream byteArrayInputStream0 = new ByteArrayInputStream(arr_b1)) {
                return e.n(byteArrayInputStream0, s, v);
            }
        }
        throw new IllegalStateException("Content found after the end of file");
    }

    public static long m(InputStream inputStream0, int v) {
        byte[] arr_b = e.f(inputStream0, v);
        long v1 = 0L;
        for(int v2 = 0; v2 < v; ++v2) {
            v1 += ((long)(arr_b[v2] & 0xFF)) << v2 * 8;
        }
        return v1;
    }

    public static b[] n(ByteArrayInputStream byteArrayInputStream0, String s, int v) {
        TreeMap treeMap1;
        if(byteArrayInputStream0.available() == 0) {
            return new b[0];
        }
        b[] arr_b = new b[v];
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = (int)e.m(byteArrayInputStream0, 2);
            int v3 = (int)e.m(byteArrayInputStream0, 2);
            long v4 = e.m(byteArrayInputStream0, 4);
            long v5 = e.m(byteArrayInputStream0, 4);
            long v6 = e.m(byteArrayInputStream0, 4);
            String s1 = new String(e.f(byteArrayInputStream0, v2), StandardCharsets.UTF_8);
            TreeMap treeMap0 = new TreeMap();
            arr_b[v1] = new b(s, s1, v5, v3, ((int)v4), ((int)v6), new int[v3], treeMap0);
        }
        for(int v7 = 0; v7 < v; ++v7) {
            b b0 = arr_b[v7];
            int v8 = byteArrayInputStream0.available() - b0.f;
            int v9 = 0;
            while(true) {
                int v10 = byteArrayInputStream0.available();
                treeMap1 = b0.i;
                if(v10 <= v8) {
                    break;
                }
                v9 += (int)e.m(byteArrayInputStream0, 2);
                treeMap1.put(v9, 1);
                for(int v11 = (int)e.m(byteArrayInputStream0, 2); v11 > 0; --v11) {
                    e.m(byteArrayInputStream0, 2);
                    int v12 = (int)e.m(byteArrayInputStream0, 1);
                    if(v12 != 6 && v12 != 7) {
                        while(v12 > 0) {
                            e.m(byteArrayInputStream0, 1);
                            for(int v13 = (int)e.m(byteArrayInputStream0, 1); v13 > 0; --v13) {
                                e.m(byteArrayInputStream0, 2);
                            }
                            --v12;
                        }
                    }
                }
            }
            if(byteArrayInputStream0.available() != v8) {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
            b0.h = e.g(byteArrayInputStream0, b0.e);
            int v14 = b0.g;
            BitSet bitSet0 = BitSet.valueOf(e.f(byteArrayInputStream0, (v14 * 2 + 7 & -8) / 8));
            for(int v15 = 0; v15 < v14; ++v15) {
                int v16 = bitSet0.get(v15) ? 2 : 0;
                if(bitSet0.get(v15 + v14)) {
                    v16 |= 4;
                }
                if(v16 != 0) {
                    Integer integer0 = (Integer)treeMap1.get(v15);
                    if(integer0 == null) {
                        integer0 = 0;
                    }
                    treeMap1.put(v15, ((int)(v16 | ((int)integer0))));
                }
            }
        }
        return arr_b;
    }

    public static boolean o(ByteArrayOutputStream byteArrayOutputStream0, byte[] arr_b, b[] arr_b1) {
        int v14;
        ArrayList arrayList3;
        long v13;
        k k2;
        ArrayList arrayList2;
        byte[] arr_b7;
        byte[] arr_b6;
        k k1;
        k k0;
        ArrayList arrayList1;
        ArrayList arrayList0;
        byte[] arr_b2 = e.d;
        if(Arrays.equals(arr_b, arr_b2)) {
            arrayList0 = new ArrayList(3);
            arrayList1 = new ArrayList(3);
            try(ByteArrayOutputStream byteArrayOutputStream1 = new ByteArrayOutputStream()) {
                e.v(byteArrayOutputStream1, arr_b1.length);
                int v1 = 2;
                for(int v = 0; true; ++v) {
                    if(v >= arr_b1.length) {
                        break;
                    }
                    b b0 = arr_b1[v];
                    e.u(byteArrayOutputStream1, b0.c, 4);
                    e.u(byteArrayOutputStream1, b0.d, 4);
                    e.u(byteArrayOutputStream1, ((long)b0.g), 4);
                    String s = e.d(b0.a, b0.b, arr_b2);
                    Charset charset0 = StandardCharsets.UTF_8;
                    byte[] arr_b3 = s.getBytes(charset0);
                    e.v(byteArrayOutputStream1, arr_b3.length);
                    v1 = v1 + 14 + arr_b3.length;
                    byteArrayOutputStream1.write(s.getBytes(charset0));
                }
                byte[] arr_b4 = byteArrayOutputStream1.toByteArray();
                if(v1 != arr_b4.length) {
                    throw new IllegalStateException("Expected size " + v1 + ", does not match actual size " + arr_b4.length);
                }
                k0 = new k(1, arr_b4, false);
            }
            arrayList0.add(k0);
            try(ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream()) {
                int v3 = 0;
                for(int v2 = 0; true; ++v2) {
                    if(v2 >= arr_b1.length) {
                        break;
                    }
                    b b1 = arr_b1[v2];
                    e.v(byteArrayOutputStream2, v2);
                    e.v(byteArrayOutputStream2, b1.e);
                    v3 = v3 + 4 + b1.e * 2;
                    int[] arr_v = b1.h;
                    int v4 = 0;
                    for(int v5 = 0; true; v5 = v6) {
                        if(v4 >= arr_v.length) {
                            break;
                        }
                        int v6 = arr_v[v4];
                        e.v(byteArrayOutputStream2, v6 - v5);
                        ++v4;
                    }
                }
                byte[] arr_b5 = byteArrayOutputStream2.toByteArray();
                if(v3 != arr_b5.length) {
                    throw new IllegalStateException("Expected size " + v3 + ", does not match actual size " + arr_b5.length);
                }
                k1 = new k(3, arr_b5, true);
            }
            arrayList0.add(k1);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int v8 = 0;
            try {
                for(int v7 = 0; v7 < arr_b1.length; ++v7) {
                    b b2 = arr_b1[v7];
                    int v9 = 0;
                    for(Object object0: b2.i.entrySet()) {
                        v9 |= (int)(((Integer)((Map.Entry)object0).getValue()));
                    }
                    ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                    try {
                        e.r(byteArrayOutputStream4, v9, b2);
                        arr_b6 = byteArrayOutputStream4.toByteArray();
                    }
                    catch(Throwable throwable3) {
                        TWR.safeClose$NT(byteArrayOutputStream4, throwable3);
                        throw throwable3;
                    }
                    byteArrayOutputStream4.close();
                    ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                    try {
                        e.s(byteArrayOutputStream5, b2);
                        arr_b7 = byteArrayOutputStream5.toByteArray();
                    }
                    catch(Throwable throwable4) {
                        TWR.safeClose$NT(byteArrayOutputStream5, throwable4);
                        throw throwable4;
                    }
                    byteArrayOutputStream5.close();
                    e.v(byteArrayOutputStream3, v7);
                    int v10 = arr_b6.length + 2 + arr_b7.length;
                    e.u(byteArrayOutputStream3, ((long)v10), 4);
                    e.v(byteArrayOutputStream3, v9);
                    byteArrayOutputStream3.write(arr_b6);
                    byteArrayOutputStream3.write(arr_b7);
                    v8 = v8 + 6 + v10;
                }
                arrayList2 = arrayList1;
                byte[] arr_b8 = byteArrayOutputStream3.toByteArray();
                if(v8 != arr_b8.length) {
                    throw new IllegalStateException("Expected size " + v8 + ", does not match actual size " + arr_b8.length);
                }
                k2 = new k(4, arr_b8, true);
            }
            catch(Throwable throwable2) {
                TWR.safeClose$NT(byteArrayOutputStream3, throwable2);
                throw throwable2;
            }
            byteArrayOutputStream3.close();
            arrayList0.add(k2);
            long v11 = 12L + ((long)(arrayList0.size() * 16));
            e.u(byteArrayOutputStream0, ((long)arrayList0.size()), 4);
            int v12 = 0;
            while(v12 < arrayList0.size()) {
                k k3 = (k)arrayList0.get(v12);
                switch(k3.a) {
                    case 1: {
                        v13 = 0L;
                        break;
                    }
                    case 2: {
                        v13 = 1L;
                        break;
                    }
                    case 3: {
                        v13 = 2L;
                        break;
                    }
                    case 4: {
                        v13 = 3L;
                        break;
                    }
                    case 5: {
                        v13 = 4L;
                        break;
                    }
                    default: {
                        throw null;
                    }
                }
                e.u(byteArrayOutputStream0, v13, 4);
                e.u(byteArrayOutputStream0, v11, 4);
                byte[] arr_b9 = k3.b;
                if(k3.c) {
                    byte[] arr_b10 = e.a(arr_b9);
                    arrayList3 = arrayList2;
                    arrayList3.add(arr_b10);
                    e.u(byteArrayOutputStream0, ((long)arr_b10.length), 4);
                    e.u(byteArrayOutputStream0, ((long)arr_b9.length), 4);
                    v14 = arr_b10.length;
                }
                else {
                    arrayList3 = arrayList2;
                    arrayList3.add(arr_b9);
                    e.u(byteArrayOutputStream0, ((long)arr_b9.length), 4);
                    e.u(byteArrayOutputStream0, 0L, 4);
                    v14 = arr_b9.length;
                }
                v11 += (long)v14;
                ++v12;
                arrayList2 = arrayList3;
            }
            for(int v15 = 0; v15 < arrayList2.size(); ++v15) {
                byteArrayOutputStream0.write(((byte[])arrayList2.get(v15)));
            }
            return true;
        }
        byte[] arr_b11 = e.e;
        if(Arrays.equals(arr_b, arr_b11)) {
            byte[] arr_b12 = e.b(arr_b1, arr_b11);
            e.u(byteArrayOutputStream0, ((long)arr_b1.length), 1);
            e.u(byteArrayOutputStream0, ((long)arr_b12.length), 4);
            byte[] arr_b13 = e.a(arr_b12);
            e.u(byteArrayOutputStream0, ((long)arr_b13.length), 4);
            byteArrayOutputStream0.write(arr_b13);
            return true;
        }
        byte[] arr_b14 = e.g;
        if(Arrays.equals(arr_b, arr_b14)) {
            e.u(byteArrayOutputStream0, ((long)arr_b1.length), 1);
            for(int v16 = 0; v16 < arr_b1.length; ++v16) {
                b b3 = arr_b1[v16];
                String s1 = e.d(b3.a, b3.b, arr_b14);
                Charset charset1 = StandardCharsets.UTF_8;
                e.v(byteArrayOutputStream0, s1.getBytes(charset1).length);
                e.v(byteArrayOutputStream0, b3.h.length);
                e.u(byteArrayOutputStream0, ((long)(b3.i.size() * 4)), 4);
                e.u(byteArrayOutputStream0, b3.c, 4);
                byteArrayOutputStream0.write(s1.getBytes(charset1));
                for(Object object1: b3.i.keySet()) {
                    e.v(byteArrayOutputStream0, ((int)(((Integer)object1))));
                    e.v(byteArrayOutputStream0, 0);
                }
                int[] arr_v1 = b3.h;
                for(int v17 = 0; v17 < arr_v1.length; ++v17) {
                    e.v(byteArrayOutputStream0, arr_v1[v17]);
                }
            }
            return true;
        }
        byte[] arr_b15 = e.f;
        if(Arrays.equals(arr_b, arr_b15)) {
            byte[] arr_b16 = e.b(arr_b1, arr_b15);
            e.u(byteArrayOutputStream0, ((long)arr_b1.length), 1);
            e.u(byteArrayOutputStream0, ((long)arr_b16.length), 4);
            byte[] arr_b17 = e.a(arr_b16);
            e.u(byteArrayOutputStream0, ((long)arr_b17.length), 4);
            byteArrayOutputStream0.write(arr_b17);
            return true;
        }
        byte[] arr_b18 = e.h;
        if(Arrays.equals(arr_b, arr_b18)) {
            e.v(byteArrayOutputStream0, arr_b1.length);
            for(int v18 = 0; v18 < arr_b1.length; ++v18) {
                b b4 = arr_b1[v18];
                String s2 = e.d(b4.a, b4.b, arr_b18);
                Charset charset2 = StandardCharsets.UTF_8;
                e.v(byteArrayOutputStream0, s2.getBytes(charset2).length);
                e.v(byteArrayOutputStream0, b4.i.size());
                e.v(byteArrayOutputStream0, b4.h.length);
                e.u(byteArrayOutputStream0, b4.c, 4);
                byteArrayOutputStream0.write(s2.getBytes(charset2));
                for(Object object2: b4.i.keySet()) {
                    e.v(byteArrayOutputStream0, ((int)(((Integer)object2))));
                }
                int[] arr_v2 = b4.h;
                for(int v19 = 0; v19 < arr_v2.length; ++v19) {
                    e.v(byteArrayOutputStream0, arr_v2[v19]);
                }
            }
            return true;
        }
        return false;
    }

    public static void p(ByteArrayOutputStream byteArrayOutputStream0, b b0) {
        e.s(byteArrayOutputStream0, b0);
        int[] arr_v = b0.h;
        int v = 0;
        for(int v1 = 0; v < arr_v.length; v1 = v2) {
            int v2 = arr_v[v];
            e.v(byteArrayOutputStream0, v2 - v1);
            ++v;
        }
        int v3 = b0.g;
        byte[] arr_b = new byte[(v3 * 2 + 7 & -8) / 8];
        for(Object object0: b0.i.entrySet()) {
            int v4 = (int)(((Integer)((Map.Entry)object0).getKey()));
            int v5 = (int)(((Integer)((Map.Entry)object0).getValue()));
            if((v5 & 2) != 0) {
                arr_b[v4 / 8] = (byte)(arr_b[v4 / 8] | 1 << v4 % 8);
            }
            if((v5 & 4) != 0) {
                int v6 = v4 + v3;
                arr_b[v6 / 8] = (byte)(1 << v6 % 8 | arr_b[v6 / 8]);
            }
        }
        byteArrayOutputStream0.write(arr_b);
    }

    public static void q(ByteArrayOutputStream byteArrayOutputStream0, b b0, String s) {
        Charset charset0 = StandardCharsets.UTF_8;
        e.v(byteArrayOutputStream0, s.getBytes(charset0).length);
        e.v(byteArrayOutputStream0, b0.e);
        e.u(byteArrayOutputStream0, ((long)b0.f), 4);
        e.u(byteArrayOutputStream0, b0.c, 4);
        e.u(byteArrayOutputStream0, ((long)b0.g), 4);
        byteArrayOutputStream0.write(s.getBytes(charset0));
    }

    public static void r(ByteArrayOutputStream byteArrayOutputStream0, int v, b b0) {
        int v1 = b0.g;
        byte[] arr_b = new byte[(Integer.bitCount(v & -2) * v1 + 7 & -8) / 8];
        for(Object object0: b0.i.entrySet()) {
            int v2 = (int)(((Integer)((Map.Entry)object0).getKey()));
            int v3 = (int)(((Integer)((Map.Entry)object0).getValue()));
            int v4 = 0;
            for(int v5 = 1; v5 <= 4; v5 <<= 1) {
                if(v5 != 1 && (v5 & v) != 0) {
                    if((v5 & v3) == v5) {
                        int v6 = v4 * v1 + v2;
                        arr_b[v6 / 8] = (byte)(1 << v6 % 8 | arr_b[v6 / 8]);
                    }
                    ++v4;
                }
            }
        }
        byteArrayOutputStream0.write(arr_b);
    }

    public static void s(ByteArrayOutputStream byteArrayOutputStream0, b b0) {
        int v = 0;
        for(Object object0: b0.i.entrySet()) {
            int v1 = (int)(((Integer)((Map.Entry)object0).getKey()));
            if((((int)(((Integer)((Map.Entry)object0).getValue()))) & 1) != 0) {
                e.v(byteArrayOutputStream0, v1 - v);
                e.v(byteArrayOutputStream0, 0);
                v = v1;
            }
        }
    }

    public static void t(Context context0, Executor executor0, X.d d0, boolean z) {
        int v2;
        a a1;
        b[] arr_b2;
        FileInputStream fileInputStream0;
        byte[] arr_b1;
        int v;
        PackageInfo packageInfo0;
        Context context1 = context0.getApplicationContext();
        ApplicationInfo applicationInfo0 = context1.getApplicationInfo();
        AssetManager assetManager0 = context1.getAssets();
        String s = new File(applicationInfo0.sourceDir).getName();
        PackageManager packageManager0 = context0.getPackageManager();
        try {
            packageInfo0 = packageManager0.getPackageInfo("kzs.th000.tsdm_client", 0);
        }
        catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
            d0.i(7, packageManager$NameNotFoundException0);
            j.c(context0, false);
            return;
        }
        File file0 = context0.getFilesDir();
        if(!z) {
            File file1 = new File(file0, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
            boolean z1 = false;
            if(file1.exists()) {
                try(DataInputStream dataInputStream0 = new DataInputStream(new FileInputStream(file1))) {
                    if(dataInputStream0.readLong() == packageInfo0.lastUpdateTime) {
                        goto label_20;
                    }
                }
                catch(IOException unused_ex) {
                }
                goto label_22;
            label_20:
                z1 = true;
                d0.i(2, null);
            }
        label_22:
            if(z1) {
                Log.d("ProfileInstaller", "Skipping profile installation for kzs.th000.tsdm_client");
                j.c(context0, false);
                return;
            }
        }
        Log.d("ProfileInstaller", "Installing profile for kzs.th000.tsdm_client");
        File file2 = new File(new File("/data/misc/profiles/cur/0", "kzs.th000.tsdm_client"), "primary.prof");
        a a0 = new a(assetManager0, executor0, d0, s, file2);
        byte[] arr_b = a0.c;
        if(arr_b == null) {
            a0.b(3, Build.VERSION.SDK_INT);
            v = 0;
        }
        else if(!file2.exists()) {
            try {
                if(file2.createNewFile()) {
                    a0.f = true;
                    arr_b1 = e.b;
                    fileInputStream0 = a0.a(assetManager0, "dexopt/baseline.prof");
                    goto label_53;
                }
                else {
                    a0.b(4, null);
                    v = 0;
                }
                goto label_211;
            }
            catch(IOException unused_ex) {
                a0.b(4, null);
            }
            v = 0;
            goto label_211;
            try {
                a0.f = true;
                arr_b1 = e.b;
                fileInputStream0 = a0.a(assetManager0, "dexopt/baseline.prof");
                goto label_53;
            }
            catch(FileNotFoundException fileNotFoundException0) {
                d0.i(6, fileNotFoundException0);
            }
            catch(IOException iOException0) {
                d0.i(7, iOException0);
            }
            fileInputStream0 = null;
        label_53:
            if(fileInputStream0 != null) {
                try {
                    try {
                        if(!Arrays.equals(arr_b1, e.f(fileInputStream0, 4))) {
                            throw new IllegalStateException("Invalid magic");
                        }
                        arr_b2 = e.l(fileInputStream0, e.f(fileInputStream0, 4), a0.e);
                        goto label_75;
                    }
                    catch(IOException iOException1) {
                        d0.i(7, iOException1);
                    }
                    catch(IllegalStateException illegalStateException0) {
                        d0.i(8, illegalStateException0);
                    }
                }
                catch(Throwable throwable0) {
                    goto label_70;
                }
                try {
                    fileInputStream0.close();
                }
                catch(IOException iOException2) {
                    d0.i(7, iOException2);
                }
                arr_b2 = null;
                goto label_79;
                try {
                label_70:
                    fileInputStream0.close();
                }
                catch(IOException iOException3) {
                    d0.i(7, iOException3);
                }
                throw throwable0;
                try {
                label_75:
                    fileInputStream0.close();
                }
                catch(IOException iOException4) {
                    d0.i(7, iOException4);
                }
            label_79:
                a0.g = arr_b2;
            }
            b[] arr_b3 = a0.g;
            if(arr_b3 != null && (Build.VERSION.SDK_INT >= 24 && (Build.VERSION.SDK_INT >= 0x1F || (Build.VERSION.SDK_INT == 24 || Build.VERSION.SDK_INT == 25)))) {
                try(FileInputStream fileInputStream1 = a0.a(assetManager0, "dexopt/baseline.profm")) {
                    if(fileInputStream1 == null) {
                        goto label_103;
                    }
                    else {
                        byte[] arr_b4 = e.f(fileInputStream1, 4);
                        if(!Arrays.equals(e.c, arr_b4)) {
                            throw new IllegalStateException("Invalid magic");
                        }
                        a0.g = e.i(fileInputStream1, e.f(fileInputStream1, 4), arr_b, arr_b3);
                        a1 = a0;
                    }
                    goto label_104;
                }
                catch(FileNotFoundException fileNotFoundException1) {
                    d0.i(9, fileNotFoundException1);
                }
                catch(IOException iOException5) {
                    d0.i(7, iOException5);
                }
                catch(IllegalStateException illegalStateException1) {
                    a0.g = null;
                    d0.i(8, illegalStateException1);
                }
            label_103:
                a1 = null;
            label_104:
                if(a1 != null) {
                    a0 = a1;
                }
            }
            X.d d1 = a0.b;
            b[] arr_b5 = a0.g;
            if(arr_b5 != null) {
                byte[] arr_b6 = a0.c;
                if(arr_b6 != null) {
                    if(!a0.f) {
                        throw new IllegalStateException("This device doesn\'t support aot. Did you call deviceSupportsAotProfile()?");
                    }
                    try(ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream()) {
                        byteArrayOutputStream0.write(arr_b1);
                        byteArrayOutputStream0.write(arr_b6);
                        if(e.o(byteArrayOutputStream0, arr_b6, arr_b5)) {
                            a0.h = byteArrayOutputStream0.toByteArray();
                            goto label_130;
                        }
                        else {
                            d1.i(5, null);
                            a0.g = null;
                        }
                        goto label_133;
                    }
                    catch(IOException iOException6) {
                        d1.i(7, iOException6);
                    }
                    catch(IllegalStateException illegalStateException2) {
                        d1.i(8, illegalStateException2);
                    }
                label_130:
                    a0.g = null;
                }
            }
        label_133:
            byte[] arr_b7 = a0.h;
            if(arr_b7 == null) {
                v2 = 0;
            }
            else {
                if(a0.f) {
                    try {
                        try(ByteArrayInputStream byteArrayInputStream0 = new ByteArrayInputStream(arr_b7); FileOutputStream fileOutputStream0 = new FileOutputStream(a0.d); FileChannel fileChannel0 = fileOutputStream0.getChannel(); FileLock fileLock0 = fileChannel0.tryLock()) {
                            if(fileLock0 == null) {
                                throw new IOException("Unable to acquire a lock on the underlying file channel.");
                            }
                            if(!fileLock0.isValid()) {
                                throw new IOException("Unable to acquire a lock on the underlying file channel.");
                            }
                            byte[] arr_b8 = new byte[0x200];
                            int v1;
                            while((v1 = byteArrayInputStream0.read(arr_b8)) > 0) {
                                fileOutputStream0.write(arr_b8, 0, v1);
                            }
                            a0.b(1, null);
                            a0.h = null;
                            a0.g = null;
                            v2 = 1;
                            goto label_208;
                        }
                        catch(FileNotFoundException fileNotFoundException2) {
                            a0.b(6, fileNotFoundException2);
                        }
                        catch(IOException iOException7) {
                            a0.b(7, iOException7);
                        }
                        a0.h = null;
                        a0.g = null;
                        v2 = 0;
                        goto label_208;
                    }
                    catch(Throwable throwable1) {
                        a0.h = null;
                        a0.g = null;
                        throw throwable1;
                    }
                }
                throw new IllegalStateException("This device doesn\'t support aot. Did you call deviceSupportsAotProfile()?");
            }
        label_208:
            if(v2 != 0) {
                e.e(packageInfo0, file0);
            }
            v = v2;
        }
        else if(!file2.canWrite()) {
            a0.b(4, null);
            v = 0;
        }
        else {
            a0.f = true;
            arr_b1 = e.b;
            fileInputStream0 = a0.a(assetManager0, "dexopt/baseline.prof");
            goto label_53;
        }
    label_211:
        j.c(context0, v != 0 && z);
    }

    public static void u(ByteArrayOutputStream byteArrayOutputStream0, long v, int v1) {
        byte[] arr_b = new byte[v1];
        for(int v2 = 0; v2 < v1; ++v2) {
            arr_b[v2] = (byte)(((int)(v >> v2 * 8 & 0xFFL)));
        }
        byteArrayOutputStream0.write(arr_b);
    }

    public static void v(ByteArrayOutputStream byteArrayOutputStream0, int v) {
        e.u(byteArrayOutputStream0, ((long)v), 2);
    }
}

