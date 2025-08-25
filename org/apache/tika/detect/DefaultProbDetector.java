package org.apache.tika.detect;

import java.util.List;
import org.apache.tika.config.ServiceLoader;
import org.apache.tika.mime.MimeTypes;
import org.apache.tika.mime.ProbabilisticMimeDetectionSelector;
import org.apache.tika.utils.ServiceLoaderUtils;

public class DefaultProbDetector extends CompositeDetector {
    private final transient ServiceLoader loader;
    private static final long serialVersionUID = 0x855F5E7B39E50BE8L;

    public DefaultProbDetector() {
        this(MimeTypes.getDefaultMimeTypes());
    }

    public DefaultProbDetector(ClassLoader classLoader0) {
        this(new ProbabilisticMimeDetectionSelector(), classLoader0);
    }

    public DefaultProbDetector(MimeTypes mimeTypes0) {
        this(new ProbabilisticMimeDetectionSelector(mimeTypes0), new ServiceLoader());
    }

    public DefaultProbDetector(ProbabilisticMimeDetectionSelector probabilisticMimeDetectionSelector0, ClassLoader classLoader0) {
        this(probabilisticMimeDetectionSelector0, new ServiceLoader(classLoader0));
    }

    public DefaultProbDetector(ProbabilisticMimeDetectionSelector probabilisticMimeDetectionSelector0, ServiceLoader serviceLoader0) {
        super(probabilisticMimeDetectionSelector0.getMediaTypeRegistry(), DefaultProbDetector.getDefaultDetectors(probabilisticMimeDetectionSelector0, serviceLoader0));
        this.loader = serviceLoader0;
    }

    private static List getDefaultDetectors(ProbabilisticMimeDetectionSelector probabilisticMimeDetectionSelector0, ServiceLoader serviceLoader0) {
        List list0 = serviceLoader0.loadStaticServiceProviders(Detector.class);
        ServiceLoaderUtils.sortLoadedClasses(list0);
        list0.add(probabilisticMimeDetectionSelector0);
        return list0;
    }

    @Override  // org.apache.tika.detect.CompositeDetector
    public List getDetectors() {
        ServiceLoader serviceLoader0 = this.loader;
        if(serviceLoader0 != null) {
            List list0 = serviceLoader0.loadDynamicServiceProviders(Detector.class);
            list0.addAll(super.getDetectors());
            return list0;
        }
        return super.getDetectors();
    }
}

