package org.apache.tika.metadata;

public interface Epub {
    public static final String EPUB_PREFIX = "epub:";
    public static final Property RENDITION_LAYOUT;
    public static final Property VERSION;

    static {
        Epub.RENDITION_LAYOUT = Property.externalClosedChoise("epub:rendition:layout", new String[]{"pre-paginated", "reflowable"});
        Epub.VERSION = Property.externalText("epub:version");
    }
}

