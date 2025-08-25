package org.apache.tika.metadata;

public interface Rendering {
    public static final Property RENDERED_BY = null;
    public static final Property RENDERED_MS = null;
    public static final String RENDERING_PREFIX = "rendering:";

    static {
        Rendering.RENDERED_BY = Property.externalTextBag("rendering:Rendered-By");
        Rendering.RENDERED_MS = Property.externalReal("rendering:rendering-time-ms");
    }
}

