package f;

import G.J;
import G0.j;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.os.Build.VERSION;
import android.support.v4.media.session.a;
import z1.i;

public final class g extends a {
    public final Intent W(Activity activity0, j j0) {
        i.e(activity0, "context");
        if(Build.VERSION.SDK_INT >= 33 || Build.VERSION.SDK_INT >= 30 && J.C() >= 2) {
            Intent intent0 = new Intent("android.provider.action.PICK_IMAGES");
            intent0.setType(b.a.L(((f)j0.b)));
            ((b)j0.c).getClass();
            intent0.putExtra("android.provider.extra.PICK_IMAGES_LAUNCH_TAB", 1);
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
            ((b)j0.c).getClass();
            intent1.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_LAUNCH_TAB", 1);
            return intent1;
        }
        Intent intent2 = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent2.setType(b.a.L(((f)j0.b)));
        if(intent2.getType() == null) {
            intent2.setType("*/*");
            intent2.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
        }
        return intent2;
    }
}

