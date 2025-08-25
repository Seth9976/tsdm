package H0;

import c1.o;
import com.dexterous.flutterlocalnotifications.g;
import java.io.Serializable;
import java.util.HashMap;

public final class b implements d, g {
    public final int i;
    public final o j;

    public b(o o0, int v) {
        this.i = v;
        this.j = o0;
        super();
    }

    @Override  // H0.d
    public void a(String s, HashMap hashMap0) {
        this.j.a("sqlite_error", s, hashMap0);
    }

    @Override  // com.dexterous.flutterlocalnotifications.g
    public void b(boolean z) {
        switch(this.i) {
            case 1: {
                this.j.b(Boolean.valueOf(z));
                return;
            }
            case 2: {
                this.j.b(Boolean.valueOf(z));
                return;
            }
            case 3: {
                this.j.b(Boolean.valueOf(z));
                return;
            }
            default: {
                this.j.b(Boolean.valueOf(z));
            }
        }
    }

    @Override  // com.dexterous.flutterlocalnotifications.g
    public void c() {
        switch(this.i) {
            case 1: {
                this.j.a("permissionRequestInProgress", "Another permission request is already in progress", null);
                return;
            }
            case 2: {
                this.j.a("permissionRequestInProgress", "Another permission request is already in progress", null);
                return;
            }
            case 3: {
                this.j.a("permissionRequestInProgress", "Another permission request is already in progress", null);
                return;
            }
            default: {
                this.j.a("permissionRequestInProgress", "Another permission request is already in progress", null);
            }
        }
    }

    @Override  // H0.d
    public void d(Serializable serializable0) {
        this.j.b(serializable0);
    }
}

