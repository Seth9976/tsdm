package f;

import G.J;
import G0.j;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.os.Build.VERSION;
import android.provider.MediaStore;
import z1.i;

public final class a extends android.support.v4.media.session.a {
    public final int b;

    public a(int v) {
        this.b = v;
        if(v <= 1) {
            throw new IllegalArgumentException("Max items must be higher than 1");
        }
    }

    public final Intent W(Activity activity0, j j0) {
        i.e(activity0, "context");
        boolean z = Build.VERSION.SDK_INT >= 33 || Build.VERSION.SDK_INT >= 30 && J.C() >= 2;
        int v = this.b;
        if(z) {
            Intent intent0 = new Intent("android.provider.action.PICK_IMAGES");
            intent0.setType(b.a.L(((f)j0.b)));
            int v1 = Math.min(v, j0.a);
            if(v1 <= 1 || v1 > MediaStore.getPickImagesMaxLimit()) {
                throw new IllegalArgumentException("Max items must be greater than 1 and lesser than or equal to MediaStore.getPickImagesMaxLimit()");
            }
            intent0.putExtra("android.provider.extra.PICK_IMAGES_MAX", v1);
            ((b)j0.c).getClass();
            intent0.putExtra("android.provider.extra.PICK_IMAGES_LAUNCH_TAB", 1);
            intent0.putExtra("android.provider.extra.PICK_IMAGES_IN_ORDER", false);
            return intent0;
        }
        if(b.a.H(activity0) != null) {
            ResolveInfo resolveInfo0 = b.a.H(activity0);
            if(resolveInfo0 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            ActivityInfo activityInfo0 = resolveInfo0.activityInfo;
            Intent intent1 = new Intent("androidx.activity.result.contract.action.PICK_IMAGES");
            intent1.setClassName(activityInfo0.applicationInfo.packageName, activityInfo0.name);
            intent1.setType(b.a.L(((f)j0.b)));
            int v2 = Math.min(v, j0.a);
            if(v2 <= 1) {
                throw new IllegalArgumentException("Max items must be greater than 1");
            }
            intent1.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_MAX", v2);
            ((b)j0.c).getClass();
            intent1.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_LAUNCH_TAB", 1);
            intent1.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_IN_ORDER", false);
            return intent1;
        }
        Intent intent2 = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent2.setType(b.a.L(((f)j0.b)));
        intent2.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        if(intent2.getType() == null) {
            intent2.setType("*/*");
            intent2.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
        }
        return intent2;
    }
}

