package org.apache.tika.mime;

import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import org.apache.tika.detect.Detector;
import org.apache.tika.metadata.Metadata;

public class ProbabilisticMimeDetectionSelector implements Detector {
    public static class Builder {
        private float extension_neg;
        private float extension_trust;
        private float magic_neg;
        private float magic_trust;
        private float meta_neg;
        private float meta_trust;
        private float priorExtensionFileType;
        private float priorMagicFileType;
        private float priorMetaFileType;
        private float threshold;

        public ProbabilisticMimeDetectionSelector build2() {
            return new ProbabilisticMimeDetectionSelector(this);
        }

        public Builder extension_neg(float f) {
            synchronized(this) {
                this.extension_neg = f;
            }
            return this;
        }

        public Builder extension_trust(float f) {
            synchronized(this) {
                this.extension_trust = f;
            }
            return this;
        }

        public Builder magic_neg(float f) {
            synchronized(this) {
                this.magic_neg = f;
            }
            return this;
        }

        public Builder magic_trust(float f) {
            synchronized(this) {
                this.magic_trust = f;
            }
            return this;
        }

        public Builder meta_neg(float f) {
            synchronized(this) {
                this.meta_neg = f;
            }
            return this;
        }

        public Builder meta_trust(float f) {
            synchronized(this) {
                this.meta_trust = f;
            }
            return this;
        }

        public Builder priorExtensionFileType(float f) {
            synchronized(this) {
                this.priorExtensionFileType = f;
            }
            return this;
        }

        public Builder priorMagicFileType(float f) {
            synchronized(this) {
                this.priorMagicFileType = f;
            }
            return this;
        }

        public Builder priorMetaFileType(float f) {
            synchronized(this) {
                this.priorMetaFileType = f;
            }
            return this;
        }

        public Builder threshold(float f) {
            synchronized(this) {
                this.threshold = f;
            }
            return this;
        }
    }

    private static final float DEFAULT_EXTENSION_TRUST = 0.8f;
    private static final float DEFAULT_MAGIC_TRUST = 0.9f;
    private static final float DEFAULT_META_TRUST = 0.8f;
    private final float changeRate;
    private float extension_neg;
    private float extension_trust;
    private float magic_neg;
    private float magic_trust;
    private float meta_neg;
    private float meta_trust;
    private final MimeTypes mimeTypes;
    private float priorExtensionFileType;
    private float priorMagicFileType;
    private float priorMetaFileType;
    private final MediaType rootMediaType;
    private static final long serialVersionUID = 224589862960269260L;
    private float threshold;

    public ProbabilisticMimeDetectionSelector() {
        this(MimeTypes.getDefaultMimeTypes(), null);
    }

    public ProbabilisticMimeDetectionSelector(MimeTypes mimeTypes0) {
        this(mimeTypes0, null);
    }

