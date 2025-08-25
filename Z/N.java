package Z;

import C2.O;
import C2.P;
import C2.Z;
import C2.x;
import E1.C;
import F0.l;
import I1.u;
import N1.Q;
import U.f;
import U.h;
import U0.b;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.database.Cursor;
import android.net.Uri;
import android.system.OsConstants;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import android.webkit.MimeTypeMap;
import c1.m;
import c1.o;
import c1.p;
import c1.w;
import e2.c;
import j..util.concurrent.ConcurrentHashMap;
import j1.L;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import n.i;
import q3.a;
import s.e;
import s.g;
import s2.d;

public final class n implements c1.n, n.n, a {
    public final int i;

    public n() {
        this.i = 4;
        super();
        new e(0);  // 初始化器: Ls/j;-><init>(I)V
        new g();
    }

    public n(int v) {
        this.i = v;
        super();
    }

    public n(B2.n n0) {
        this.i = 26;
        super();
        new ConcurrentHashMap(3, 1.0f, 2);
    }

    public n(b b0) {
        this.i = 6;
        super();
        B2.a a0 = new B2.a(this, 28);
        new p(b0, "flutter/deferredcomponent", w.a, null).b(a0);
        u.H().getClass();
        new HashMap();
    }

    public n(Object object0, int v) {
        this.i = v;
        super();
    }

    @Override  // n.n
    public void a(i i0, boolean z) {
    }

    @Override  // q3.a
    public q3.b b(String s) {
        return s3.b.i;
    }

    @Override  // n.n
    public boolean c(i i0) {
        return false;
    }

    public static void d(Closeable closeable0) {
        if(closeable0 != null) {
            try {
                closeable0.close();
            }
            catch(IOException unused_ex) {
            }
        }
    }

    public static O e(Q q0, b2.a a0, L0.a a1, x x0) {
        z1.i.e(a0, "typeAttr");
        z1.i.e(a1, "typeParameterUpperBoundEraser");
        if(!a0.c) {
            a0 = a0.b(1);
        }
        int v = P.i.b(a0.b);
        if(v != 0 && v != 1) {
            if(v != 2) {
                throw new O2.p();  // 初始化器: Ljava/lang/RuntimeException;-><init>()V
            }
            return new P(1, x0);
        }
        boolean z = true;
        switch(q0.B()) {
            case 2: {
                z = false;
                break;
            }
            case 1: 
            case 3: {
                break;
            }
            default: {
                throw null;
            }
        }
        if(!z) {
            return new P(1, d.e(q0).n());
        }
        List list0 = x0.I0().k();
        z1.i.d(list0, "erasedUpperBound.constructor.parameters");
        return !list0.isEmpty() ? new P(3, x0) : Z.k(q0, a0);
    }

