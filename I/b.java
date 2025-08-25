package I;

import android.view.inputmethod.EditorInfo;
import androidx.core.widget.NestedScrollView;

public abstract class b {
    public static void a(NestedScrollView nestedScrollView0, float f) {
        try {
            nestedScrollView0.setFrameContentVelocity(f);
        }
        catch(LinkageError unused_ex) {
        }
    }

    public static void b(EditorInfo editorInfo0) {
        editorInfo0.setStylusHandwritingEnabled(true);
    }
}