    public ProbabilisticMimeDetectionSelector(MimeTypes mimeTypes0, Builder probabilisticMimeDetectionSelector$Builder0) {
        this.mimeTypes = mimeTypes0;
        this.rootMediaType = MediaType.OCTET_STREAM;
        this.initializeDefaultProbabilityParameters();
        this.changeRate = 0.1f;
        if(probabilisticMimeDetectionSelector$Builder0 != null) {
            this.priorMagicFileType = probabilisticMimeDetectionSelector$Builder0.priorMagicFileType == 0.0f ? this.priorMagicFileType : probabilisticMimeDetectionSelector$Builder0.priorMagicFileType;
            this.priorExtensionFileType = probabilisticMimeDetectionSelector$Builder0.priorExtensionFileType == 0.0f ? this.priorExtensionFileType : probabilisticMimeDetectionSelector$Builder0.priorExtensionFileType;
            this.priorMetaFileType = probabilisticMimeDetectionSelector$Builder0.priorMetaFileType == 0.0f ? this.priorMetaFileType : probabilisticMimeDetectionSelector$Builder0.priorMetaFileType;
            this.magic_trust = probabilisticMimeDetectionSelector$Builder0.magic_trust == 0.0f ? this.magic_trust : probabilisticMimeDetectionSelector$Builder0.extension_neg;
            this.extension_trust = probabilisticMimeDetectionSelector$Builder0.extension_trust == 0.0f ? this.extension_trust : probabilisticMimeDetectionSelector$Builder0.extension_trust;
            this.meta_trust = probabilisticMimeDetectionSelector$Builder0.meta_trust == 0.0f ? this.meta_trust : probabilisticMimeDetectionSelector$Builder0.meta_trust;
            this.magic_neg = probabilisticMimeDetectionSelector$Builder0.magic_neg == 0.0f ? this.magic_neg : probabilisticMimeDetectionSelector$Builder0.magic_neg;
            this.extension_neg = probabilisticMimeDetectionSelector$Builder0.extension_neg == 0.0f ? this.extension_neg : probabilisticMimeDetectionSelector$Builder0.extension_neg;
            this.meta_neg = probabilisticMimeDetectionSelector$Builder0.meta_neg == 0.0f ? this.meta_neg : probabilisticMimeDetectionSelector$Builder0.meta_neg;
            this.threshold = probabilisticMimeDetectionSelector$Builder0.threshold == 0.0f ? this.threshold : probabilisticMimeDetectionSelector$Builder0.threshold;
        }
    }

    public ProbabilisticMimeDetectionSelector(Builder probabilisticMimeDetectionSelector$Builder0) {
        this(MimeTypes.getDefaultMimeTypes(), probabilisticMimeDetectionSelector$Builder0);
    }

