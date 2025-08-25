package org.apache.tika.extractor;

import org.apache.tika.metadata.Metadata;

public interface EmbeddedBytesSelector {
    public static class AcceptAll implements EmbeddedBytesSelector {
        @Override  // org.apache.tika.extractor.EmbeddedBytesSelector
        public boolean select(Metadata metadata0) {
            return true;
        }
    }

    public static final EmbeddedBytesSelector ACCEPT_ALL;

    static {
        EmbeddedBytesSelector.ACCEPT_ALL = new AcceptAll();
    }

    boolean select(Metadata arg1);
}

