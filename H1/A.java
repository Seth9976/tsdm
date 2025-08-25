package h1;

import E1.C;
import U.h;
import Z.n;
import android.app.Activity;
import android.content.SharedPreferences.Editor;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory.Options;
import android.graphics.BitmapFactory;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;

public final class a {
    public final Activity a;

    public a(Activity activity0) {
        this.a = activity0;
    }

    public a(Activity activity0, n n0) {
        this.a = activity0;
    }

    public String a(String s, Double double0, Double double1, int v) {
        int v4;
        double f8;
        double f7;
        double f5;
        double f4;
        BitmapFactory.Options bitmapFactory$Options0 = new BitmapFactory.Options();
        bitmapFactory$Options0.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(s, bitmapFactory$Options0);
        float f = (float)bitmapFactory$Options0.outWidth;
        float f1 = (float)bitmapFactory$Options0.outHeight;
        C.k(f, "width");
        C.k(f1, "height");
        if(f != -1.0f && f1 != -1.0f && (double0 != null || double1 != null || v < 100)) {
            try {
                String[] arr_s = s.split("/");
                String s1 = arr_s[arr_s.length - 1];
                double f2 = ((double)f) / ((double)f1);
                double f3 = double0 == null ? Math.min(f, Math.round(((double)double0))) : ((double)f);
                if(double1 == null) {
                    f4 = f3;
                    f5 = (double)f1;
                }
                else {
                    f4 = f3;
                    f5 = Math.min(f1, Math.round(((double)double1)));
                }
                if(double0 != null && ((double)double0) < ((double)f) || double1 != null && ((double)double1) < ((double)f1)) {
                    double f6 = f4 / f2;
                    if(f6 <= f5) {
                        f7 = (double)Math.round(f6);
                        f8 = f4;
                    }
                    else {
                        f7 = f5;
                        f8 = (double)Math.round(f5 * f2);
                    }
                }
                else {
                    f7 = f5;
                    f8 = f4;
                }
                C.k(((float)f8), "width");
                C.k(((float)f7), "height");
                BitmapFactory.Options bitmapFactory$Options1 = new BitmapFactory.Options();
                int v1 = bitmapFactory$Options1.outHeight;
                int v2 = bitmapFactory$Options1.outWidth;
                if(v1 <= ((int)(((float)f7))) && v2 <= ((int)(((float)f8)))) {
                    v4 = 1;
                }
                else {
                    int v3;
                    for(v3 = 1; v1 / 2 / v3 >= ((int)(((float)f7))) && v2 / 2 / v3 >= ((int)(((float)f8))); v3 *= 2) {
                    }
                    v4 = v3;
                }
                bitmapFactory$Options1.inSampleSize = v4;
                Bitmap bitmap0 = BitmapFactory.decodeFile(s, bitmapFactory$Options1);
                if(bitmap0 == null) {
                    return s;
                }
                File file0 = this.b(bitmap0, ((double)(((float)f8))), ((double)(((float)f7))), v, s1);
                String s2 = file0.getPath();
                try {
                    n.f(new h(s), new h(s2));
                }
                catch(Exception exception0) {
                    Log.e("ImageResizer", "Error preserving Exif data on selected image: " + exception0);
                }
                return file0.getPath();
            }
            catch(IOException iOException0) {
                throw new RuntimeException(iOException0);
            }
        }
        return s;
    }

    public File b(Bitmap bitmap0, Double double0, Double double1, int v, String s) {
        Bitmap bitmap1 = Bitmap.createScaledBitmap(bitmap0, double0.intValue(), double1.intValue(), false);
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        boolean z = bitmap1.hasAlpha();
        if(z) {
            Log.d("ImageResizer", "image_picker: compressing is not supported for type PNG. Returning the image with original quality");
        }
        bitmap1.compress((z ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG), v, byteArrayOutputStream0);
        File file0 = new File(this.a.getCacheDir(), "/scaled_" + s);
        if(!file0.getParentFile().exists()) {
            file0.getParentFile().mkdirs();
        }
        FileOutputStream fileOutputStream0 = new FileOutputStream(file0);
        fileOutputStream0.write(byteArrayOutputStream0.toByteArray());
        fileOutputStream0.close();
        return file0;
    }

    public void c(ArrayList arrayList0, String s, String s1) {
        SharedPreferences.Editor sharedPreferences$Editor0 = this.a.getSharedPreferences("flutter_image_picker_shared_preference", 0).edit();
        if(arrayList0 != null) {
            sharedPreferences$Editor0.putStringSet("flutter_image_picker_image_path", new HashSet(arrayList0));
        }
        if(s != null) {
            sharedPreferences$Editor0.putString("flutter_image_picker_error_code", s);
        }
        if(s1 != null) {
            sharedPreferences$Editor0.putString("flutter_image_picker_error_message", s1);
        }
        sharedPreferences$Editor0.apply();
    }
}

