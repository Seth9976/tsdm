package N0;

import E1.C;
import L0.a;
import M2.n;
import S0.d;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager.NameNotFoundException;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Environment;
import android.provider.MediaStore.Images.Media;
import c1.b;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Paths;
import java.util.HashSet;
import java.util.List;
import m1.h;
import n1.B;
import n1.m;
import o.M0;
import z1.i;

public final class c implements b {
    public final int i;
    public final a j;

    public c(a a0, int v) {
        this.i = v;
        this.j = a0;
        super();
    }

    @Override  // c1.b
    public final void B(Object object0, a a0) {
        List list5;
        List list4;
        List list3;
        List list2;
        List list1;
        List list0;
        switch(this.i) {
            case 0: {
                try {
                    list0 = m.j(this.j.r());
                }
                catch(Throwable throwable2) {
                    list0 = android.support.v4.media.session.a.b(throwable2);
                }
                a0.c(list0);
                return;
            }
            case 1: {
                i.c(object0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object object6 = ((List)object0).get(0);
                i.c(object6, "null cannot be cast to non-null type kotlin.String");
                String s = (String)object6;
                try {
                    this.j.i(s);
                    list1 = m.j(null);
                }
                catch(Throwable throwable3) {
                    list1 = android.support.v4.media.session.a.b(throwable3);
                }
                a0.c(list1);
                return;
            }
            case 2: {
                try {
                    this.j.getClass();
                    list2 = m.j(b.a.v(((Context)this.j.j), M0.a.i));
                }
                catch(Throwable throwable4) {
                    list2 = android.support.v4.media.session.a.b(throwable4);
                }
                a0.c(list2);
                return;
            }
            case 3: {
                i.c(object0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object object7 = ((List)object0).get(0);
                i.c(object7, "null cannot be cast to non-null type kotlin.ByteArray");
                byte[] arr_b1 = (byte[])object7;
                try {
                    this.j.j(arr_b1);
                    list3 = m.j(null);
                }
                catch(Throwable throwable5) {
                    list3 = android.support.v4.media.session.a.b(throwable5);
                }
                a0.c(list3);
                return;
            }
            case 4: {
                try {
                    this.j.getClass();
                    list4 = m.j(b.a.v(((Context)this.j.j), M0.a.j));
                }
                catch(Throwable throwable6) {
                    list4 = android.support.v4.media.session.a.b(throwable6);
                }
                a0.c(list4);
                return;
            }
            case 5: {
                try {
                    this.j.getClass();
                    Intent intent0 = new Intent("android.intent.action.VIEW", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                    intent0.setFlags(0x10000000);
                    ((d)((M0)this.j.q()).j).startActivity(intent0);
                    list5 = m.j(null);
                }
                catch(Throwable throwable7) {
                    list5 = android.support.v4.media.session.a.b(throwable7);
                }
                a0.c(list5);
                return;
            }
            default: {
                i.c(object0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object object1 = ((List)object0).get(0);
                i.c(object1, "null cannot be cast to non-null type kotlin.ByteArray");
                byte[] arr_b = (byte[])object1;
                Object object2 = ((List)object0).get(1);
                i.c(object2, "null cannot be cast to non-null type kotlin.String");
                Object object3 = ((List)object0).get(2);
                i.c(object3, "null cannot be cast to non-null type kotlin.String");
                Object object4 = ((List)object0).get(3);
                i.c(object4, "null cannot be cast to non-null type kotlin.String");
                Object object5 = ((List)object0).get(4);
                n n0 = new n(a0, 1);
                this.j.getClass();
                Z0.b b0 = this.j.q();
                Context context0 = (Context)this.j.j;
                i.e(context0, "context");
                if(BitmapFactory.decodeByteArray(arr_b, 0, arr_b.length) != null) {
                    if(Build.VERSION.SDK_INT >= 29) {
                        ContentResolver contentResolver0 = context0.getContentResolver();
                        ContentValues contentValues0 = new ContentValues();
                        contentValues0.put("_display_name", ((String)object2));
                        contentValues0.put("mime_type", ((String)object4));
                        contentValues0.put("is_pending", 1);
                        if(((String)object5) != null) {
                            contentValues0.put("relative_path", Paths.get(Environment.DIRECTORY_PICTURES, new String[]{((String)object5)}).toString());
                        }
                        Uri uri0 = contentResolver0.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues0);
                        if(uri0 == null) {
                            C.W(n0, "FAILED_TO_INSERT_IMAGE", "Either the underlying content provider returns `null` or the provider crashes.", null);
                            return;
                        }
                        OutputStream outputStream0 = contentResolver0.openOutputStream(uri0);
                        if(outputStream0 == null) {
                            C.W(n0, "SAVE_FAILED", "Could not open the output stream. The provider might have recently crashed.", null);
                            C.Y(contentValues0, contentResolver0, uri0);
                            return;
                        }
                        try {
                            outputStream0.write(arr_b);
                            goto label_40;
                        }
                        catch(Throwable throwable0) {
                            try {
                                B.e(outputStream0, throwable0);
                                throw throwable0;
                            label_40:
                                outputStream0.close();
                                C.Y(contentValues0, contentResolver0, uri0);
                                Throwable throwable1 = h.a(m1.m.a);
                                if(throwable1 != null) {
                                    a0.c(android.support.v4.media.session.a.b(throwable1));
                                    return;
                                }
                                a0.c(m.j(null));
                                return;
                            }
                            catch(IOException iOException0) {
                            }
                        }
                        C.W(n0, "SAVE_FAILED", d2.b.j("Failed to save the image to the gallery: ", iOException0.getMessage()), iOException0.toString());
                        C.Y(contentValues0, contentResolver0, uri0);
                        return;
                    }
                    try {
                        String[] arr_s = context0.getPackageManager().getPackageInfo("kzs.th000.tsdm_client", 0x1000).requestedPermissions;
                        boolean z = false;
                        if(arr_s != null && arr_s.length != 0) {
                            z = n1.i.z("android.permission.WRITE_EXTERNAL_STORAGE", arr_s);
                        }
                    }
                    catch(PackageManager.NameNotFoundException unused_ex) {
                    }
                    if(!z) {
                        C.W(n0, "ANDROID_MANIFEST_NOT_CONFIGURED", "The uses-permission \'android.permission.WRITE_EXTERNAL_STORAGE\' is not declared in AndroidManifest.xml", "The app is running on Android API " + Build.VERSION.SDK_INT + ". Scoped storage was introduced in 29 and is not available on this version.\nWrite to external storage permission is required to save an image to the gallery.");
                        return;
                    }
                    if(m.a(context0, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        m.m(((d)((M0)b0).j), new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 449612150);
                        O0.a a1 = new O0.a(n0, arr_b, ((String)object2), ((String)object5), ((String)object3), ((String)object4), context0, b0);
                        ((HashSet)((M0)b0).l).add(a1);
                        return;
                    }
                    C.Z(arr_b, ((String)object2), ((String)object5), ((String)object3), n0, ((String)object4), context0);
                    return;
                }
                C.W(n0, "INVALID_IMAGE", "The provided image bytes are invalid. Image could not be decoded.", null);
            }
        }
    }
}

