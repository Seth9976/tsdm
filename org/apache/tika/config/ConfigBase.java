package org.apache.tika.config;

import d2.b;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.apache.tika.exception.TikaConfigException;
import org.apache.tika.exception.TikaException;
import org.apache.tika.utils.XMLReaderUtils;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

public abstract class ConfigBase {
    static class SetterClassPair {
        private final Class itemClass;
        private final Method setterMethod;

        public SetterClassPair(Method method0, Class class0) {
            this.setterMethod = method0;
            this.itemClass = class0;
        }

        @Override
        public String toString() {
            return "SetterClassPair{setterMethod=" + this.setterMethod + ", itemClass=" + this.itemClass + "}";
        }
    }

    private static Class[] SUPPORTED_PRIMITIVES;

    static {
        ConfigBase.SUPPORTED_PRIMITIVES = new Class[]{String.class, Boolean.TYPE, Long.TYPE, Integer.TYPE, Double.TYPE, Float.TYPE};
    }

    private static Object buildClass(Node node0, String s, Class class0) {
        String s1 = class0.getName();
        Node node1 = node0.getAttributes().getNamedItem("class");
        if(node1 != null) {
            s1 = node1.getTextContent();
        }
        try {
            Class class1 = Class.forName(s1);
            if(!class0.isAssignableFrom(class1)) {
                throw new TikaConfigException(s + " with class name " + s1 + " must be of type \'" + class0.getName() + "\'");
            }
            return class1.getDeclaredConstructor().newInstance();
        }
        catch(InstantiationException | IllegalAccessException | ClassNotFoundException | NoSuchMethodException | InvocationTargetException instantiationException0) {
        }
        throw new TikaConfigException("problem loading " + s + " with class " + class0.getName(), instantiationException0);
    }

    public static Object buildComposite(String s, Class class0, String s1, Class class1, InputStream inputStream0) {
        try {
            return ConfigBase.buildComposite(s, class0, s1, class1, XMLReaderUtils.buildDOM(inputStream0).getDocumentElement());
        }
        catch(SAXException sAXException0) {
            throw new IOException(sAXException0);
        }
        catch(TikaException tikaException0) {
            throw new TikaConfigException("problem loading xml to dom", tikaException0);
        }
    }

    public static Object buildComposite(String s, Class class0, String s1, Class class1, Element element0) {
        if(!element0.getLocalName().equals("properties")) {
            throw new TikaConfigException("expect properties as root node");
        }
        NodeList nodeList0 = element0.getChildNodes();
        for(int v = 0; v < nodeList0.getLength(); ++v) {
            Node node0 = nodeList0.item(v);
            if(node0.getNodeType() == 1 && s.equals(node0.getLocalName())) {
                List list0 = ConfigBase.loadComposite(node0, s1, class1);
                try {
                    Object object0 = class0.getConstructor(List.class).newInstance(list0);
                    ConfigBase.setParams(object0, node0, new HashSet(), s1);
                    return object0;
                }
                catch(NoSuchMethodException | InvocationTargetException | InstantiationException | IllegalAccessException exception0) {
                    throw new TikaConfigException("can\'t build composite class", exception0);
                }
            }
        }
        throw new TikaConfigException("could not find " + s);
    }

    public static Object buildSingle(String s, Class class0, InputStream inputStream0) {
        Element element0;
        try {
            element0 = XMLReaderUtils.buildDOM(inputStream0).getDocumentElement();
        }
        catch(SAXException sAXException0) {
            throw new IOException(sAXException0);
        }
        catch(TikaException tikaException0) {
            throw new TikaConfigException("problem loading xml to dom", tikaException0);
        }
        if(!element0.getLocalName().equals("properties")) {
            throw new TikaConfigException("expect properties as root node");
        }
        return ConfigBase.buildSingle(s, class0, element0, null);
    }

    public static Object buildSingle(String s, Class class0, Element element0, Object object0) {
        NodeList nodeList0 = element0.getChildNodes();
        Object object1 = null;
        for(int v = 0; v < nodeList0.getLength(); ++v) {
            Node node0 = nodeList0.item(v);
            if(node0.getNodeType() == 1 && s.equals(node0.getLocalName())) {
                if(object1 != null) {
                    throw new TikaConfigException("There can only be one " + s + " in a config");
                }
                object1 = ConfigBase.buildClass(node0, s, class0);
                ConfigBase.setParams(object1, node0, new HashSet());
                continue;
            }
        }
        if(object1 == null) {
            if(object0 == null) {
                throw new TikaConfigException("could not find " + s);
            }
            return object0;
        }
        return object1;
    }

