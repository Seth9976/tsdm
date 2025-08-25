package org.chromium.net;

import org.json.JSONObject;

public final class a implements ExperimentalOptionsPatch {
    public final int a;
    public final Object b;

    public a(Object object0, int v) {
        this.a = v;
        this.b = object0;
        super();
    }

    @Override  // org.chromium.net.ExperimentalCronetEngine$Builder$ExperimentalOptionsPatch
    public final void applyTo(JSONObject jSONObject0) {
        switch(this.a) {
            case 0: {
                Builder.lambda$setQuicOptions$0(((QuicOptions)this.b), jSONObject0);
                return;
            }
            case 1: {
                Builder.lambda$setDnsOptions$1(((DnsOptions)this.b), jSONObject0);
                return;
            }
            default: {
                Builder.lambda$setConnectionMigrationOptions$2(((ConnectionMigrationOptions)this.b), jSONObject0);
            }
        }
    }
}