    private MediaType applyProbilities(List list0, MimeType mimeType0, MimeType mimeType1) {
        float[] arr_f8;
        MediaType mediaType0 = null;
        MediaType mediaType1 = mimeType0 == null ? null : mimeType0.getType();
        if(mimeType1 != null) {
            mediaType0 = mimeType1.getType();
        }
        int v = list0.size();
        float f = this.magic_trust;
        float f1 = this.magic_neg;
        float f2 = this.extension_trust;
        float f3 = this.extension_neg;
        float f4 = this.meta_trust;
        float f5 = this.meta_neg;
        if(mediaType1 == null || mediaType1.compareTo(this.rootMediaType) == 0) {
            f2 = 1.0f;
            f3 = 1.0f;
        }
        if(mediaType0 == null || mediaType0.compareTo(this.rootMediaType) == 0) {
            f4 = 1.0f;
            f5 = 1.0f;
        }
        MediaType mediaType2 = this.rootMediaType;
        float f6 = -1.0f;
        if(!list0.isEmpty()) {
            for(int v1 = 0; v1 < v; ++v1) {
                MediaType mediaType3 = ((MimeType)list0.get(v1)).getType();
                MediaTypeRegistry mediaTypeRegistry0 = this.mimeTypes.getMediaTypeRegistry();
                if(mediaType3 == null || !mediaType3.equals(this.rootMediaType)) {
                    if(mediaType1 != null) {
                        if(mediaType1.equals(mediaType3) || mediaTypeRegistry0.isSpecializationOf(mediaType1, mediaType3)) {
                            list0.set(v1, mimeType0);
                        }
                        else if(mediaTypeRegistry0.isSpecializationOf(mediaType3, mediaType1)) {
                            mediaType1 = mediaType3;
                        }
                    }
                    if(mediaType0 != null) {
                        if(mediaType0.equals(mediaType3) || mediaTypeRegistry0.isSpecializationOf(mediaType0, mediaType3)) {
                            list0.set(v1, mimeType1);
                        }
                        else if(mediaTypeRegistry0.isSpecializationOf(mediaType3, mediaType0)) {
                            mediaType0 = mediaType3;
                        }
                    }
                }
                else {
                    f = 1.0f;
                    f1 = 1.0f;
                }
                float f7 = 0.0f;
                float f8 = 0.0f;
                float f9 = 0.0f;
                float[] arr_f = new float[3];
                float[] arr_f1 = new float[3];
                MediaType mediaType4 = ((MimeType)list0.get(v1)).getType();
                if(v1 > 0) {
                    f1 *= this.changeRate + 1.0f;
                    f *= 1.0f - this.changeRate;
                }
                if(mediaType4 == null || f == 1.0f) {
                    f7 = 0.1f;
                }
                else {
                    arr_f[0] = f;
                    arr_f1[0] = f1;
                    if(mediaType0 == null || f4 == 1.0f) {
                        arr_f[1] = 1.0f;
                        arr_f1[1] = 1.0f;
                    }
                    else if(mediaType4.equals(mediaType0)) {
                        arr_f[1] = f4;
                        arr_f1[1] = f5;
                    }
                    else {
                        arr_f[1] = 1.0f - f4;
                        arr_f1[1] = 1.0f - f5;
                    }
                    if(mediaType1 == null || f2 == 1.0f) {
                        arr_f[2] = 1.0f;
                        arr_f1[2] = 1.0f;
                    }
                    else if(mediaType4.equals(mediaType1)) {
                        arr_f[2] = f2;
                        arr_f1[2] = f3;
                    }
                    else {
                        arr_f[2] = 1.0f - f2;
                        arr_f1[2] = 1.0f - f3;
                    }
                }
                float[] arr_f2 = arr_f1;
                float[] arr_f3 = new float[3];
                float[] arr_f4 = new float[3];
                if(mimeType1 == null || f4 == 1.0f) {
                    f8 = 0.1f;
                }
                else {
                    arr_f3[1] = f4;
                    arr_f4[1] = f5;
                    if(mediaType4 == null || f == 1.0f) {
                        arr_f3[0] = 1.0f;
                        arr_f4[0] = 1.0f;
                    }
                    else if(mediaType0.equals(mediaType4)) {
                        arr_f3[0] = f;
                        arr_f4[0] = f1;
                    }
                    else {
                        arr_f3[0] = 1.0f - f;
                        arr_f4[0] = 1.0f - f1;
                    }
                    if(mediaType1 == null || f2 == 1.0f) {
                        arr_f3[2] = 1.0f;
                        arr_f4[2] = 1.0f;
                    }
                    else if(mediaType0.equals(mediaType1)) {
                        arr_f3[2] = f2;
                        arr_f4[2] = f3;
                    }
                    else {
                        arr_f3[2] = 1.0f - f2;
                        arr_f4[2] = 1.0f - f3;
                    }
                }
                float[] arr_f5 = arr_f4;
                float[] arr_f6 = new float[3];
                float[] arr_f7 = new float[3];
                if(mediaType1 == null || f2 == 1.0f) {
                    f9 = 0.1f;
                }
                else {
                    arr_f6[2] = f2;
                    arr_f7[2] = f3;
                    if(mediaType4 == null || f == 1.0f) {
                        arr_f6[0] = 1.0f;
                        arr_f7[0] = 1.0f;
                    }
                    else if(mediaType4.equals(mediaType1)) {
                        arr_f6[0] = f;
                        arr_f7[0] = f1;
                    }
                    else {
                        arr_f6[0] = 1.0f - f;
                        arr_f7[0] = 1.0f - f1;
                    }
                    if(mediaType0 == null || f4 == 1.0f) {
                        arr_f6[1] = 1.0f;
                        arr_f7[1] = 1.0f;
                    }
                    else if(mediaType0.equals(mediaType1)) {
                        arr_f6[1] = f4;
                        arr_f7[1] = f5;
                    }
                    else {
                        arr_f6[1] = 1.0f - f4;
                        arr_f7[1] = 1.0f - f5;
                    }
                }
                float f10 = this.priorMagicFileType;
                float f11 = 1.0f - f10;
                if(f7 == 0.0f) {
                    float f12 = f10;
                    arr_f8 = arr_f7;
                    for(int v2 = 0; v2 < 3; ++v2) {
                        float f13 = arr_f[v2];
                        f12 *= f13;
                        if(f13 != 1.0f) {
                            f11 *= arr_f2[v2];
                        }
                    }
                    f7 = f12 / (f12 + f11);
                }
                else {
                    arr_f8 = arr_f7;
                }
                if(f6 < f7) {
                    f6 = f7;
                    mediaType2 = mediaType4;
                }
                float f14 = this.priorMetaFileType;
                float f15 = 1.0f - f14;
                if(f8 == 0.0f) {
                    float f16 = f14;
                    for(int v3 = 0; v3 < 3; ++v3) {
                        float f17 = arr_f3[v3];
                        f16 *= f17;
                        if(f17 != 1.0f) {
                            f15 *= arr_f5[v3];
                        }
                    }
                    f8 = f16 / (f16 + f15);
                }
                if(f6 < f8) {
                    f6 = f8;
                    mediaType2 = mediaType0;
                }
                float f18 = this.priorExtensionFileType;
                float f19 = 1.0f - f18;
                if(f9 == 0.0f) {
                    float f20 = f18;
                    for(int v4 = 0; v4 < 3; ++v4) {
                        float f21 = arr_f6[v4];
                        f20 *= f21;
                        if(f21 != 1.0f) {
                            f19 *= arr_f8[v4];
                        }
                    }
                    f9 = f20 / (f20 + f19);
                }
                if(f6 < f9) {
                    f6 = f9;
                    mediaType2 = mediaType1;
                }
            }
        }
        return f6 < this.threshold ? this.rootMediaType : mediaType2;
    }