    public Set configure(String s, InputStream inputStream0) {
        Element element0;
        Set set0 = new HashSet();
        try {
            element0 = XMLReaderUtils.buildDOM(inputStream0).getDocumentElement();
        }
        catch(SAXException sAXException0) {
            throw new IOException(sAXException0);
        }
        catch(TikaException tikaException0) {
            throw new TikaConfigException("problem loading xml to dom", tikaException0);
        }
        if(!element0.getLocalName().equals("properties")) {
            throw new TikaConfigException("expect properties as root node");
        }
        NodeList nodeList0 = element0.getChildNodes();
        for(int v = 0; v < nodeList0.getLength(); ++v) {
            Node node0 = nodeList0.item(v);
            if(s.equals(node0.getLocalName())) {
                ConfigBase.setParams(this, node0, set0);
            }
        }
        return set0;
    }

    private static SetterClassPair findSetterClassPair(Object object0, String s) {
        String s1 = b.e("set", s.substring(0, 1).toUpperCase(Locale.US), s.substring(1));
        Method[] arr_method = object0.getClass().getMethods();
        Method method0 = null;
        Class class0 = null;
        for(int v = 0; true; ++v) {
            Class class1 = String.class;
            if(v >= arr_method.length) {
                break;
            }
            Method method1 = arr_method[v];
            if(s1.equals(method1.getName())) {
                Class[] arr_class = method1.getParameterTypes();
                if(arr_class.length == 1 && (class0 == null || arr_class[0].equals(class1))) {
                    class0 = arr_class[0];
                    method0 = method1;
                }
            }
        }
        if(method0 != null && class0 != null) {
            return new SetterClassPair(method0, class0);
        }
        String s2 = b.e("add", s.substring(0, 1).toUpperCase(Locale.US), s.substring(1));
        Method[] arr_method1 = object0.getClass().getMethods();
        for(int v1 = 0; v1 < arr_method1.length; ++v1) {
            Method method2 = arr_method1[v1];
            if(s2.equals(method2.getName())) {
                Class[] arr_class1 = method2.getParameterTypes();
                if(arr_class1.length == 1 && (class0 == null || arr_class1[0].equals(class1))) {
                    class0 = arr_class1[0];
                    method0 = method2;
                }
            }
        }
        if(method0 == null && class0 == null) {
            throw new TikaConfigException("Couldn\'t find setter \'" + s1 + "\' or adder \'" + s2 + "\' for " + s + " of class: " + object0.getClass());
        }
        return new SetterClassPair(method0, class0);
    }

    public void handleSettings(Set set0) {
    }

    private static boolean hasChildNodes(Node node0) {
        if(!node0.hasChildNodes()) {
            return false;
        }
        NodeList nodeList0 = node0.getChildNodes();
        for(int v = 0; v < nodeList0.getLength(); ++v) {
            if(nodeList0.item(v).getNodeType() == 1) {
                return true;
            }
        }
        return false;
    }

    private static boolean hasClass(Node node0) {
        return node0.hasAttributes() && node0.getAttributes().getNamedItem("class") != null;
    }

