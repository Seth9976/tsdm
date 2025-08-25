package org.apache.tika.metadata.writefilter;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import org.apache.tika.metadata.AccessPermissions;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.utils.StringUtils;

public class StandardWriteFilter implements Serializable, MetadataWriteFilter {
    static class StringSizePair {
        final int size;
        final String string;
        final boolean truncated;

        public StringSizePair(String s, int v, boolean z) {
            this.string = s;
            this.size = v;
            this.truncated = z;
        }
    }

    public static final Set ALWAYS_ADD_FIELDS;
    public static final Set ALWAYS_SET_FIELDS;
    private static final String METADATA_TRUNCATED_KEY;
    private static final String TIKA_CONTENT_KEY;
    private static final String[] TRUE;
    int estimatedSize;
    private final Set excludeFields;
    private Map fieldSizes;
    private final boolean includeEmpty;
    private final Set includeFields;
    private final int maxFieldSize;
    private final int maxKeySize;
    private final int maxTotalEstimatedSize;
    private final int maxValuesPerField;
    private final int minimumMaxFieldSizeInAlwaysFields;

    static {
        HashSet hashSet0 = new HashSet();
        StandardWriteFilter.ALWAYS_SET_FIELDS = hashSet0;
        HashSet hashSet1 = new HashSet();
        StandardWriteFilter.ALWAYS_ADD_FIELDS = hashSet1;
        hashSet0.add("Content-Length");
        hashSet0.add("Content-Type");
        hashSet0.add("Content-Encoding");
        hashSet0.add(TikaCoreProperties.CONTENT_TYPE_USER_OVERRIDE.getName());
        hashSet0.add(TikaCoreProperties.CONTENT_TYPE_PARSER_OVERRIDE.getName());
        hashSet0.add(TikaCoreProperties.CONTENT_TYPE_HINT.getName());
        hashSet0.add(TikaCoreProperties.TIKA_CONTENT.getName());
        hashSet0.add("resourceName");
        hashSet0.add(AccessPermissions.EXTRACT_CONTENT.getName());
        hashSet0.add(AccessPermissions.EXTRACT_FOR_ACCESSIBILITY.getName());
        hashSet0.add("Content-Disposition");
        hashSet0.add(TikaCoreProperties.CONTAINER_EXCEPTION.getName());
        hashSet0.add(TikaCoreProperties.EMBEDDED_EXCEPTION.getName());
        hashSet1.add(TikaCoreProperties.TIKA_PARSED_BY.getName());
        StandardWriteFilter.METADATA_TRUNCATED_KEY = TikaCoreProperties.TRUNCATED_METADATA.getName();
        StandardWriteFilter.TIKA_CONTENT_KEY = TikaCoreProperties.TIKA_CONTENT.getName();
        StandardWriteFilter.TRUE = new String[]{"true"};
    }

    public StandardWriteFilter(int v, int v1, int v2, int v3, Set set0, Set set1, boolean z) {
        this.minimumMaxFieldSizeInAlwaysFields = 300;
        this.fieldSizes = new HashMap();
        this.estimatedSize = 0;
        this.maxKeySize = v;
        this.maxFieldSize = v1;
        this.maxTotalEstimatedSize = v2;
        this.maxValuesPerField = v3;
        this.includeFields = set0;
        this.excludeFields = set1;
        this.includeEmpty = z;
    }

