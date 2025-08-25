package org.chromium.net;

import java.net.InetAddress;
import java.util.List;
import org.chromium.base.annotations.CalledByNative;

public class DnsStatus {
    private final List mDnsServers;
    private final boolean mPrivateDnsActive;
    private final String mPrivateDnsServerName;
    private final String mSearchDomains;

    public DnsStatus(List list0, boolean z, String s, String s1) {
        this.mDnsServers = list0;
        this.mPrivateDnsActive = z;
        if(s == null) {
            s = "";
        }
        this.mPrivateDnsServerName = s;
        if(s1 == null) {
            s1 = "";
        }
        this.mSearchDomains = s1;
    }

    @CalledByNative
    public byte[][] getDnsServers() {
        byte[][] arr2_b = new byte[this.mDnsServers.size()][];
        for(int v = 0; v < this.mDnsServers.size(); ++v) {
            arr2_b[v] = ((InetAddress)this.mDnsServers.get(v)).getAddress();
        }
        return arr2_b;
    }

    @CalledByNative
    public boolean getPrivateDnsActive() {
        return this.mPrivateDnsActive;
    }

    @CalledByNative
    public String getPrivateDnsServerName() {
        return this.mPrivateDnsServerName;
    }

    @CalledByNative
    public String getSearchDomains() {
        return this.mSearchDomains;
    }
}