    @Override  // org.apache.tika.detect.Detector
    public MediaType detect(InputStream inputStream0, Metadata metadata0) {
        MimeType mimeType1;
        ArrayList arrayList0 = new ArrayList();
        if(inputStream0 != null) {
            inputStream0.mark(0x10000);
            try {
                byte[] arr_b = this.mimeTypes.readMagicHeader(inputStream0);
                arrayList0.addAll(this.mimeTypes.getMimeType(arr_b));
            }
            finally {
                inputStream0.reset();
            }
        }
        String s = metadata0.get("resourceName");
        MimeType mimeType0 = null;
        if(s == null) {
            mimeType1 = null;
        }
        else {
            try {
                String s1 = new URI(s).getPath();
                if(s1 == null) {
                    s = null;
                }
                else {
                    int v1 = s1.lastIndexOf(0x2F);
                    s = v1 + 1 < s1.length() ? s1.substring(v1 + 1) : null;
                }
            }
            catch(URISyntaxException unused_ex) {
            }
            mimeType1 = s == null ? null : this.mimeTypes.getMimeType(s);
        }
        String s2 = metadata0.get("Content-Type");
        if(s2 != null) {
            try {
                mimeType0 = this.mimeTypes.forName(s2);
            }
            catch(MimeTypeException unused_ex) {
            }
        }
        return this.applyProbilities(arrayList0, mimeType1, mimeType0);
    }

    public MediaTypeRegistry getMediaTypeRegistry() {
        return this.mimeTypes.getMediaTypeRegistry();
    }

    private void initializeDefaultProbabilityParameters() {
        this.priorMagicFileType = 0.5f;
        this.priorExtensionFileType = 0.5f;
        this.priorMetaFileType = 0.5f;
        this.magic_trust = 0.9f;
        this.extension_trust = 0.8f;
        this.meta_trust = 0.8f;
        this.magic_neg = 0.1f;
        this.extension_neg = 0.2f;
        this.meta_neg = 0.2f;
        this.threshold = 0.5001f;
    }
}