    @Override  // org.apache.tika.metadata.writefilter.MetadataWriteFilter
    public void add(String s, String s1, Map map0) {
        if(this.include(s, s1)) {
            if(StandardWriteFilter.ALWAYS_SET_FIELDS.contains(s)) {
                this.setAlwaysInclude(s, s1, map0);
                return;
            }
            if(StandardWriteFilter.ALWAYS_ADD_FIELDS.contains(s)) {
                this.addAlwaysInclude(s, s1, map0);
                return;
            }
            StringSizePair standardWriteFilter$StringSizePair0 = this.filterKey(s, s1, map0);
            if(!map0.containsKey(standardWriteFilter$StringSizePair0.string)) {
                this.setFilterKey(standardWriteFilter$StringSizePair0, s1, map0);
                return;
            }
            String[] arr_s = (String[])map0.get(standardWriteFilter$StringSizePair0.string);
            if(arr_s != null && arr_s.length >= this.maxValuesPerField) {
                this.setTruncated(map0);
                return;
            }
            Integer integer0 = (Integer)this.fieldSizes.get(standardWriteFilter$StringSizePair0.string);
            int v = integer0 == null ? 0 : ((int)integer0);
            int v1 = this.maxAllowedToAdd(standardWriteFilter$StringSizePair0);
            if(v1 <= 0) {
                this.setTruncated(map0);
                return;
            }
            int v2 = StandardWriteFilter.estimateSize(s1);
            if(v2 <= v1) {
                goto label_26;
            }
            s1 = this.truncate(s1, v1, map0);
            v2 = StandardWriteFilter.estimateSize(s1);
            if(v2 != 0) {
            label_26:
                this.estimatedSize += (integer0 == null ? standardWriteFilter$StringSizePair0.size + v2 : v2);
                this.fieldSizes.put(standardWriteFilter$StringSizePair0.string, ((int)(v2 + v)));
                String[] arr_s1 = this.appendValue(((String[])map0.get(standardWriteFilter$StringSizePair0.string)), s1);
                map0.put(standardWriteFilter$StringSizePair0.string, arr_s1);
            }
        }
    }

    private void addAlwaysInclude(String s, String s1, Map map0) {
        if(StandardWriteFilter.TIKA_CONTENT_KEY.equals(s)) {
            map0.put(s, new String[]{s1});
            return;
        }
        if(!map0.containsKey(s)) {
            this.setAlwaysInclude(s, s1, map0);
            return;
        }
        int v = StandardWriteFilter.estimateSize(s1);
        int v1 = Math.max(300, this.maxFieldSize);
        if(v > v1) {
            s1 = this.truncate(s1, v1, map0);
            v = StandardWriteFilter.estimateSize(s1);
        }
        int v2 = map0.containsKey(s) ? 0 : StandardWriteFilter.estimateSize(s);
        this.estimatedSize += v2 + v;
        map0.put(s, this.appendValue(((String[])map0.get(s)), s1));
    }

    private String[] appendValue(String[] arr_s, String s) {
        if(s == null) {
            return arr_s;
        }
        String[] arr_s1 = new String[arr_s.length + 1];
        System.arraycopy(arr_s, 0, arr_s1, 0, arr_s.length);
        arr_s1[arr_s.length] = s;
        return arr_s1;
    }

    private static int estimateSize(String s) {
        return s.length() * 2;
    }

    @Override  // org.apache.tika.metadata.writefilter.MetadataWriteFilter
    public void filterExisting(Map map0) {
        HashMap hashMap0 = new HashMap();
        for(Object object0: map0.entrySet()) {
            String s = (String)((Map.Entry)object0).getKey();
            String[] arr_s = (String[])((Map.Entry)object0).getValue();
            if(this.includeField(s)) {
                for(int v = 0; v < arr_s.length; ++v) {
                    String s1 = arr_s[v];
                    if(this.include(s, s1)) {
                        this.add(s, s1, hashMap0);
                    }
                }
            }
        }
        map0.clear();
        map0.putAll(hashMap0);
    }

    private StringSizePair filterKey(String s, String s1, Map map0) {
        int v = StandardWriteFilter.estimateSize(s);
        int v1 = this.maxKeySize;
        if(v <= v1) {
            return new StringSizePair(s, v, false);
        }
        String s2 = this.truncate(s, v1, map0);
        return new StringSizePair(s2, StandardWriteFilter.estimateSize(s2), true);
    }

    // 去混淆评级： 低(20)
    private boolean include(String s, String s1) {
        return this.includeField(s) && this.includeValue(s1);
    }

    private boolean includeField(String s) {
        if(StandardWriteFilter.ALWAYS_SET_FIELDS.contains(s)) {
            return true;
        }
        return this.excludeFields.contains(s) ? false : this.includeFields.isEmpty() || this.includeFields.contains(s);
    }

    // 去混淆评级： 低(30)
    private boolean includeValue(String s) {
        return this.includeEmpty ? true : !StringUtils.isBlank(s);
    }

    private int maxAllowedToAdd(StringSizePair standardWriteFilter$StringSizePair0) {
        Integer integer0 = (Integer)this.fieldSizes.get(standardWriteFilter$StringSizePair0.string);
        int v = 0;
        int v1 = this.maxFieldSize - (integer0 == null ? 0 : ((int)integer0));
        int v2 = this.maxTotalEstimatedSize - this.estimatedSize - 1;
        if(integer0 == null) {
            v = standardWriteFilter$StringSizePair0.size;
        }
        return Math.min(v1, v2 - v);
    }