    public static void f(h h0, h h1) {
        Closeable closeable2;
        FileOutputStream fileOutputStream2;
        FileInputStream fileInputStream2;
        FileOutputStream fileOutputStream1;
        FileInputStream fileInputStream1;
        FileInputStream fileInputStream0;
        Closeable closeable1;
        File file0;
        Iterator iterator2;
        U.d d0;
        Iterator iterator1;
        int v3;
        boolean z;
        Closeable closeable0;
        Iterator iterator0 = Arrays.asList(new String[]{"ImageDescription", "Make", "Model", "Software", "DateTime", "Artist", "Copyright", "ExposureTime", "FNumber", "ExposureProgram", "SpectralSensitivity", "PhotographicSensitivity", "ISOSpeedRatings", "OECF", "SensitivityType", "StandardOutputSensitivity", "RecommendedExposureIndex", "ISOSpeed", "ISOSpeedLatitudeyyy", "ISOSpeedLatitudezzz", "ExifVersion", "DateTimeOriginal", "DateTimeDigitized", "OffsetTime", "OffsetTimeOriginal", "OffsetTimeDigitized", "ShutterSpeedValue", "ApertureValue", "BrightnessValue", "ExposureBiasValue", "MaxApertureValue", "SubjectDistance", "MeteringMode", "LightSource", "Flash", "FocalLength", "MakerNote", "UserComment", "SubSecTime", "SubSecTimeOriginal", "SubSecTimeDigitized", "FlashpixVersion", "FlashEnergy", "SpatialFrequencyResponse", "FocalPlaneXResolution", "FocalPlaneYResolution", "FocalPlaneResolutionUnit", "ExposureIndex", "SensingMethod", "FileSource", "SceneType", "CFAPattern", "CustomRendered", "ExposureMode", "WhiteBalance", "DigitalZoomRatio", "FocalLengthIn35mmFilm", "SceneCaptureType", "GainControl", "Contrast", "Saturation", "Sharpness", "DeviceSettingDescription", "SubjectDistanceRange", "ImageUniqueID", "CameraOwnerName", "BodySerialNumber", "LensSpecification", "LensMake", "LensModel", "LensSerialNumber", "GPSVersionID", "GPSLatitudeRef", "GPSLatitude", "GPSLongitudeRef", "GPSLongitude", "GPSAltitudeRef", "GPSAltitude", "GPSTimeStamp", "GPSSatellites", "GPSStatus", "GPSMeasureMode", "GPSDOP", "GPSSpeedRef", "GPSSpeed", "GPSTrackRef", "GPSTrack", "GPSImgDirectionRef", "GPSImgDirection", "GPSMapDatum", "GPSDestLatitudeRef", "GPSDestLatitude", "GPSDestLongitudeRef", "GPSDestLongitude", "GPSDestBearingRef", "GPSDestBearing", "GPSDestDistanceRef", "GPSDestDistance", "GPSProcessingMethod", "GPSAreaInformation", "GPSDateStamp", "GPSDifferential", "GPSHPositioningError", "InteroperabilityIndex", "Orientation"}).iterator();
        while(true) {
            closeable0 = null;
            z = false;
            if(!iterator0.hasNext()) {
                break;
            }
            Object object0 = iterator0.next();
            String s = (String)object0;
            if(h0.b(s) != null) {
                String s1 = h0.b(s);
                if(("DateTime".equals(s) || "DateTimeOriginal".equals(s) || "DateTimeDigitized".equals(s)) && s1 != null) {
                    boolean z1 = h.c0.matcher(s1).find();
                    boolean z2 = h.d0.matcher(s1).find();
                    if(s1.length() != 19 || !z1 && !z2) {
                        Log.w("ExifInterface", "Invalid value for " + s + " : " + s1);
                        goto label_188;
                    }
                    else if(z2) {
                        s1 = s1.replaceAll("-", ":");
                    }
                }
                boolean z3 = h.s;
                if("ISOSpeedRatings".equals(s)) {
                    if(z3) {
                        Log.d("ExifInterface", "setAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
                    }
                    s = "PhotographicSensitivity";
                }
                if(s1 != null && h.W.contains(s)) {
                    if(s.equals("GPSTimeStamp")) {
                        Matcher matcher0 = h.b0.matcher(s1);
                        if(matcher0.find()) {
                            s1 = Integer.parseInt(matcher0.group(1)) + "/1," + Integer.parseInt(matcher0.group(2)) + "/1," + Integer.parseInt(matcher0.group(3)) + "/1";
                            goto label_34;
                        }
                        else {
                            Log.w("ExifInterface", "Invalid value for " + s + " : " + s1);
                            goto label_188;
                        }
                        goto label_30;
                    }
                    else {
                        try {
                        label_30:
                            s1 = ((long)(Double.parseDouble(s1) * 10000.0)) + "/" + 10000L;
                        }
                        catch(NumberFormatException unused_ex) {
                            Log.w("ExifInterface", "Invalid value for " + s + " : " + s1);
                            goto label_188;
                        }
                    }
                }
            label_34:
                int v = 0;
                while(v < h.S.length) {
                    if(v != 4 || h1.g) {
                        U.e e0 = (U.e)h.V[v].get(s);
                        if(e0 != null) {
                            HashMap[] arr_hashMap = h1.d;
                            if(s1 == null) {
                                arr_hashMap[v].remove(s);
                            }
                            else {
                                Pair pair0 = h.m(s1);
                                int v1 = e0.c;
                                if(v1 == ((int)(((Integer)pair0.first))) || v1 == ((int)(((Integer)pair0.second)))) {
                                label_65:
                                    int[] arr_v = h.P;
                                    switch(v1) {
                                        case 1: {
                                            v3 = v;
                                            iterator1 = iterator0;
                                            HashMap hashMap0 = arr_hashMap[v3];
                                            if(s1.length() != 1 || s1.charAt(0) < 0x30 || s1.charAt(0) > 49) {
                                                byte[] arr_b = s1.getBytes(h.Y);
                                                d0 = new U.d(arr_b, 1, arr_b.length);
                                            }
                                            else {
                                                d0 = new U.d(new byte[]{((byte)(s1.charAt(0) - 0x30))}, 1, 1);
                                            }
                                            hashMap0.put(s, d0);
                                            goto label_183;
                                        }
                                        case 3: {
                                            v3 = v;
                                            iterator1 = iterator0;
                                            String[] arr_s1 = s1.split(",", -1);
                                            int[] arr_v1 = new int[arr_s1.length];
                                            for(int v4 = 0; v4 < arr_s1.length; ++v4) {
                                                arr_v1[v4] = Integer.parseInt(arr_s1[v4]);
                                            }
                                            arr_hashMap[v3].put(s, U.d.f(arr_v1, h1.f));
                                            goto label_183;
                                        }
                                        case 4: {
                                            v3 = v;
                                            iterator1 = iterator0;
                                            String[] arr_s2 = s1.split(",", -1);
                                            long[] arr_v2 = new long[arr_s2.length];
                                            for(int v5 = 0; v5 < arr_s2.length; ++v5) {
                                                arr_v2[v5] = Long.parseLong(arr_s2[v5]);
                                            }
                                            arr_hashMap[v3].put(s, U.d.c(arr_v2, h1.f));
                                            goto label_183;
                                        }
                                        case 5: {
                                            v3 = v;
                                            iterator1 = iterator0;
                                            String[] arr_s3 = s1.split(",", -1);
                                            f[] arr_f = new f[arr_s3.length];
                                            for(int v6 = 0; v6 < arr_s3.length; ++v6) {
                                                String[] arr_s4 = arr_s3[v6].split("/", -1);
                                                arr_f[v6] = new f(((long)Double.parseDouble(arr_s4[0])), ((long)Double.parseDouble(arr_s4[1])));
                                            }
                                            arr_hashMap[v3].put(s, U.d.d(arr_f, h1.f));
                                            goto label_183;
                                        }
                                        case 2: 
                                        case 7: {
                                            v3 = v;
                                            iterator1 = iterator0;
                                            arr_hashMap[v3].put(s, U.d.a(s1));
                                            goto label_183;
                                        }
                                        case 9: {
                                            v3 = v;
                                            iterator1 = iterator0;
                                            String[] arr_s5 = s1.split(",", -1);
                                            int[] arr_v3 = new int[arr_s5.length];
                                            for(int v7 = 0; v7 < arr_s5.length; ++v7) {
                                                arr_v3[v7] = Integer.parseInt(arr_s5[v7]);
                                            }
                                            HashMap hashMap1 = arr_hashMap[v3];
                                            ByteOrder byteOrder0 = h1.f;
                                            ByteBuffer byteBuffer0 = ByteBuffer.wrap(new byte[arr_v[9] * arr_s5.length]);
                                            byteBuffer0.order(byteOrder0);
                                            for(int v8 = 0; v8 < arr_s5.length; ++v8) {
                                                byteBuffer0.putInt(arr_v3[v8]);
                                            }
                                            hashMap1.put(s, new U.d(byteBuffer0.array(), 9, arr_s5.length));
                                            goto label_183;
                                        }
                                        case 10: {
                                            String[] arr_s6 = s1.split(",", -1);
                                            f[] arr_f1 = new f[arr_s6.length];
                                            for(int v9 = 0; v9 < arr_s6.length; ++v9) {
                                                String[] arr_s7 = arr_s6[v9].split("/", -1);
                                                arr_f1[v9] = new f(((long)Double.parseDouble(arr_s7[0])), ((long)Double.parseDouble(arr_s7[1])));
                                            }
                                            v3 = v;
                                            HashMap hashMap2 = arr_hashMap[v3];
                                            ByteOrder byteOrder1 = h1.f;
                                            ByteBuffer byteBuffer1 = ByteBuffer.wrap(new byte[arr_v[10] * arr_s6.length]);
                                            byteBuffer1.order(byteOrder1);
                                            for(int v10 = 0; v10 < arr_s6.length; ++v10) {
                                                f f0 = arr_f1[v10];
                                                byteBuffer1.putInt(((int)f0.a));
                                                byteBuffer1.putInt(((int)f0.b));
                                            }
                                            iterator1 = iterator0;
                                            hashMap2.put(s, new U.d(byteBuffer1.array(), 10, arr_s6.length));
                                            goto label_183;
                                        }
                                        case 12: {
                                            String[] arr_s8 = s1.split(",", -1);
                                            double[] arr_f2 = new double[arr_s8.length];
                                            for(int v11 = 0; v11 < arr_s8.length; ++v11) {
                                                arr_f2[v11] = Double.parseDouble(arr_s8[v11]);
                                            }
                                            HashMap hashMap3 = arr_hashMap[v];
                                            ByteOrder byteOrder2 = h1.f;
                                            ByteBuffer byteBuffer2 = ByteBuffer.wrap(new byte[arr_v[12] * arr_s8.length]);
                                            byteBuffer2.order(byteOrder2);
                                            for(int v12 = 0; v12 < arr_s8.length; ++v12) {
                                                byteBuffer2.putDouble(arr_f2[v12]);
                                            }
                                            hashMap3.put(s, new U.d(byteBuffer2.array(), 12, arr_s8.length));
                                            v3 = v;
                                            iterator1 = iterator0;
                                            goto label_183;
                                        }
                                        default: {
                                            if(z3) {
                                                Log.d("ExifInterface", "Data format isn\'t one of expected formats: " + v1);
                                            }
                                        }
                                    }
                                }
                                else {
                                    int v2 = e0.d;
                                    if(v2 != -1 && (v2 == ((int)(((Integer)pair0.first))) || v2 == ((int)(((Integer)pair0.second))))) {
                                        v1 = v2;
                                        goto label_65;
                                    }
                                    else if(v1 == 1 || v1 == 2 || v1 == 7) {
                                        goto label_65;
                                    }
                                    else if(z3) {
                                        StringBuilder stringBuilder0 = d2.b.h("Given tag (", s, ") value didn\'t match with one of expected formats: ");
                                        String[] arr_s = h.O;
                                        stringBuilder0.append(arr_s[v1]);
                                        String s2 = "";
                                        stringBuilder0.append((v2 == -1 ? "" : ", " + arr_s[v2]));
                                        stringBuilder0.append(" (guess: ");
                                        stringBuilder0.append(arr_s[((int)(((Integer)pair0.first)))]);
                                        if(((int)(((Integer)pair0.second))) != -1) {
                                            s2 = ", " + arr_s[((int)(((Integer)pair0.second)))];
                                        }
                                        stringBuilder0.append(s2);
                                        stringBuilder0.append(")");
                                        Log.d("ExifInterface", stringBuilder0.toString());
                                    }
                                }
                            }
                        }
                    }
                    v3 = v;
                    iterator1 = iterator0;
                label_183:
                    v = v3 + 1;
                    iterator0 = iterator1;
                }
            }
        label_188:
            iterator2 = iterator0;
            iterator0 = iterator2;
        }
        if(h1.c != 4 && h1.c != 13 && h1.c != 14) {
            throw new IOException("ExifInterface only supports saving attributes for JPEG, PNG, and WebP formats.");
        }
        if(h1.b == null && h1.a == null) {
            throw new IOException("ExifInterface does not support saving attributes for the current input.");
        }
        if(h1.g && h1.h && !h1.i) {
            throw new IOException("ExifInterface does not support saving attributes when the image file has non-consecutive thumbnail strips");
        }
        byte[] arr_b1 = h1.m == 6 || h1.m == 7 ? h1.k() : null;
        try {
            h1.l = arr_b1;
            file0 = File.createTempFile("temp", "tmp");
            if(h1.a == null) {
                U.i.c(h1.b, 0L, OsConstants.SEEK_SET);
                fileInputStream0 = new FileInputStream(h1.b);
            }
            else {
                fileInputStream0 = new FileInputStream(h1.a);
            }
        }
        catch(Exception exception0) {
            closeable1 = null;
            throw new IOException("Failed to copy original file to temp file", exception0);
        }
        catch(Throwable throwable0) {
            closeable1 = null;
            C.o(closeable0);
            C.o(closeable1);
            throw throwable0;
        }
        try {
            closeable1 = null;
            closeable1 = new FileOutputStream(file0);
            C.s(fileInputStream0, ((OutputStream)closeable1));
            goto label_226;
        }
        catch(Exception exception0) {
            closeable0 = fileInputStream0;
            try {
                throw new IOException("Failed to copy original file to temp file", exception0);
            }
            catch(Throwable throwable0) {
            }
        }
        catch(Throwable throwable0) {
            closeable0 = fileInputStream0;
        }
        C.o(closeable0);
        C.o(closeable1);
        throw throwable0;
    label_226:
        C.o(fileInputStream0);
        C.o(closeable1);
        try {
            fileInputStream1 = new FileInputStream(file0);
            goto label_235;
        }
        catch(Exception exception1) {
        }
        catch(Throwable throwable1) {
            closeable2 = null;
            goto label_299;
        }
        FileOutputStream fileOutputStream0 = null;
        BufferedInputStream bufferedInputStream0 = null;
        closeable2 = null;
        goto label_271;
        try {
            try {
            label_235:
                if(h1.a == null) {
                    U.i.c(h1.b, 0L, OsConstants.SEEK_SET);
                    fileOutputStream1 = new FileOutputStream(h1.b);
                }
                else {
                    fileOutputStream1 = new FileOutputStream(h1.a);
                }
                fileOutputStream0 = fileOutputStream1;
            }
            catch(Exception exception1) {
                goto label_267;
            }
            try {
                bufferedInputStream0 = null;
                bufferedInputStream0 = new BufferedInputStream(fileInputStream1);
                goto label_246;
            }
            catch(Exception exception1) {
            }
        }
        catch(Throwable throwable1) {
            closeable2 = null;
            goto label_299;
        }
        goto label_269;
        try {
        label_246:
            closeable2 = null;
            closeable2 = new BufferedOutputStream(fileOutputStream0);
            int v13 = h1.c;
            switch(v13) {
                case 4: {
                    h1.x(bufferedInputStream0, ((BufferedOutputStream)closeable2));
                    goto label_304;
                }
                case 13: {
                    h1.y(bufferedInputStream0, ((BufferedOutputStream)closeable2));
                    goto label_304;
                }
                default: {
                    if(v13 == 14) {
                        h1.z(bufferedInputStream0, ((BufferedOutputStream)closeable2));
                    }
                    goto label_304;
                }
            }
        }
        catch(Exception exception1) {
        }
        catch(Throwable throwable1) {
            closeable0 = bufferedInputStream0;
            goto label_299;
        }
        try {
            while(true) {
                closeable0 = fileInputStream1;
                break;
            label_267:
                fileOutputStream0 = null;
                bufferedInputStream0 = null;
            label_269:
                closeable2 = null;
            }
        }
        catch(Exception exception1) {
            goto label_267;
        }
        catch(Throwable throwable1) {
            closeable2 = null;
            goto label_299;
        }
        try {
        label_271:
            fileInputStream2 = new FileInputStream(file0);
        }
        catch(Exception exception2) {
            throw new IOException("Failed to save new file. Original file is stored in " + file0.getAbsolutePath(), exception2);
        }
        catch(Throwable throwable2) {
            goto label_293;
        }
        try {
            if(h1.a == null) {
                U.i.c(h1.b, 0L, OsConstants.SEEK_SET);
                fileOutputStream2 = new FileOutputStream(h1.b);
            }
            else {
                fileOutputStream2 = new FileOutputStream(h1.a);
            }
            fileOutputStream0 = fileOutputStream2;
            C.s(fileInputStream2, fileOutputStream0);
            goto label_296;
        }
        catch(Exception exception2) {
            closeable0 = fileInputStream2;
        }
        catch(Throwable throwable2) {
            closeable0 = fileInputStream2;
            goto label_293;
        }
        try {
            throw new IOException("Failed to save new file. Original file is stored in " + file0.getAbsolutePath(), exception2);
        }
        catch(Throwable throwable2) {
            z = true;
        }
        try {
        label_293:
            C.o(closeable0);
            C.o(fileOutputStream0);
            throw throwable2;
        label_296:
            C.o(fileInputStream2);
            C.o(fileOutputStream0);
            throw new IOException("Failed to save new file", exception1);
        }
        catch(Throwable throwable1) {
            closeable0 = bufferedInputStream0;
        }
    label_299:
        C.o(closeable0);
        C.o(closeable2);
        if(!z) {
            file0.delete();
        }
        throw throwable1;
    label_304:
        C.o(bufferedInputStream0);
        C.o(closeable2);
        file0.delete();
        h1.l = null;
    }

    public List g(String s) {
        if(this.i != 11) {
            z1.i.e(s, "listString");
            Object object0 = new L(new ByteArrayInputStream(Base64.decode(s, 0))).readObject();  // 初始化器: Ljava/io/ObjectInputStream;-><init>(Ljava/io/InputStream;)V
            z1.i.c(object0, "null cannot be cast to non-null type kotlin.collections.List<*>");
            List list0 = new ArrayList();
            for(Object object1: ((List)object0)) {
                if(object1 instanceof String) {
                    list0.add(object1);
                }
            }
            return list0;
        }
        try {
            return (List)new L(new ByteArrayInputStream(Base64.decode(s, 0))).readObject();  // 初始化器: Ljava/io/ObjectInputStream;-><init>(Ljava/io/InputStream;)V
        }
        catch(IOException | ClassNotFoundException iOException0) {
            throw new RuntimeException(iOException0);
        }
    }

    public String h(List list0) {
        if(this.i != 11) {
            z1.i.e(list0, "list");
            ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
            ObjectOutputStream objectOutputStream0 = new ObjectOutputStream(byteArrayOutputStream0);
            objectOutputStream0.writeObject(list0);
            objectOutputStream0.flush();
            String s = Base64.encodeToString(byteArrayOutputStream0.toByteArray(), 0);
            z1.i.d(s, "encodeToString(...)");
            return s;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream1 = new ByteArrayOutputStream();
            ObjectOutputStream objectOutputStream1 = new ObjectOutputStream(byteArrayOutputStream1);
            objectOutputStream1.writeObject(list0);
            objectOutputStream1.flush();
            return Base64.encodeToString(byteArrayOutputStream1.toByteArray(), 0);
        }
        catch(IOException iOException0) {
            throw new RuntimeException(iOException0);
        }
    }

    public static c i(Context context0, String[] arr_s, String s, u u0) {
        ZipFile zipFile0;
        String[] arr_s1 = n.o(context0);
        for(int v = 0; v < arr_s1.length; ++v) {
            String s1 = arr_s1[v];
            int v1 = 0;
            while(true) {
                try {
                    zipFile0 = new ZipFile(new File(s1), 1);
                    break;
                }
                catch(IOException unused_ex) {
                    ++v1;
                }
            }
            for(int v2 = 0; v2 < 5; ++v2) {
                for(int v3 = 0; v3 < arr_s.length; ++v3) {
                    String s2 = "lib" + File.separatorChar + arr_s[v3] + File.separatorChar + s;
                    u0.getClass();
                    u.I("Looking for %s in APK %s...", new Object[]{s2, s1});
                    ZipEntry zipEntry0 = zipFile0.getEntry(s2);
                    if(zipEntry0 != null) {
                        c c0 = new c(11);
                        c0.j = zipFile0;
                        c0.k = zipEntry0;
                        return c0;
                    }
                }
            }
            try {
                zipFile0.close();
            }
            catch(IOException unused_ex) {
            }
        }
        return null;
    }

    public static String j(S0.d d0, Uri uri0) {
        try {
            String s = uri0.getScheme().equals("content") ? MimeTypeMap.getSingleton().getExtensionFromMimeType(d0.getContentResolver().getType(uri0)) : MimeTypeMap.getFileExtensionFromUrl(Uri.fromFile(new File(uri0.getPath())).toString());
            return s == null || s.isEmpty() ? null : "." + n.n(s);
        }
        catch(Exception unused_ex) {
            return null;
        }
    }

    public static String k(S0.d d0, Uri uri0) {
        String s;
        try(InputStream inputStream0 = d0.getContentResolver().openInputStream(uri0)) {
            File file0 = new File(d0.getCacheDir(), "f1109b2a-cad8-455d-98c9-c260186e4dbb");
            file0.mkdir();
            file0.deleteOnExit();
            try(Cursor cursor0 = d0.getContentResolver().query(uri0, new String[]{"_display_name"}, null, null, null)) {
                if(cursor0 == null) {
                label_16:
                    s = null;
                }
                else {
                    if(cursor0.moveToFirst() && cursor0.getColumnCount() >= 1) {
                        s = n.n(cursor0.getString(0));
                        goto label_19;
                    }
                    goto label_16;
                }
            label_19:
                String s1 = n.j(d0, uri0);
                if(s == null) {
                    Log.w("FileUtils", "Cannot get file name for " + uri0);
                    if(s1 == null) {
                        s1 = ".jpg";
                    }
                    s = "image_picker" + s1;
                }
                else if(s1 != null) {
                    StringBuilder stringBuilder0 = new StringBuilder();
                    int v = s.lastIndexOf(46);
                    if(v >= 0) {
                        s = s.substring(0, v);
                    }
                    stringBuilder0.append(s);
                    stringBuilder0.append(s1);
                    s = stringBuilder0.toString();
                }
                File file1 = n.m(new File(file0, s).getPath(), file0.getCanonicalPath());
                try(FileOutputStream fileOutputStream0 = new FileOutputStream(file1)) {
                    byte[] arr_b = new byte[0x1000];
                    int v1;
                    while((v1 = inputStream0.read(arr_b)) != -1) {
                        fileOutputStream0.write(arr_b, 0, v1);
                    }
                    fileOutputStream0.flush();
                    return file1.getPath();
                }
            }
        }
        catch(IOException | SecurityException | IllegalArgumentException unused_ex) {
            return null;
        }
    }

    public static String[] l(Context context0, String s) {
        ZipFile zipFile0;
        Pattern pattern0 = Pattern.compile(("lib" + File.separatorChar + "([^\\" + File.separatorChar + "]*)" + File.separatorChar + s));
        HashSet hashSet0 = new HashSet();
        String[] arr_s = n.o(context0);
        for(int v = 0; v < arr_s.length; ++v) {
            String s1 = arr_s[v];
            try {
                zipFile0 = new ZipFile(new File(s1), 1);
            }
            catch(IOException unused_ex) {
                continue;
            }
            Enumeration enumeration0 = zipFile0.entries();
            while(enumeration0.hasMoreElements()) {
                Matcher matcher0 = pattern0.matcher(((ZipEntry)enumeration0.nextElement()).getName());
                if(matcher0.matches()) {
                    hashSet0.add(matcher0.group(1));
                }
            }
        }
        return (String[])hashSet0.toArray(new String[hashSet0.size()]);
    }

    public static File m(String s, String s1) {
        File file0 = new File(s);
        if(!file0.getCanonicalPath().startsWith(s1)) {
            throw new IllegalArgumentException("Trying to open path outside of the expected directory. File: " + file0.getCanonicalPath() + " was expected to be within directory: " + s1 + ".");
        }
        return file0;
    }

    public static String n(String s) {
        if(s == null) {
            return null;
        }
        String[] arr_s = s.split("/");
        String s1 = arr_s[arr_s.length - 1];
        for(int v = 0; v < 2; ++v) {
            s1 = s1.replace(new String[]{"..", "/"}[v], "_");
        }
        return s1;
    }

    public static String[] o(Context context0) {
        ApplicationInfo applicationInfo0 = context0.getApplicationInfo();
        String[] arr_s = applicationInfo0.splitSourceDirs;
        if(arr_s != null && arr_s.length != 0) {
            String[] arr_s1 = new String[arr_s.length + 1];
            arr_s1[0] = applicationInfo0.sourceDir;
            System.arraycopy(arr_s, 0, arr_s1, 1, arr_s.length);
            return arr_s1;
        }
        return new String[]{applicationInfo0.sourceDir};
    }

    @Override  // c1.n
    public void onMethodCall(m m0, o o0) {
        if(this.i != 5) {
            ((l)o0).b(null);
            return;
        }
        ((l)o0).b(null);
    }
}

