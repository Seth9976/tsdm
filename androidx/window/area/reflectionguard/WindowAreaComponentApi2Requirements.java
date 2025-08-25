package androidx.window.area.reflectionguard;

import android.app.Activity;
import androidx.window.extensions.core.util.function.Consumer;

public interface WindowAreaComponentApi2Requirements {
    void addRearDisplayStatusListener(Consumer arg1);

    void endRearDisplaySession();

    void removeRearDisplayStatusListener(Consumer arg1);

    void startRearDisplaySession(Activity arg1, Consumer arg2);
}

