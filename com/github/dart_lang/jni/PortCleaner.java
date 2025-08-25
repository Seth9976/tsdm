package com.github.dart_lang.jni;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;

class PortCleaner {
    class PortPhantom extends PhantomReference {
        PortPhantom next;
        final long port;
        PortPhantom prev;

        public PortPhantom() {
            super(null, null);
            this.prev = this;
            this.next = this;
            this.port = 0L;
        }

        public PortPhantom(Object object0, long v) {
            super(object0, portCleaner0.queue);
            this.prev = this;
            this.next = this;
            this.port = v;
            this.insert();
        }

        public void insert() {
            synchronized(PortCleaner.this.list) {
                this.prev = PortCleaner.this.list;
                PortPhantom portCleaner$PortPhantom1 = PortCleaner.this.list.next;
                this.next = portCleaner$PortPhantom1;
                portCleaner$PortPhantom1.prev = this;
                PortCleaner.this.list.next = this;
            }
        }

        private void remove() {
            synchronized(PortCleaner.this.list) {
                this.next.prev = this.prev;
                this.prev.next = this.next;
                this.prev = this;
                this.next = this;
            }
        }
    }

    private final PortPhantom list;
    private final ReferenceQueue queue;

    static {
        System.loadLibrary("dartjni");
    }

    public PortCleaner() {
        this.queue = new ReferenceQueue();
        this.list = new PortPhantom(this);
        Thread thread0 = new Thread(() -> while(true) {
            try {
                PortPhantom portCleaner$PortPhantom0 = (PortPhantom)this.queue.remove();
                portCleaner$PortPhantom0.remove();
                long v = portCleaner$PortPhantom0.port;
                if(v != 0L) {
                    PortCleaner.clean(v);
                }
            }
            catch(Throwable unused_ex) {
            }
        }, "PortCleaner");
        thread0.setDaemon(true);
        thread0.start();
    }

    private static native void clean(long arg0) {
    }

    // 检测为 Lambda 实现
    private void lambda$new$0() [...]

    public void register(Object object0, long v) {
        new PortPhantom(this, object0, v);
    }
}

