package org.apache.tika.config;

import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceReference;
import org.osgi.util.tracker.ServiceTracker;
import org.osgi.util.tracker.ServiceTrackerCustomizer;

public class TikaActivator implements BundleActivator, ServiceTrackerCustomizer {
    private BundleContext bundleContext;
    private ServiceTracker detectorTracker;
    private ServiceTracker parserTracker;

    public Object addingService(ServiceReference serviceReference0) {
        Object object0 = serviceReference0.getProperty("service.ranking");
        Object object1 = this.bundleContext.getService(serviceReference0);
        ServiceLoader.addService(serviceReference0, object1, (object0 instanceof Integer ? ((int)(((Integer)object0))) : 0));
        return object1;
    }

    public void modifiedService(ServiceReference serviceReference0, Object object0) {
    }

    public void removedService(ServiceReference serviceReference0, Object object0) {
        ServiceLoader.removeService(serviceReference0);
        this.bundleContext.ungetService(serviceReference0);
    }

    public void start(BundleContext bundleContext0) {
        this.bundleContext = bundleContext0;
        this.detectorTracker = new ServiceTracker(bundleContext0, "org.apache.tika.detect.Detector", this);
        this.parserTracker = new ServiceTracker(bundleContext0, "org.apache.tika.parser.Parser", this);
        this.detectorTracker.open();
        this.parserTracker.open();
    }

    public void stop(BundleContext bundleContext0) {
        this.parserTracker.close();
        this.detectorTracker.close();
    }
}

