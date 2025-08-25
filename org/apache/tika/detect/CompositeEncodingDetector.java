package org.apache.tika.detect;

import j..util.DesugarCollections;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.metadata.TikaCoreProperties;

public class CompositeEncodingDetector implements Serializable, EncodingDetector {
    private final List detectors;
    private static final long serialVersionUID = 0x52FFA7A544C3C1ACL;

    public CompositeEncodingDetector(List list0) {
        LinkedList linkedList0 = new LinkedList();
        this.detectors = linkedList0;
        linkedList0.addAll(list0);
    }

    public CompositeEncodingDetector(List list0, Collection collection0) {
        this.detectors = new LinkedList();
        for(Object object0: list0) {
            EncodingDetector encodingDetector0 = (EncodingDetector)object0;
            if(!this.isExcluded(collection0, encodingDetector0.getClass())) {
                this.detectors.add(encodingDetector0);
            }
        }
    }

    private boolean assignableFrom(Collection collection0, Class class0) {
        for(Object object0: collection0) {
            if(((Class)object0).isAssignableFrom(class0)) {
                return true;
            }
            if(false) {
                break;
            }
        }
        return false;
    }

    @Override  // org.apache.tika.detect.EncodingDetector
    public Charset detect(InputStream inputStream0, Metadata metadata0) {
        for(Object object0: this.getDetectors()) {
            EncodingDetector encodingDetector0 = (EncodingDetector)object0;
            Charset charset0 = encodingDetector0.detect(inputStream0, metadata0);
            if(charset0 != null) {
                metadata0.set(TikaCoreProperties.DETECTED_ENCODING, charset0.name());
                if(!encodingDetector0.getClass().getSimpleName().equals("CompositeEncodingDetector")) {
                    String s = encodingDetector0.getClass().getSimpleName();
                    metadata0.set(TikaCoreProperties.ENCODING_DETECTOR, s);
                }
                return charset0;
            }
            if(false) {
                break;
            }
        }
        return null;
    }

    public List getDetectors() {
        return DesugarCollections.unmodifiableList(this.detectors);
    }

    // 去混淆评级： 低(20)
    private boolean isExcluded(Collection collection0, Class class0) {
        return collection0.contains(class0) || this.assignableFrom(collection0, class0);
    }
}

