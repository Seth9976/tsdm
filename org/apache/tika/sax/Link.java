package org.apache.tika.sax;

public class Link {
    private final String rel;
    private final String text;
    private final String title;
    private final String type;
    private final String uri;

    public Link(String s, String s1, String s2, String s3) {
        this.type = s;
        this.uri = s1;
        this.title = s2;
        this.text = s3;
        this.rel = "";
    }

    public Link(String s, String s1, String s2, String s3, String s4) {
        this.type = s;
        this.uri = s1;
        this.title = s2;
        this.text = s3;
        this.rel = s4;
    }

    public String getRel() {
        return this.rel;
    }

    public String getText() {
        return this.text;
    }

    public String getTitle() {
        return this.title;
    }

    public String getType() {
        return this.type;
    }

    public String getUri() {
        return this.uri;
    }

    public boolean isAnchor() {
        return "a".equals(this.type);
    }

    public boolean isIframe() {
        return "iframe".equals(this.type);
    }

    public boolean isImage() {
        return "img".equals(this.type);
    }

    public boolean isLink() {
        return "link".equals(this.type);
    }

    public boolean isScript() {
        return "script".equals(this.type);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        if(this.isImage()) {
            stringBuilder0.append("<img src=\"");
            stringBuilder0.append(this.uri);
            if(this.title != null && this.title.length() > 0) {
                stringBuilder0.append("\" title=\"");
                stringBuilder0.append(this.title);
            }
            if(this.text != null && this.text.length() > 0) {
                stringBuilder0.append("\" alt=\"");
                stringBuilder0.append(this.text);
            }
            stringBuilder0.append("\"/>");
            return stringBuilder0.toString();
        }
        stringBuilder0.append("<");
        stringBuilder0.append(this.type);
        stringBuilder0.append(" href=\"");
        stringBuilder0.append(this.uri);
        if(this.title != null && this.title.length() > 0) {
            stringBuilder0.append("\" title=\"");
            stringBuilder0.append(this.title);
        }
        if(this.rel != null && this.rel.length() > 0) {
            stringBuilder0.append("\" rel=\"");
            stringBuilder0.append(this.rel);
        }
        stringBuilder0.append("\">");
        stringBuilder0.append(this.text);
        stringBuilder0.append("</");
        stringBuilder0.append(this.type);
        stringBuilder0.append(">");
        return stringBuilder0.toString();
    }
}

