package org.chromium.net;

public class RegistrationPolicyAlwaysRegister extends RegistrationPolicy {
    @Override  // org.chromium.net.NetworkChangeNotifierAutoDetect$RegistrationPolicy
    public void destroy() {
    }

    @Override  // org.chromium.net.NetworkChangeNotifierAutoDetect$RegistrationPolicy
    public void init(NetworkChangeNotifierAutoDetect networkChangeNotifierAutoDetect0) {
        super.init(networkChangeNotifierAutoDetect0);
        this.register();
    }
}

