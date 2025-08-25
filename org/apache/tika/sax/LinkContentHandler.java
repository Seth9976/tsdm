package org.apache.tika.sax;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;

public class LinkContentHandler extends DefaultHandler {
    private final LinkedList builderStack;
    private final boolean collapseWhitespaceInAnchor;
    private final List links;

    public LinkContentHandler() {
        this(false);
    }

    public LinkContentHandler(boolean z) {
        this.builderStack = new LinkedList();
        this.links = new ArrayList();
        this.collapseWhitespaceInAnchor = z;
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void characters(char[] arr_c, int v, int v1) {
        for(Object object0: this.builderStack) {
            ((LinkBuilder)object0).characters(arr_c, v, v1);
        }
    }

    // 去混淆评级： 低(20)
    @Override  // org.xml.sax.helpers.DefaultHandler
    public void endElement(String s, String s1, String s2) {
        if(!this.builderStack.isEmpty() && "http://www.w3.org/1999/xhtml".equals(s) && ("a".equals(s1) || "img".equals(s1) || "link".equals(s1) || "script".equals(s1) || "iframe".equals(s1)) && ((LinkBuilder)this.builderStack.getFirst()).getType().equals(s1)) {
            Link link0 = ((LinkBuilder)this.builderStack.removeFirst()).getLink(this.collapseWhitespaceInAnchor);
            this.links.add(link0);
        }
    }

    public List getLinks() {
        return this.links;
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void ignorableWhitespace(char[] arr_c, int v, int v1) {
        this.characters(arr_c, v, v1);
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void startElement(String s, String s1, String s2, Attributes attributes0) {
        if("http://www.w3.org/1999/xhtml".equals(s)) {
            if("a".equals(s1)) {
                LinkBuilder linkBuilder0 = new LinkBuilder("a");
                linkBuilder0.setURI(attributes0.getValue("", "href"));
                linkBuilder0.setTitle(attributes0.getValue("", "title"));
                linkBuilder0.setRel(attributes0.getValue("", "rel"));
                this.builderStack.addFirst(linkBuilder0);
                return;
            }
            if("link".equals(s1)) {
                LinkBuilder linkBuilder1 = new LinkBuilder("link");
                linkBuilder1.setURI(attributes0.getValue("", "href"));
                linkBuilder1.setRel(attributes0.getValue("", "rel"));
                this.builderStack.addFirst(linkBuilder1);
                return;
            }
            if(!"script".equals(s1)) {
                if("iframe".equals(s1)) {
                    LinkBuilder linkBuilder3 = new LinkBuilder("iframe");
                    linkBuilder3.setURI(attributes0.getValue("", "src"));
                    this.builderStack.addFirst(linkBuilder3);
                    return;
                }
                if("img".equals(s1)) {
                    LinkBuilder linkBuilder4 = new LinkBuilder("img");
                    linkBuilder4.setURI(attributes0.getValue("", "src"));
                    linkBuilder4.setTitle(attributes0.getValue("", "title"));
                    linkBuilder4.setRel(attributes0.getValue("", "rel"));
                    this.builderStack.addFirst(linkBuilder4);
                    String s3 = attributes0.getValue("", "alt");
                    if(s3 != null) {
                        char[] arr_c = s3.toCharArray();
                        this.characters(arr_c, 0, arr_c.length);
                    }
                }
            }
            else if(attributes0.getValue("", "src") != null) {
                LinkBuilder linkBuilder2 = new LinkBuilder("script");
                linkBuilder2.setURI(attributes0.getValue("", "src"));
                this.builderStack.addFirst(linkBuilder2);
            }
        }
    }
}