    private int maxAllowedToSet(StringSizePair standardWriteFilter$StringSizePair0) {
        Integer integer0 = (Integer)this.fieldSizes.get(standardWriteFilter$StringSizePair0.string);
        int v = 0;
        int v1 = this.maxTotalEstimatedSize - this.estimatedSize + (integer0 == null ? 0 : ((int)integer0));
        if(integer0 == null) {
            v = standardWriteFilter$StringSizePair0.size;
        }
        return Math.min(this.maxFieldSize, v1 - v);
    }

    @Override  // org.apache.tika.metadata.writefilter.MetadataWriteFilter
    public void set(String s, String s1, Map map0) {
        if(!this.include(s, s1)) {
            return;
        }
        if(!StandardWriteFilter.ALWAYS_SET_FIELDS.contains(s) && !StandardWriteFilter.ALWAYS_ADD_FIELDS.contains(s)) {
            this.setFilterKey(this.filterKey(s, s1, map0), s1, map0);
            return;
        }
        this.setAlwaysInclude(s, s1, map0);
    }

    private void setAlwaysInclude(String s, String s1, Map map0) {
        if(StandardWriteFilter.TIKA_CONTENT_KEY.equals(s)) {
            map0.put(s, new String[]{s1});
            return;
        }
        int v = StandardWriteFilter.estimateSize(s1);
        int v1 = Math.max(300, this.maxFieldSize);
        if(v > v1) {
            s1 = this.truncate(s1, v1, map0);
            v = StandardWriteFilter.estimateSize(s1);
        }
        int v2 = (map0.containsKey(s) ? 0 : StandardWriteFilter.estimateSize(s)) + v;
        if(map0.containsKey(s)) {
            String[] arr_s = (String[])map0.get(s);
            if(arr_s.length > 0) {
                v2 -= StandardWriteFilter.estimateSize(arr_s[0]);
            }
        }
        this.estimatedSize += v2;
        map0.put(s, new String[]{s1});
    }

    private void setFilterKey(StringSizePair standardWriteFilter$StringSizePair0, String s, Map map0) {
        if(!map0.containsKey(standardWriteFilter$StringSizePair0.string) && standardWriteFilter$StringSizePair0.size + this.estimatedSize > this.maxTotalEstimatedSize) {
            this.setTruncated(map0);
            return;
        }
        Integer integer0 = (Integer)this.fieldSizes.get(standardWriteFilter$StringSizePair0.string);
        int v = 0;
        int v1 = integer0 == null ? 0 : ((int)integer0);
        int v2 = this.maxAllowedToSet(standardWriteFilter$StringSizePair0);
        if(v2 <= 0) {
            this.setTruncated(map0);
            return;
        }
        int v3 = StandardWriteFilter.estimateSize(s);
        if(v3 > v2) {
            s = this.truncate(s, v2, map0);
            v3 = StandardWriteFilter.estimateSize(s);
            if(v3 == 0) {
                return;
            }
        }
        if(integer0 == null) {
            v = standardWriteFilter$StringSizePair0.size;
        }
        this.estimatedSize += v3 - v1 + v;
        this.fieldSizes.put(standardWriteFilter$StringSizePair0.string, v3);
        map0.put(standardWriteFilter$StringSizePair0.string, new String[]{s});
    }

    private void setTruncated(Map map0) {
        map0.put(StandardWriteFilter.METADATA_TRUNCATED_KEY, StandardWriteFilter.TRUE);
    }

    private String truncate(String s, int v, Map map0) {
        this.setTruncated(map0);
        Charset charset0 = StandardCharsets.UTF_16BE;
        ByteBuffer byteBuffer0 = ByteBuffer.wrap(s.getBytes(charset0), 0, v);
        CharBuffer charBuffer0 = CharBuffer.allocate(v);
        CharsetDecoder charsetDecoder0 = charset0.newDecoder();
        charsetDecoder0.onMalformedInput(CodingErrorAction.IGNORE);
        charsetDecoder0.decode(byteBuffer0, charBuffer0, true);
        charsetDecoder0.flush(charBuffer0);
        return new String(charBuffer0.array(), 0, charBuffer0.position());
    }
}

