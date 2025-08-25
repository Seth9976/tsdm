package org.apache.tika.fork;

import java.lang.ref.WeakReference;

class MemoryURLStreamRecord {
    public byte[] data;
    public WeakReference url;

}

