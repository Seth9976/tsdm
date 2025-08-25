package org.apache.tika.config;

import d2.b;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.Map;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.apache.tika.exception.TikaConfigException;
import org.apache.tika.parser.multiple.AbstractMultipleParser.MetadataPolicy;
import org.apache.tika.utils.XMLReaderUtils;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class Param implements Serializable {
    private static final String CLASS = "class";
    private static final String LIST = "list";
    private static final String MAP = "map";
    private Object actualValue;
    private static final Map map;
    private String name;
    private static final Map reverseMap;
    private Class type;
    private final List valueStrings;
    private static final Map wellKnownMap;

    static {
        HashMap hashMap0 = new HashMap();
        Param.map = hashMap0;
        Param.reverseMap = new HashMap();
        Param.wellKnownMap = new HashMap();
        hashMap0.put(Boolean.class, "bool");
        hashMap0.put(String.class, "string");
        hashMap0.put(Byte.class, "byte");
        hashMap0.put(Short.class, "short");
        hashMap0.put(Integer.class, "int");
        hashMap0.put(Long.class, "long");
        hashMap0.put(BigInteger.class, "bigint");
        hashMap0.put(Float.class, "float");
        hashMap0.put(Double.class, "double");
        hashMap0.put(File.class, "file");
        hashMap0.put(URI.class, "uri");
        hashMap0.put(URL.class, "url");
        hashMap0.put(ArrayList.class, "list");
        hashMap0.put(Map.class, "map");
        for(Object object0: hashMap0.entrySet()) {
            Class class0 = (Class)((Map.Entry)object0).getKey();
            Param.reverseMap.put("int", class0);
        }
        Param.wellKnownMap.put("metadataPolicy", MetadataPolicy.class);
    }

    public Param() {
        this.valueStrings = new ArrayList();
    }

    public Param(String s, Class class0, Object object0) {
        ArrayList arrayList0 = new ArrayList();
        this.valueStrings = arrayList0;
        this.name = s;
        this.type = class0;
        this.actualValue = object0;
        Class class1 = object0.getClass();
        if(List.class.isAssignableFrom(class1)) {
            arrayList0.addAll(((List)object0));
        }
        else {
            Class class2 = object0.getClass();
            if(!Map.class.isAssignableFrom(class2)) {
                arrayList0.add(object0.toString());
            }
        }
        if(this.type == null) {
            this.type = (Class)Param.wellKnownMap.get(s);
        }
    }

    public Param(String s, Object object0) {
        this(s, object0.getClass(), object0);
    }

    private static Class classFromType(String s) {
        Map map0 = Param.reverseMap;
        if(map0.containsKey(s)) {
            return (Class)map0.get(s);
        }
        try {
            return Class.forName(s);
        }
        catch(ClassNotFoundException classNotFoundException0) {
            throw new RuntimeException(classNotFoundException0);
        }
    }

    public String getName() {
        return this.name;
    }

    public Class getType() {
        return this.type;
    }

    public String getTypeString() {
        Class class0 = this.type;
        if(class0 == null) {
            return null;
        }
        if(List.class.isAssignableFrom(class0)) {
            return "list";
        }
        return Param.map.containsKey(this.type) ? ((String)Param.map.get(this.type)) : this.type.getName();
    }

    private static Object getTypedValue(Class class0, String s) {
        try {
            if(!class0.isEnum()) {
                Constructor constructor0 = class0.getConstructor(String.class);
                constructor0.setAccessible(true);
                return constructor0.newInstance(s);
            }
            return Enum.valueOf(class0, s);
        }
        catch(NoSuchMethodException noSuchMethodException0) {
            throw new RuntimeException(class0 + " doesnt have a constructor that takes String arg", noSuchMethodException0);
        }
        catch(IllegalAccessException | InstantiationException | InvocationTargetException exception0) {
            throw new RuntimeException(exception0);
        }
    }

    public Object getValue() {
        return this.actualValue;
    }

    public static Param load(InputStream inputStream0) {
        return Param.load(XMLReaderUtils.getDocumentBuilder().parse(inputStream0).getFirstChild());
    }

    public static Param load(Node node0) {
        Class class0;
        Node node1 = node0.getAttributes().getNamedItem("name");
        Node node2 = node0.getAttributes().getNamedItem("type");
        Node node3 = node0.getAttributes().getNamedItem("value");
        Node node4 = node0.getAttributes().getNamedItem("class");
        if(node4 == null) {
            class0 = null;
        }
        else {
            try {
                class0 = Class.forName(node4.getTextContent());
            }
            catch(ClassNotFoundException classNotFoundException0) {
                throw new TikaConfigException(b.j("can\'t find class: ", node4.getTextContent()), classNotFoundException0);
            }
        }
        Node node5 = node0.getFirstChild();
        if(node5 instanceof NodeList && node3 != null) {
            throw new TikaConfigException("can\'t specify a value attr _and_ a node list");
        }
        if(node3 == null || node5 != null && node5.getTextContent() != null) {
            node3 = node5;
        }
        Param param0 = new Param();
        String s = node1.getTextContent();
        param0.name = s;
        if(node2 == null) {
            Class class1 = (Class)Param.wellKnownMap.get(s);
            param0.type = class1;
            if(class1 == null) {
                param0.type = class0;
            }
            if(param0.type == null) {
                throw new TikaConfigException(b.j("Must specify a \"type\" in: ", node0.getLocalName()));
            }
        }
        else {
            if("class".equals(node2.getTextContent())) {
                if(node4 == null) {
                    throw new TikaConfigException("must specify a class attribute if type=\"class\"");
                }
                param0.setType(class0);
                goto label_31;
            }
            param0.setTypeString(node2.getTextContent());
        }
    label_31:
        if(class0 != null) {
            Param.loadObject(param0, node0, class0);
            return param0;
        }
        if(List.class.isAssignableFrom(param0.type)) {
            Param.loadList(param0, node0);
            return param0;
        }
        if(Map.class.isAssignableFrom(param0.type)) {
            Param.loadMap(param0, node0);
            return param0;
        }
        String s1 = node3 == null ? "" : node3.getTextContent();
        param0.actualValue = Param.getTypedValue(param0.type, s1);
        param0.valueStrings.add(s1);
        return param0;
    }

    private static void loadList(Param param0, Node node0) {
        Node node1 = node0.getFirstChild();
        param0.actualValue = new ArrayList();
        while(node1 != null) {
            if(node1.getNodeType() == 1) {
                Class class0 = Param.classFromType(node1.getLocalName());
                ((List)param0.actualValue).add(Param.getTypedValue(class0, node1.getTextContent()));
                String s = node1.getTextContent();
                param0.valueStrings.add(s);
            }
            node1 = node1.getNextSibling();
        }
    }

    private static void loadMap(Param param0, Node node0) {
        String s1;
        String s;
        Node node1 = node0.getFirstChild();
        param0.actualValue = new HashMap();
        while(node1 != null) {
            if(node1.getNodeType() == 1) {
                if(node1.getAttributes().getNamedItem("key") == null) {
                    s = node1.getLocalName();
                    s1 = node1.getTextContent();
                }
                else {
                    s = node1.getAttributes().getNamedItem("key").getNodeValue();
                    s1 = node1.getAttributes().getNamedItem("value") == null ? node1.getTextContent() : node1.getAttributes().getNamedItem("value").getNodeValue();
                }
                if(((Map)param0.actualValue).containsKey(s)) {
                    throw new TikaConfigException("Duplicate keys are not allowed: " + s);
                }
                ((Map)param0.actualValue).put(s, s1);
            }
            node1 = node1.getNextSibling();
        }
    }

    private static void loadObject(Param param0, Node node0, Class class0) {
        Method method0;
        try {
            param0.actualValue = class0.getDeclaredConstructor().newInstance();
        }
        catch(InstantiationException | IllegalAccessException | NoSuchMethodException | InvocationTargetException instantiationException0) {
            throw new TikaConfigException("can\'t build class: " + class0, instantiationException0);
        }
        NodeList nodeList0 = node0.getChildNodes();
        for(int v = 0; v < nodeList0.getLength(); ++v) {
            Node node1 = nodeList0.item(v);
            if("params".equals(node1.getLocalName())) {
                NodeList nodeList1 = node1.getChildNodes();
                for(int v1 = 0; v1 < nodeList1.getLength(); ++v1) {
                    if("param".equals(nodeList1.item(v1).getLocalName())) {
                        Param param1 = Param.load(nodeList1.item(v1));
                        String s = b.e("set", param1.getName().substring(0, 1).toUpperCase(Locale.US), param1.getName().substring(1));
                        try {
                            method0 = param0.actualValue.getClass().getMethod(s, param1.getType());
                        }
                        catch(NoSuchMethodException noSuchMethodException0) {
                            throw new TikaConfigException("can\'t find method: " + s, noSuchMethodException0);
                        }
                        try {
                            method0.invoke(param0.actualValue, param1.getValue());
                        }
                        catch(IllegalAccessException | InvocationTargetException illegalAccessException0) {
                            throw new TikaConfigException("can\'t set param value: " + param1.getName(), illegalAccessException0);
                        }
                    }
                }
            }
        }
    }

    public void save(OutputStream outputStream0) {
        Document document0 = XMLReaderUtils.getDocumentBuilder().newDocument();
        Element element0 = document0.createElement("param");
        document0.appendChild(element0);
        this.save(document0, element0);
        XMLReaderUtils.getTransformer().transform(new DOMSource(element0), new StreamResult(outputStream0));
    }

    public void save(Document document0, Node node0) {
        if(!(node0 instanceof Element)) {
            throw new IllegalArgumentException("Not an Element : " + node0);
        }
        ((Element)node0).setAttribute("name", this.getName());
        ((Element)node0).setAttribute("type", this.getTypeString());
        Class class0 = this.actualValue.getClass();
        if(List.class.isAssignableFrom(class0)) {
            for(int v = 0; v < this.valueStrings.size(); ++v) {
                String s = (String)this.valueStrings.get(v);
                Class class1 = ((List)this.actualValue).get(v).getClass();
                Element element0 = document0.createElement(((String)Param.map.get(class1)));
                element0.setTextContent(s);
                ((Element)node0).appendChild(element0);
            }
            return;
        }
        Class class2 = this.actualValue.getClass();
        if(Map.class.isAssignableFrom(class2)) {
            for(Object object0: ((Map)this.actualValue).keySet()) {
                String s1 = (String)((Map)this.actualValue).get(((String)object0));
                Element element1 = document0.createElement(((String)object0));
                element1.setTextContent(s1);
                ((Element)node0).appendChild(element1);
            }
            return;
        }
        ((Element)node0).setTextContent(((String)this.valueStrings.get(0)));
    }

    public void setName(String s) {
        this.name = s;
    }

    public void setType(Class class0) {
        this.type = class0;
    }

    public void setTypeString(String s) {
        if(s != null && !s.isEmpty()) {
            this.type = Param.classFromType(s);
            this.actualValue = null;
        }
    }

    @Override
    public String toString() {
        return "Param{name=\'" + this.name + "\', valueStrings=\'" + this.valueStrings + "\', actualValue=" + this.actualValue + "}";
    }
}

