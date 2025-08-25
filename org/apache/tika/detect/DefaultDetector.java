package org.apache.tika.detect;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.apache.tika.config.ServiceLoader;
import org.apache.tika.mime.MimeTypes;
import org.apache.tika.utils.ServiceLoaderUtils;

public class DefaultDetector extends CompositeDetector {
    private final transient ServiceLoader loader;
    private static final long serialVersionUID = -8170114575326908027L;

    public DefaultDetector() {
        this(MimeTypes.getDefaultMimeTypes());
    }

    public DefaultDetector(ClassLoader classLoader0) {
        this(MimeTypes.getDefaultMimeTypes(), classLoader0);
    }

    public DefaultDetector(MimeTypes mimeTypes0) {
        this(mimeTypes0, new ServiceLoader());
    }

    public DefaultDetector(MimeTypes mimeTypes0, ClassLoader classLoader0) {
        this(mimeTypes0, new ServiceLoader(classLoader0));
    }

    public DefaultDetector(MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
        this(mimeTypes0, serviceLoader0, Collections.EMPTY_SET);
    }

    public DefaultDetector(MimeTypes mimeTypes0, ServiceLoader serviceLoader0, Collection collection0) {
        super(mimeTypes0.getMediaTypeRegistry(), DefaultDetector.getDefaultDetectors(mimeTypes0, serviceLoader0, collection0));
        this.loader = serviceLoader0;
    }

    private static List getDefaultDetectors(MimeTypes mimeTypes0, ServiceLoader serviceLoader0, Collection collection0) {
        List list0 = serviceLoader0.loadStaticServiceProviders(Detector.class, collection0);
        ServiceLoaderUtils.sortLoadedClasses(list0);
        int v = 0;
        Iterator iterator0 = list0.iterator();
        while(true) {
            if(!iterator0.hasNext()) {
                v = -1;
                break;
            }
            Object object0 = iterator0.next();
            if(((Detector)object0) instanceof OverrideDetector) {
                break;
            }
            ++v;
        }
        if(v > -1) {
            list0.add(0, ((Detector)list0.remove(v)));
        }
        list0.add(mimeTypes0);
        return list0;
    }

    @Override  // org.apache.tika.detect.CompositeDetector
    public List getDetectors() {
        if(this.loader != null && this.loader.isDynamic()) {
            List list0 = this.loader.loadDynamicServiceProviders(Detector.class);
            if(list0.size() > 0) {
                list0.addAll(super.getDetectors());
                return list0;
            }
            return super.getDetectors();
        }
        return super.getDetectors();
    }
}

