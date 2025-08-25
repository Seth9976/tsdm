package org.apache.tika.parser.external;

import d2.b;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.regex.Pattern;
import org.apache.tika.exception.TikaException;
import org.apache.tika.mime.MediaType;
import org.apache.tika.mime.MimeTypeException;
import org.apache.tika.utils.XMLReaderUtils;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

public final class ExternalParsersConfigReader implements ExternalParsersConfigReaderMetKeys {
    private static String getString(Element element0) {
        StringBuilder stringBuilder0 = new StringBuilder();
        NodeList nodeList0 = element0.getChildNodes();
        for(int v = 0; v < nodeList0.getLength(); ++v) {
            Node node0 = nodeList0.item(v);
            if(node0.getNodeType() == 3) {
                stringBuilder0.append(node0.getNodeValue());
            }
        }
        return stringBuilder0.toString();
    }

    public static List read(InputStream inputStream0) {
        try {
            return ExternalParsersConfigReader.read(XMLReaderUtils.getDocumentBuilder().parse(new InputSource(inputStream0)));
        }
        catch(SAXException sAXException0) {
            throw new TikaException("Invalid parser configuration", sAXException0);
        }
    }

    public static List read(Document document0) {
        return ExternalParsersConfigReader.read(document0.getDocumentElement());
    }

    public static List read(Element element0) {
        List list0 = new ArrayList();
        if(element0 == null || !element0.getTagName().equals("external-parsers")) {
            throw new MimeTypeException("Not a <external-parsers/> configuration document: " + (element0 == null ? "n/a" : element0.getTagName()));
        }
        NodeList nodeList0 = element0.getChildNodes();
        for(int v = 0; v < nodeList0.getLength(); ++v) {
            Node node0 = nodeList0.item(v);
            if(node0.getNodeType() == 1 && ((Element)node0).getTagName().equals("parser")) {
                ExternalParser externalParser0 = ExternalParsersConfigReader.readParser(((Element)node0));
                if(externalParser0 != null) {
                    ((ArrayList)list0).add(externalParser0);
                }
            }
        }
        return list0;
    }

    private static boolean readCheckTagAndCheck(Element element0) {
        ArrayList arrayList0 = new ArrayList();
        NodeList nodeList0 = element0.getChildNodes();
        String s = null;
        for(int v1 = 0; v1 < nodeList0.getLength(); ++v1) {
            Node node0 = nodeList0.item(v1);
            if(node0.getNodeType() == 1) {
                if(((Element)node0).getTagName().equals("command")) {
                    s = ExternalParsersConfigReader.getString(((Element)node0));
                }
                if(((Element)node0).getTagName().equals("error-codes")) {
                    StringTokenizer stringTokenizer0 = new StringTokenizer(ExternalParsersConfigReader.getString(((Element)node0)), ",");
                    while(stringTokenizer0.hasMoreElements()) {
                        try {
                            arrayList0.add(Integer.parseInt(stringTokenizer0.nextToken()));
                        }
                        catch(NumberFormatException unused_ex) {
                        }
                    }
                }
            }
        }
        if(s != null) {
            String[] arr_s = s.split(" ");
            int v2 = arrayList0.size();
            int[] arr_v = new int[v2];
            for(int v = 0; v < v2; ++v) {
                arr_v[v] = (int)(((Integer)arrayList0.get(v)));
            }
            return ExternalParser.check(arr_s, arr_v);
        }
        return true;
    }

    private static Map readMetadataPatterns(Element element0) {
        Map map0 = new HashMap();
        NodeList nodeList0 = element0.getChildNodes();
        for(int v = 0; v < nodeList0.getLength(); ++v) {
            Node node0 = nodeList0.item(v);
            if(node0.getNodeType() == 1 && ((Element)node0).getTagName().equals("match")) {
                String s = ((Element)node0).getAttribute("key");
                ((HashMap)map0).put(Pattern.compile(ExternalParsersConfigReader.getString(((Element)node0))), s);
            }
        }
        return map0;
    }

    private static Set readMimeTypes(Element element0) {
        Set set0 = new HashSet();
        NodeList nodeList0 = element0.getChildNodes();
        for(int v = 0; v < nodeList0.getLength(); ++v) {
            Node node0 = nodeList0.item(v);
            if(node0.getNodeType() == 1 && ((Element)node0).getTagName().equals("mime-type")) {
                ((HashSet)set0).add(MediaType.parse(ExternalParsersConfigReader.getString(((Element)node0))));
            }
        }
        return set0;
    }

    private static ExternalParser readParser(Element element0) {
        ExternalParser externalParser0 = new ExternalParser();
        NodeList nodeList0 = element0.getChildNodes();
        for(int v = 0; v < nodeList0.getLength(); ++v) {
            Node node0 = nodeList0.item(v);
            if(node0.getNodeType() == 1) {
                String s = ((Element)node0).getTagName();
                s.getClass();
                switch(s) {
                    case "check": {
                        if(!ExternalParsersConfigReader.readCheckTagAndCheck(((Element)node0))) {
                            return null;
                        }
                        break;
                    }
                    case "command": {
                        externalParser0.setCommand(new String[]{ExternalParsersConfigReader.getString(((Element)node0))});
                        break;
                    }
                    case "metadata": {
                        externalParser0.setMetadataExtractionPatterns(ExternalParsersConfigReader.readMetadataPatterns(((Element)node0)));
                        break;
                    }
                    case "mime-types": {
                        externalParser0.setSupportedTypes(ExternalParsersConfigReader.readMimeTypes(((Element)node0)));
                        break;
                    }
                    default: {
                        throw new IllegalArgumentException(b.j("reaction not defined for ", ((Element)node0).getTagName()));
                    }
                }
            }
        }
        return externalParser0;
    }
}

