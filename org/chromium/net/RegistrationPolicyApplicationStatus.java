package org.chromium.net;

import m3.i;
import org.chromium.base.ApplicationStatus;

public class RegistrationPolicyApplicationStatus extends RegistrationPolicy {
    private boolean mDestroyed;

    @Override  // org.chromium.net.NetworkChangeNotifierAutoDetect$RegistrationPolicy
    public void destroy() {
        if(this.mDestroyed) {
            return;
        }
        i i0 = ApplicationStatus.c;
        if(i0 != null) {
            i0.k(this);
        }
        this.mDestroyed = true;
    }

    @Override  // org.chromium.net.NetworkChangeNotifierAutoDetect$RegistrationPolicy
    public void init(NetworkChangeNotifierAutoDetect networkChangeNotifierAutoDetect0) {
        super.init(networkChangeNotifierAutoDetect0);
        if(ApplicationStatus.c == null) {
            ApplicationStatus.c = new i();
        }
        ApplicationStatus.c.d(this);
        this.onApplicationStateChange(0);
    }

    public void onApplicationStateChange(int v) {
        if(ApplicationStatus.hasVisibleActivities()) {
            this.register();
            return;
        }
        this.unregister();
    }
}