    private static boolean isMap(Node node0) {
        NodeList nodeList0 = node0.getChildNodes();
        for(int v = 0; v < nodeList0.getLength(); ++v) {
            Node node1 = nodeList0.item(v);
            if(node1.getNodeType() == 1 && node1.hasAttributes()) {
                if(node1.getAttributes().getNamedItem("from") != null && node1.getAttributes().getNamedItem("to") != null) {
                    return true;
                }
                if(node1.getAttributes().getNamedItem("k") != null && node1.getAttributes().getNamedItem("v") != null) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean isPrimitive(Class class0) {
        for(int v = 0; true; ++v) {
            Class[] arr_class = ConfigBase.SUPPORTED_PRIMITIVES;
            if(v >= arr_class.length) {
                break;
            }
            if(arr_class[v].equals(class0)) {
                return true;
            }
        }
        return false;
    }

    private static List loadComposite(Node node0, String s, Class class0) {
        NodeList nodeList0 = node0.getChildNodes();
        List list0 = new ArrayList();
        for(int v = 0; v < nodeList0.getLength(); ++v) {
            Node node1 = nodeList0.item(v);
            if(node1.getNodeType() == 1 && s.equals(node1.getLocalName())) {
                Object object0 = ConfigBase.buildClass(node1, s, class0);
                ConfigBase.setParams(object0, node1, new HashSet());
                ((ArrayList)list0).add(object0);
            }
        }
        return list0;
    }

    private static void setParams(Object object0, Node node0, Set set0) {
        ConfigBase.setParams(object0, node0, set0, null);
    }

    private static void setParams(Object object0, Node node0, Set set0, String s) {
        NodeList nodeList0 = node0.getChildNodes();
        ArrayList arrayList0 = new ArrayList();
        for(int v = 0; v < nodeList0.getLength(); ++v) {
            Node node1 = nodeList0.item(v);
            if("params".equals(node1.getLocalName())) {
                NodeList nodeList1 = node1.getChildNodes();
                for(int v1 = 0; v1 < nodeList1.getLength(); ++v1) {
                    arrayList0.add(nodeList1.item(v1));
                }
            }
            else {
                arrayList0.add(node1);
            }
        }
        for(int v2 = 0; v2 < arrayList0.size(); ++v2) {
            Node node2 = (Node)arrayList0.get(v2);
            if(node2.getNodeType() == 1) {
                String s1 = node2.getLocalName();
                if(s1 != null && !s1.equals(s)) {
                    String s2 = node2.getTextContent();
                    String s3 = node2.getLocalName();
                    SetterClassPair configBase$SetterClassPair0 = ConfigBase.findSetterClassPair(object0, s3);
                    if(!ConfigBase.hasClass(node2)) {
                        if(configBase$SetterClassPair0.itemClass.isAssignableFrom(Map.class) && ConfigBase.isMap(node2)) {
                            ConfigBase.tryToSetMap(object0, node2);
                        }
                        else if(configBase$SetterClassPair0.itemClass.isAssignableFrom(List.class)) {
                            ConfigBase.tryToSetList(object0, node2);
                        }
                    }
                    else if(ConfigBase.isPrimitive(configBase$SetterClassPair0.itemClass)) {
                        ConfigBase.tryToSetPrimitive(object0, configBase$SetterClassPair0, node2.getTextContent());
                    }
                    else {
                        Object object1 = ConfigBase.buildClass(node2, s3, configBase$SetterClassPair0.itemClass);
                        ConfigBase.setParams(configBase$SetterClassPair0.itemClass.cast(object1), node2, new HashSet());
                        try {
                            configBase$SetterClassPair0.setterMethod.invoke(object0, object1);
                        }
                        catch(IllegalAccessException | InvocationTargetException illegalAccessException0) {
                            throw new TikaConfigException("problem creating " + s3, illegalAccessException0);
                        }
                    }
                    if(s2 != null) {
                        set0.add(s1);
                    }
                }
            }
        }
        if(object0 instanceof Initializable) {
            ((Initializable)object0).initialize(Collections.EMPTY_MAP);
            ((Initializable)object0).checkInitialization(InitializableProblemHandler.THROW);
        }
    }

    private static void tryToSetClassList(Object object0, Node node0) {
        String s = node0.getLocalName();
        try {
            Class class0 = Class.forName(node0.getAttributes().getNamedItem("class").getTextContent());
            ArrayList arrayList0 = new ArrayList();
            NodeList nodeList0 = node0.getChildNodes();
            for(int v = 0; v < nodeList0.getLength(); ++v) {
                Node node1 = nodeList0.item(v);
                if(node1.getNodeType() == 1) {
                    Object object1 = ConfigBase.buildClass(node1, node1.getLocalName(), class0);
                    ConfigBase.setParams(object1, node1, new HashSet());
                    arrayList0.add(object1);
                }
            }
            String s1 = s.substring(0, 1).toUpperCase(Locale.US);
            object0.getClass().getMethod("set" + s1 + s.substring(1), List.class).invoke(object0, arrayList0);
            return;
        }
        catch(ClassNotFoundException | InvocationTargetException | NoSuchMethodException | IllegalAccessException classNotFoundException0) {
        }
        throw new TikaConfigException("couldn\'t build class for " + s, classNotFoundException0);
    }

    private static void tryToSetList(Object object0, Node node0) {
        if(ConfigBase.hasClass(node0)) {
            ConfigBase.tryToSetClassList(object0, node0);
            return;
        }
        ConfigBase.tryToSetStringList(object0, node0);
    }

    private static void tryToSetMap(Object object0, Node node0) {
        String s2;
        String s = node0.getLocalName();
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        NodeList nodeList0 = node0.getChildNodes();
        for(int v = 0; v < nodeList0.getLength(); ++v) {
            Node node1 = nodeList0.item(v);
            if(node1.getNodeType() == 1) {
                NamedNodeMap namedNodeMap0 = node1.getAttributes();
                String s1 = null;
                if(namedNodeMap0.getNamedItem("from") != null) {
                    s2 = namedNodeMap0.getNamedItem("from").getTextContent();
                }
                else if(namedNodeMap0.getNamedItem("key") == null) {
                    s2 = namedNodeMap0.getNamedItem("k") == null ? null : namedNodeMap0.getNamedItem("k").getTextContent();
                }
                else {
                    s2 = namedNodeMap0.getNamedItem("key").getTextContent();
                }
                if(namedNodeMap0.getNamedItem("to") != null) {
                    s1 = namedNodeMap0.getNamedItem("to").getTextContent();
                }
                else if(namedNodeMap0.getNamedItem("value") != null) {
                    s1 = namedNodeMap0.getNamedItem("value").getTextContent();
                }
                else if(namedNodeMap0.getNamedItem("v") != null) {
                    s1 = namedNodeMap0.getNamedItem("v").getTextContent();
                }
                if(s2 == null) {
                    throw new TikaConfigException("must specify a \'key\' or \'from\' value in a map object : " + node0);
                }
                if(s1 == null) {
                    throw new TikaConfigException("must specify a \'value\' or \'to\' value in a map object : " + node0);
                }
                linkedHashMap0.put(s2, s1);
                continue;
            }
        }
        String s3 = b.e("set", s.substring(0, 1).toUpperCase(Locale.US), s.substring(1));
        try {
            object0.getClass().getMethod(s3, Map.class).invoke(object0, linkedHashMap0);
        }
        catch(NoSuchMethodException | InvocationTargetException | IllegalAccessException noSuchMethodException0) {
            throw new TikaConfigException("can\'t set " + s, noSuchMethodException0);
        }
    }

    private static void tryToSetPrimitive(Object object0, SetterClassPair configBase$SetterClassPair0, String s) {
        try {
            if(configBase$SetterClassPair0.itemClass == Integer.TYPE) {
                configBase$SetterClassPair0.setterMethod.invoke(object0, Integer.parseInt(s));
                return;
            }
            if(configBase$SetterClassPair0.itemClass == Long.TYPE) {
                configBase$SetterClassPair0.setterMethod.invoke(object0, Long.parseLong(s));
                return;
            }
            if(configBase$SetterClassPair0.itemClass == Float.TYPE) {
                configBase$SetterClassPair0.setterMethod.invoke(object0, Float.parseFloat(s));
                return;
            }
            if(configBase$SetterClassPair0.itemClass == Double.TYPE) {
                configBase$SetterClassPair0.setterMethod.invoke(object0, Double.parseDouble(s));
                return;
            }
            if(configBase$SetterClassPair0.itemClass == Boolean.TYPE) {
                configBase$SetterClassPair0.setterMethod.invoke(object0, Boolean.valueOf(Boolean.parseBoolean(s)));
                return;
            }
            configBase$SetterClassPair0.setterMethod.invoke(object0, s);
            return;
        }
        catch(IllegalAccessException | InvocationTargetException illegalAccessException0) {
        }
        throw new TikaConfigException("bad parameter " + configBase$SetterClassPair0 + " " + s, illegalAccessException0);
    }

    private static void tryToSetStringList(Object object0, Node node0) {
        String s = node0.getLocalName();
        ArrayList arrayList0 = new ArrayList();
        NodeList nodeList0 = node0.getChildNodes();
        for(int v = 0; v < nodeList0.getLength(); ++v) {
            Node node1 = nodeList0.item(v);
            if(node1.getNodeType() == 1) {
                String s1 = node1.getTextContent();
                if(s1 != null) {
                    arrayList0.add(s1);
                }
            }
        }
        String s2 = b.e("set", s.substring(0, 1).toUpperCase(Locale.US), s.substring(1));
        try {
            object0.getClass().getMethod(s2, List.class).invoke(object0, arrayList0);
        }
        catch(NoSuchMethodException | InvocationTargetException | IllegalAccessException noSuchMethodException0) {
            throw new TikaConfigException("can\'t set " + s, noSuchMethodException0);
        }
    }
}

