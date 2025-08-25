package org.chromium.net.impl;

import android.content.Context;
import org.chromium.net.ICronetEngineBuilder;

public class NativeCronetEngineBuilderWithLibraryLoaderImpl extends NativeCronetEngineBuilderImpl {
    private LibraryLoader mLibraryLoader;

    public NativeCronetEngineBuilderWithLibraryLoaderImpl(Context context0) {
        super(context0);
    }

    @Override  // org.chromium.net.impl.CronetEngineBuilderImpl
    public LibraryLoader libraryLoader() {
        return this.mLibraryLoader;
    }

    @Override  // org.chromium.net.impl.NativeCronetEngineBuilderImpl
    public ICronetEngineBuilder setLibraryLoader(org.chromium.net.CronetEngine.Builder.LibraryLoader cronetEngine$Builder$LibraryLoader0) {
        return this.setLibraryLoader(cronetEngine$Builder$LibraryLoader0);
    }

    @Override  // org.chromium.net.impl.CronetEngineBuilderImpl
    public CronetEngineBuilderImpl setLibraryLoader(org.chromium.net.CronetEngine.Builder.LibraryLoader cronetEngine$Builder$LibraryLoader0) {
        this.mLibraryLoader = new LibraryLoader(cronetEngine$Builder$LibraryLoader0);
        return this;
    }
}

