package org.apache.tika.sax;

class LinkBuilder {
    private String rel;
    private final StringBuilder text;
    private String title;
    private final String type;
    private String uri;

    public LinkBuilder(String s) {
        this.text = new StringBuilder();
        this.uri = "";
        this.title = "";
        this.rel = "";
        this.type = s;
    }

    public void characters(char[] arr_c, int v, int v1) {
        this.text.append(arr_c, v, v1);
    }

    public Link getLink() {
        return this.getLink(false);
    }

    public Link getLink(boolean z) {
        String s = this.text.toString();
        if(z) {
            s = s.replaceAll("\\s+", " ").trim();
        }
        return new Link(this.type, this.uri, this.title, s, this.rel);
    }

    public String getType() {
        return this.type;
    }

    public void setRel(String s) {
        if(s != null) {
            this.rel = s;
            return;
        }
        this.rel = "";
    }

    public void setTitle(String s) {
        if(s != null) {
            this.title = s;
            return;
        }
        this.title = "";
    }

    public void setURI(String s) {
        if(s != null) {
            this.uri = s;
            return;
        }
        this.uri = "";
    }
}

