package org.apache.tika.metadata;

public interface PagedText {
    public static final Property N_PAGES;

    static {
        PagedText.N_PAGES = Property.internalInteger("xmpTPg:NPages");
    }
}

