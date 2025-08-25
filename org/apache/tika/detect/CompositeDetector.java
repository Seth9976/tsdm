package org.apache.tika.detect;

import j..util.DesugarCollections;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.mime.MediaType;
import org.apache.tika.mime.MediaTypeRegistry;
import org.apache.tika.utils.StringUtils;

public class CompositeDetector implements Detector {
    private final List detectors;
    private final MediaTypeRegistry registry;
    private static final long serialVersionUID = 0x52FFA7A544C3C1ACL;

    public CompositeDetector(List list0) {
        this(new MediaTypeRegistry(), list0);
    }

    public CompositeDetector(MediaTypeRegistry mediaTypeRegistry0, List list0) {
        this(mediaTypeRegistry0, list0, null);
    }

    public CompositeDetector(MediaTypeRegistry mediaTypeRegistry0, List list0, Collection collection0) {
        if(collection0 == null || collection0.isEmpty()) {
            this.detectors = list0;
        }
        else {
            this.detectors = new ArrayList();
            for(Object object0: list0) {
                Detector detector0 = (Detector)object0;
                if(!this.isExcluded(collection0, detector0.getClass())) {
                    this.detectors.add(detector0);
                }
            }
        }
        this.registry = mediaTypeRegistry0;
    }

    public CompositeDetector(Detector[] arr_detector) {
        this(Arrays.asList(arr_detector));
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

    @Override  // org.apache.tika.detect.Detector
    public MediaType detect(InputStream inputStream0, Metadata metadata0) {
        MediaType mediaType0 = CompositeDetector.detectOverrides(metadata0);
        if(mediaType0 != null) {
            return mediaType0;
        }
        MediaType mediaType1 = MediaType.OCTET_STREAM;
        for(Object object0: this.getDetectors()) {
            MediaType mediaType2 = ((Detector)object0).detect(inputStream0, metadata0);
            if(this.registry.isSpecializationOf(mediaType2, mediaType1)) {
                mediaType1 = mediaType2;
            }
        }
        return mediaType1;
    }

    private static MediaType detectOverrides(Metadata metadata0) {
        String s = metadata0.get(TikaCoreProperties.CONTENT_TYPE_USER_OVERRIDE);
        if(!StringUtils.isBlank(s)) {
            MediaType mediaType0 = MediaType.parse(s);
            if(mediaType0 != null) {
                return mediaType0;
            }
        }
        String s1 = metadata0.get(TikaCoreProperties.CONTENT_TYPE_PARSER_OVERRIDE);
        if(!StringUtils.isBlank(s1)) {
            MediaType mediaType1 = MediaType.parse(s1);
            return mediaType1 == null ? null : mediaType1;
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

