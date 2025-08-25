package org.apache.tika.mime;

import j..util.function.Consumer.-CC;
import java.net.URL;
import java.util.function.Consumer;

public final class a implements Consumer {
    public final int a;

    public a(int v) {
        this.a = v;
        super();
    }

    @Override
    public final void accept(Object object0) {
        switch(this.a) {
            case 0: {
                MimeTypesFactory.lambda$create$0(((URL)object0));
                return;
            }
            case 1: {
                ((Process)object0).destroyForcibly();
                return;
            }
            default: {
                ((Process)object0).destroyForcibly();
            }
        }
    }

    @Override
    public final Consumer andThen(Consumer consumer0) {
        return Consumer.-CC.$default$andThen(this, consumer0);
    }
}

