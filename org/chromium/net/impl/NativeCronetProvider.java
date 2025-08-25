package org.chromium.net.impl;

import android.content.Context;
import java.util.Arrays;
import org.chromium.build.annotations.UsedByReflection;
import org.chromium.net.CronetEngine.Builder;
import org.chromium.net.CronetProvider;

public class NativeCronetProvider extends CronetProvider {
    @UsedByReflection
    public NativeCronetProvider(Context context0) {
        super(context0);
    }

    @Override  // org.chromium.net.CronetProvider
    public Builder createBuilder() {
        return new org.chromium.net.ExperimentalCronetEngine.Builder(new NativeCronetEngineBuilderWithLibraryLoaderImpl(this.mContext));
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 == this || object0 instanceof NativeCronetProvider && this.mContext.equals(((NativeCronetProvider)object0).mContext);
    }

    @Override  // org.chromium.net.CronetProvider
    public String getName() {
        return "App-Packaged-Cronet-Provider";
    }

    @Override  // org.chromium.net.CronetProvider
    public String getVersion() {
        return "113.0.5672.61";
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(new Object[]{NativeCronetProvider.class, this.mContext});
    }

    @Override  // org.chromium.net.CronetProvider
    public boolean isEnabled() {
        return true;
    }
}

