package androidx.datastore.preferences.protobuf;

import com.google.protobuf.H;
import com.google.protobuf.P;
import com.google.protobuf.S;
import com.google.protobuf.V;
import com.google.protobuf.Z;
import com.google.protobuf.g;
import com.google.protobuf.o;
import com.google.protobuf.s;
import com.google.protobuf.t0;
import com.google.protobuf.v;
import com.google.protobuf.z;
import java.util.List;

public final class k {
    public final int a;
    public int b;
    public int c;
    public int d;
    public final Object e;

    public k(j j0) {
        this.a = 0;
        super();
        this.d = 0;
        this.e = j0;
        j0.b = this;
    }

    public k(o o0) {
        this.a = 1;
        super();
        this.d = 0;
        P.a(o0, "input");
        this.e = o0;
        o0.b = this;
    }

    public void A(x x0) {
        int v = this.b & 7;
        j j0 = (j)this.e;
        switch(v) {
            case 2: {
                int v1 = j0.v();
                if((v1 & 3) != 0) {
                    throw new A("Failed to parse the message.");  // 初始化器: Ljava/io/IOException;-><init>(Ljava/lang/String;)V
                }
                int v2 = j0.b();
                do {
                    ((U)x0).add(j0.o());
                }
                while(j0.b() < v2 + v1);
                return;
            }
            case 5: {
                break;
            }
            default: {
                throw A.b();
            }
        }
        while(true) {
            ((U)x0).add(j0.o());
            if(j0.c()) {
                break;
            }
            int v3 = j0.u();
            if(v3 != this.b) {
                this.d = v3;
                return;
            }
        }
    }

    public void B(List list0) {
        int v2;
        o o0 = (o)this.e;
        if(list0 instanceof H) {
            switch(this.b & 7) {
                case 2: {
                    int v = o0.A();
                    k.R(v);
                    int v1 = o0.d();
                    do {
                        ((H)list0).k(o0.t());
                    }
                    while(o0.d() < v1 + v);
                    return;
                }
                case 5: {
                    break;
                }
                default: {
                    throw S.c();
                }
            }
            do {
                ((H)list0).k(o0.t());
                if(o0.e()) {
                    return;
                }
                v2 = o0.z();
            }
            while(v2 == this.b);
            this.d = v2;
        }
        else {
            switch(this.b & 7) {
                case 2: {
                    int v3 = o0.A();
                    k.R(v3);
                    int v4 = o0.d();
                    do {
                        list0.add(o0.t());
                    }
                    while(o0.d() < v4 + v3);
                    return;
                }
                case 5: {
                    break;
                }
                default: {
                    throw S.c();
                }
            }
            while(true) {
                list0.add(o0.t());
                if(o0.e()) {
                    break;
                }
                int v5 = o0.z();
                if(v5 != this.b) {
                    this.d = v5;
                    return;
                }
            }
        }
    }

    public void C(x x0) {
        int v1;
        int v = this.b & 7;
        j j0 = (j)this.e;
        switch(v) {
            case 1: {
                do {
                    ((U)x0).add(j0.p());
                    if(j0.c()) {
                        return;
                    }
                    v1 = j0.u();
                }
                while(v1 == this.b);
                this.d = v1;
                return;
            }
            case 2: {
                int v2 = j0.v();
                if((v2 & 7) != 0) {
                    throw new A("Failed to parse the message.");  // 初始化器: Ljava/io/IOException;-><init>(Ljava/lang/String;)V
                }
                int v3 = j0.b();
                do {
                    ((U)x0).add(j0.p());
                }
                while(j0.b() < v3 + v2);
                return;
            }
            default: {
                throw A.b();
            }
        }
    }

    public void D(List list0) {
        int v5;
        int v2;
        o o0 = (o)this.e;
        if(list0 instanceof Z) {
            switch(this.b & 7) {
                case 1: {
                    break;
                }
                case 2: {
                    int v = o0.A();
                    k.S(v);
                    int v1 = o0.d();
                    do {
                        ((Z)list0).k(o0.u());
                    }
                    while(o0.d() < v1 + v);
                    return;
                }
                default: {
                    throw S.c();
                }
            }
            do {
                ((Z)list0).k(o0.u());
                if(o0.e()) {
                    return;
                }
                v2 = o0.z();
            }
            while(v2 == this.b);
            this.d = v2;
            return;
        }
        switch(this.b & 7) {
            case 1: {
                break;
            }
            case 2: {
                int v3 = o0.A();
                k.S(v3);
                int v4 = o0.d();
                do {
                    list0.add(o0.u());
                }
                while(o0.d() < v4 + v3);
                return;
            }
            default: {
                throw S.c();
            }
        }
        do {
            list0.add(o0.u());
            if(o0.e()) {
                return;
            }
            v5 = o0.z();
        }
        while(v5 == this.b);
        this.d = v5;
    }

    public void E(x x0) {
        int v1;
        int v = this.b & 7;
        j j0 = (j)this.e;
        switch(v) {
            case 0: {
                do {
                    ((U)x0).add(j0.q());
                    if(j0.c()) {
                        return;
                    }
                    v1 = j0.u();
                }
                while(v1 == this.b);
                this.d = v1;
                return;
            }
            case 2: {
                int v2 = j0.v();
                int v3 = j0.b() + v2;
                do {
                    ((U)x0).add(j0.q());
                }
                while(j0.b() < v3);
                this.O(v3);
                return;
            }
            default: {
                throw A.b();
            }
        }
    }

    public void F(List list0) {
        int v5;
        int v2;
        o o0 = (o)this.e;
        if(list0 instanceof H) {
            switch(this.b & 7) {
                case 0: {
                    break;
                }
                case 2: {
                    int v = o0.A();
                    int v1 = o0.d() + v;
                    do {
                        ((H)list0).k(o0.v());
                    }
                    while(o0.d() < v1);
                    this.O(v1);
                    return;
                }
                default: {
                    throw S.c();
                }
            }
            do {
                ((H)list0).k(o0.v());
                if(o0.e()) {
                    return;
                }
                v2 = o0.z();
            }
            while(v2 == this.b);
            this.d = v2;
            return;
        }
        switch(this.b & 7) {
            case 0: {
                break;
            }
            case 2: {
                int v3 = o0.A();
                int v4 = o0.d() + v3;
                do {
                    list0.add(o0.v());
                }
                while(o0.d() < v4);
                this.O(v4);
                return;
            }
            default: {
                throw S.c();
            }
        }
        do {
            list0.add(o0.v());
            if(o0.e()) {
                return;
            }
            v5 = o0.z();
        }
        while(v5 == this.b);
        this.d = v5;
    }

    public void G(x x0) {
        int v1;
        int v = this.b & 7;
        j j0 = (j)this.e;
        switch(v) {
            case 0: {
                do {
                    ((U)x0).add(j0.r());
                    if(j0.c()) {
                        return;
                    }
                    v1 = j0.u();
                }
                while(v1 == this.b);
                this.d = v1;
                return;
            }
            case 2: {
                int v2 = j0.v();
                int v3 = j0.b() + v2;
                do {
                    ((U)x0).add(j0.r());
                }
                while(j0.b() < v3);
                this.O(v3);
                return;
            }
            default: {
                throw A.b();
            }
        }
    }

    public void H(List list0) {
        int v5;
        int v2;
        o o0 = (o)this.e;
        if(list0 instanceof Z) {
            switch(this.b & 7) {
                case 0: {
                    break;
                }
                case 2: {
                    int v = o0.A();
                    int v1 = o0.d() + v;
                    do {
                        ((Z)list0).k(o0.w());
                    }
                    while(o0.d() < v1);
                    this.O(v1);
                    return;
                }
                default: {
                    throw S.c();
                }
            }
            do {
                ((Z)list0).k(o0.w());
                if(o0.e()) {
                    return;
                }
                v2 = o0.z();
            }
            while(v2 == this.b);
            this.d = v2;
            return;
        }
        switch(this.b & 7) {
            case 0: {
                break;
            }
            case 2: {
                int v3 = o0.A();
                int v4 = o0.d() + v3;
                do {
                    list0.add(o0.w());
                }
                while(o0.d() < v4);
                this.O(v4);
                return;
            }
            default: {
                throw S.c();
            }
        }
        do {
            list0.add(o0.w());
            if(o0.e()) {
                return;
            }
            v5 = o0.z();
        }
        while(v5 == this.b);
        this.d = v5;
    }

    public void I(x x0, boolean z) {
        int v;
        String s;
        if((this.b & 7) != 2) {
            throw A.b();
        }
        do {
            j j0 = (j)this.e;
            if(z) {
                this.P(2);
                s = j0.t();
            }
            else {
                this.P(2);
                s = j0.s();
            }
            ((U)x0).add(s);
            if(j0.c()) {
                return;
            }
            v = j0.u();
        }
        while(v == this.b);
        this.d = v;
    }

    public void J(List list0, boolean z) {
        int v1;
        String s;
        int v;
        if((this.b & 7) != 2) {
            throw S.c();
        }
        o o0 = (o)this.e;
        if(list0 instanceof V && !z) {
            do {
                ((V)list0).g(this.i());
                if(o0.e()) {
                    return;
                }
                v = o0.z();
            }
            while(v == this.b);
            this.d = v;
            return;
        }
        do {
            if(z) {
                this.P(2);
                s = o0.y();
            }
            else {
                this.P(2);
                s = o0.x();
            }
            list0.add(s);
            if(o0.e()) {
                return;
            }
            v1 = o0.z();
        }
        while(v1 == this.b);
        this.d = v1;
    }

    public void K(x x0) {
        int v1;
        int v = this.b & 7;
        j j0 = (j)this.e;
        switch(v) {
            case 0: {
                do {
                    ((U)x0).add(j0.v());
                    if(j0.c()) {
                        return;
                    }
                    v1 = j0.u();
                }
                while(v1 == this.b);
                this.d = v1;
                return;
            }
            case 2: {
                int v2 = j0.v();
                int v3 = j0.b() + v2;
                do {
                    ((U)x0).add(j0.v());
                }
                while(j0.b() < v3);
                this.O(v3);
                return;
            }
            default: {
                throw A.b();
            }
        }
    }

    public void L(List list0) {
        int v5;
        int v2;
        o o0 = (o)this.e;
        if(list0 instanceof H) {
            switch(this.b & 7) {
                case 0: {
                    break;
                }
                case 2: {
                    int v = o0.A();
                    int v1 = o0.d() + v;
                    do {
                        ((H)list0).k(o0.A());
                    }
                    while(o0.d() < v1);
                    this.O(v1);
                    return;
                }
                default: {
                    throw S.c();
                }
            }
            do {
                ((H)list0).k(o0.A());
                if(o0.e()) {
                    return;
                }
                v2 = o0.z();
            }
            while(v2 == this.b);
            this.d = v2;
            return;
        }
        switch(this.b & 7) {
            case 0: {
                break;
            }
            case 2: {
                int v3 = o0.A();
                int v4 = o0.d() + v3;
                do {
                    list0.add(o0.A());
                }
                while(o0.d() < v4);
                this.O(v4);
                return;
            }
            default: {
                throw S.c();
            }
        }
        do {
            list0.add(o0.A());
            if(o0.e()) {
                return;
            }
            v5 = o0.z();
        }
        while(v5 == this.b);
        this.d = v5;
    }

    public void M(x x0) {
        int v1;
        int v = this.b & 7;
        j j0 = (j)this.e;
        switch(v) {
            case 0: {
                do {
                    ((U)x0).add(j0.w());
                    if(j0.c()) {
                        return;
                    }
                    v1 = j0.u();
                }
                while(v1 == this.b);
                this.d = v1;
                return;
            }
            case 2: {
                int v2 = j0.v();
                int v3 = j0.b() + v2;
                do {
                    ((U)x0).add(j0.w());
                }
                while(j0.b() < v3);
                this.O(v3);
                return;
            }
            default: {
                throw A.b();
            }
        }
    }

    public void N(List list0) {
        int v5;
        int v2;
        o o0 = (o)this.e;
        if(list0 instanceof Z) {
            switch(this.b & 7) {
                case 0: {
                    break;
                }
                case 2: {
                    int v = o0.A();
                    int v1 = o0.d() + v;
                    do {
                        ((Z)list0).k(o0.B());
                    }
                    while(o0.d() < v1);
                    this.O(v1);
                    return;
                }
                default: {
                    throw S.c();
                }
            }
            do {
                ((Z)list0).k(o0.B());
                if(o0.e()) {
                    return;
                }
                v2 = o0.z();
            }
            while(v2 == this.b);
            this.d = v2;
            return;
        }
        switch(this.b & 7) {
            case 0: {
                break;
            }
            case 2: {
                int v3 = o0.A();
                int v4 = o0.d() + v3;
                do {
                    list0.add(o0.B());
                }
                while(o0.d() < v4);
                this.O(v4);
                return;
            }
            default: {
                throw S.c();
            }
        }
        do {
            list0.add(o0.B());
            if(o0.e()) {
                return;
            }
            v5 = o0.z();
        }
        while(v5 == this.b);
        this.d = v5;
    }

    public final void O(int v) {
        if(this.a != 0) {
            if(((o)this.e).d() != v) {
                throw S.g();
            }
            return;
        }
        if(((j)this.e).b() != v) {
            throw A.e();
        }
    }

    public final void P(int v) {
        if(this.a != 0) {
            if((this.b & 7) != v) {
                throw S.c();
            }
            return;
        }
        if((this.b & 7) != v) {
            throw A.b();
        }
    }

    public boolean Q() {
        j j0 = (j)this.e;
        if(!j0.c()) {
            return this.b == this.c ? false : j0.x(this.b);
        }
        return false;
    }

    public static void R(int v) {
        if((v & 3) != 0) {
            throw S.f();
        }
    }

    public static void S(int v) {
        if((v & 7) != 0) {
            throw S.f();
        }
    }

    public final int a() {
        if(this.a != 0) {
            int v = this.d;
            if(v != 0) {
                this.b = v;
                this.d = 0;
                return this.b == 0 || this.b == this.c ? 0x7FFFFFFF : this.b >>> 3;
            }
            this.b = ((o)this.e).z();
            return this.b == 0 || this.b == this.c ? 0x7FFFFFFF : this.b >>> 3;
        }
        int v1 = this.d;
        if(v1 != 0) {
            this.b = v1;
            this.d = 0;
            return this.b == 0 || this.b == this.c ? 0x7FFFFFFF : this.b >>> 3;
        }
        this.b = ((j)this.e).u();
        return this.b == 0 || this.b == this.c ? 0x7FFFFFFF : this.b >>> 3;
    }

    public void b(Object object0, W w0, androidx.datastore.preferences.protobuf.o o0) {
        int v1;
        try {
            v1 = this.c;
            this.c = this.b >>> 3 << 3 | 4;
            w0.e(object0, this, o0);
            if(this.b == this.c) {
                return;
            }
        }
        finally {
            this.c = v1;
        }
        throw new A("Failed to parse the message.");  // 初始化器: Ljava/io/IOException;-><init>(Ljava/lang/String;)V
    }

    public void c(Object object0, t0 t00, v v0) {
        int v2;
        try {
            v2 = this.c;
            this.c = this.b >>> 3 << 3 | 4;
            t00.i(object0, this, v0);
            if(this.b == this.c) {
                return;
            }
        }
        finally {
            this.c = v2;
        }
        throw S.f();
    }

    public void d(Object object0, W w0, androidx.datastore.preferences.protobuf.o o0) {
        j j0 = (j)this.e;
        int v = j0.v();
        if(j0.a >= 100) {
            throw new A("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");  // 初始化器: Ljava/io/IOException;-><init>(Ljava/lang/String;)V
        }
        int v1 = j0.e(v);
        ++j0.a;
        w0.e(object0, this, o0);
        j0.a(0);
        --j0.a;
        j0.d(v1);
    }

    public void e(Object object0, t0 t00, v v0) {
        o o0 = (o)this.e;
        int v1 = o0.A();
        if(o0.a >= 100) {
            throw new S("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");  // 初始化器: Ljava/io/IOException;-><init>(Ljava/lang/String;)V
        }
        int v2 = o0.i(v1);
        ++o0.a;
        t00.i(object0, this, v0);
        o0.a(0);
        --o0.a;
        o0.h(v2);
    }

    public void f(x x0) {
        int v1;
        int v = this.b & 7;
        j j0 = (j)this.e;
        switch(v) {
            case 0: {
                do {
                    ((U)x0).add(Boolean.valueOf(j0.f()));
                    if(j0.c()) {
                        return;
                    }
                    v1 = j0.u();
                }
                while(v1 == this.b);
                this.d = v1;
                return;
            }
            case 2: {
                int v2 = j0.v();
                int v3 = j0.b() + v2;
                do {
                    ((U)x0).add(Boolean.valueOf(j0.f()));
                }
                while(j0.b() < v3);
                this.O(v3);
                return;
            }
            default: {
                throw A.b();
            }
        }
    }

    public void g(List list0) {
        int v5;
        int v2;
        o o0 = (o)this.e;
        if(list0 instanceof g) {
            switch(this.b & 7) {
                case 0: {
                    break;
                }
                case 2: {
                    int v = o0.A();
                    int v1 = o0.d() + v;
                    do {
                        ((g)list0).k(o0.j());
                    }
                    while(o0.d() < v1);
                    this.O(v1);
                    return;
                }
                default: {
                    throw S.c();
                }
            }
            do {
                ((g)list0).k(o0.j());
                if(o0.e()) {
                    return;
                }
                v2 = o0.z();
            }
            while(v2 == this.b);
            this.d = v2;
            return;
        }
        switch(this.b & 7) {
            case 0: {
                break;
            }
            case 2: {
                int v3 = o0.A();
                int v4 = o0.d() + v3;
                do {
                    list0.add(Boolean.valueOf(o0.j()));
                }
                while(o0.d() < v4);
                this.O(v4);
                return;
            }
            default: {
                throw S.c();
            }
        }
        do {
            list0.add(Boolean.valueOf(o0.j()));
            if(o0.e()) {
                return;
            }
            v5 = o0.z();
        }
        while(v5 == this.b);
        this.d = v5;
    }

    public androidx.datastore.preferences.protobuf.g h() {
        this.P(2);
        return ((j)this.e).g();
    }

    public com.google.protobuf.k i() {
        this.P(2);
        return ((o)this.e).k();
    }

    public void j(x x0) {
        int v;
        if((this.b & 7) != 2) {
            throw A.b();
        }
        do {
            ((U)x0).add(this.h());
            j j0 = (j)this.e;
            if(j0.c()) {
                return;
            }
            v = j0.u();
        }
        while(v == this.b);
        this.d = v;
    }

    public void k(List list0) {
        int v;
        if((this.b & 7) != 2) {
            throw S.c();
        }
        do {
            list0.add(this.i());
            o o0 = (o)this.e;
            if(o0.e()) {
                return;
            }
            v = o0.z();
        }
        while(v == this.b);
        this.d = v;
    }

    public void l(x x0) {
        int v1;
        int v = this.b & 7;
        j j0 = (j)this.e;
        switch(v) {
            case 1: {
                do {
                    ((U)x0).add(j0.h());
                    if(j0.c()) {
                        return;
                    }
                    v1 = j0.u();
                }
                while(v1 == this.b);
                this.d = v1;
                return;
            }
            case 2: {
                int v2 = j0.v();
                if((v2 & 7) != 0) {
                    throw new A("Failed to parse the message.");  // 初始化器: Ljava/io/IOException;-><init>(Ljava/lang/String;)V
                }
                int v3 = j0.b();
                do {
                    ((U)x0).add(j0.h());
                }
                while(j0.b() < v3 + v2);
                return;
            }
            default: {
                throw A.b();
            }
        }
    }

    public void m(List list0) {
        int v5;
        int v2;
        o o0 = (o)this.e;
        if(list0 instanceof s) {
            switch(this.b & 7) {
                case 1: {
                    break;
                }
                case 2: {
                    int v = o0.A();
                    k.S(v);
                    int v1 = o0.d();
                    do {
                        ((s)list0).k(o0.l());
                    }
                    while(o0.d() < v1 + v);
                    return;
                }
                default: {
                    throw S.c();
                }
            }
            do {
                ((s)list0).k(o0.l());
                if(o0.e()) {
                    return;
                }
                v2 = o0.z();
            }
            while(v2 == this.b);
            this.d = v2;
            return;
        }
        switch(this.b & 7) {
            case 1: {
                break;
            }
            case 2: {
                int v3 = o0.A();
                k.S(v3);
                int v4 = o0.d();
                do {
                    list0.add(o0.l());
                }
                while(o0.d() < v4 + v3);
                return;
            }
            default: {
                throw S.c();
            }
        }
        do {
            list0.add(o0.l());
            if(o0.e()) {
                return;
            }
            v5 = o0.z();
        }
        while(v5 == this.b);
        this.d = v5;
    }

    public void n(x x0) {
        int v1;
        int v = this.b & 7;
        j j0 = (j)this.e;
        switch(v) {
            case 0: {
                do {
                    ((U)x0).add(j0.i());
                    if(j0.c()) {
                        return;
                    }
                    v1 = j0.u();
                }
                while(v1 == this.b);
                this.d = v1;
                return;
            }
            case 2: {
                int v2 = j0.v();
                int v3 = j0.b() + v2;
                do {
                    ((U)x0).add(j0.i());
                }
                while(j0.b() < v3);
                this.O(v3);
                return;
            }
            default: {
                throw A.b();
            }
        }
    }

    public void o(List list0) {
        int v5;
        int v2;
        o o0 = (o)this.e;
        if(list0 instanceof H) {
            switch(this.b & 7) {
                case 0: {
                    break;
                }
                case 2: {
                    int v = o0.A();
                    int v1 = o0.d() + v;
                    do {
                        ((H)list0).k(o0.m());
                    }
                    while(o0.d() < v1);
                    this.O(v1);
                    return;
                }
                default: {
                    throw S.c();
                }
            }
            do {
                ((H)list0).k(o0.m());
                if(o0.e()) {
                    return;
                }
                v2 = o0.z();
            }
            while(v2 == this.b);
            this.d = v2;
            return;
        }
        switch(this.b & 7) {
            case 0: {
                break;
            }
            case 2: {
                int v3 = o0.A();
                int v4 = o0.d() + v3;
                do {
                    list0.add(o0.m());
                }
                while(o0.d() < v4);
                this.O(v4);
                return;
            }
            default: {
                throw S.c();
            }
        }
        do {
            list0.add(o0.m());
            if(o0.e()) {
                return;
            }
            v5 = o0.z();
        }
        while(v5 == this.b);
        this.d = v5;
    }

    public Object p(r0 r00, Class class0, androidx.datastore.preferences.protobuf.o o0) {
        j j0 = (j)this.e;
        switch(r00.ordinal()) {
            case 0: {
                this.P(1);
                return j0.h();
            }
            case 1: {
                this.P(5);
                return j0.l();
            }
            case 2: {
                this.P(0);
                return j0.n();
            }
            case 3: {
                this.P(0);
                return j0.w();
            }
            case 4: {
                this.P(0);
                return j0.m();
            }
            case 5: {
                this.P(1);
                return j0.k();
            }
            case 6: {
                this.P(5);
                return j0.j();
            }
            case 7: {
                this.P(0);
                return Boolean.valueOf(j0.f());
            }
            case 8: {
                this.P(2);
                return j0.t();
            }
            case 10: {
                this.P(2);
                W w0 = T.c.a(class0);
                w w1 = w0.newInstance();
                this.d(w1, w0, o0);
                w0.c(w1);
                return w1;
            }
            case 11: {
                return this.h();
            }
            case 12: {
                this.P(0);
                return j0.v();
            }
            case 13: {
                this.P(0);
                return j0.i();
            }
            case 14: {
                this.P(5);
                return j0.o();
            }
            case 15: {
                this.P(1);
                return j0.p();
            }
            case 16: {
                this.P(0);
                return j0.q();
            }
            case 17: {
                this.P(0);
                return j0.r();
            }
            default: {
                throw new IllegalArgumentException("unsupported field type.");
            }
        }
    }

    public void q(x x0) {
        int v = this.b & 7;
        j j0 = (j)this.e;
        switch(v) {
            case 2: {
                int v1 = j0.v();
                if((v1 & 3) != 0) {
                    throw new A("Failed to parse the message.");  // 初始化器: Ljava/io/IOException;-><init>(Ljava/lang/String;)V
                }
                int v2 = j0.b();
                do {
                    ((U)x0).add(j0.j());
                }
                while(j0.b() < v2 + v1);
                return;
            }
            case 5: {
                break;
            }
            default: {
                throw A.b();
            }
        }
        while(true) {
            ((U)x0).add(j0.j());
            if(j0.c()) {
                break;
            }
            int v3 = j0.u();
            if(v3 != this.b) {
                this.d = v3;
                return;
            }
        }
    }

    public void r(List list0) {
        int v2;
        o o0 = (o)this.e;
        if(list0 instanceof H) {
            switch(this.b & 7) {
                case 2: {
                    int v = o0.A();
                    k.R(v);
                    int v1 = o0.d();
                    do {
                        ((H)list0).k(o0.n());
                    }
                    while(o0.d() < v1 + v);
                    return;
                }
                case 5: {
                    break;
                }
                default: {
                    throw S.c();
                }
            }
            do {
                ((H)list0).k(o0.n());
                if(o0.e()) {
                    return;
                }
                v2 = o0.z();
            }
            while(v2 == this.b);
            this.d = v2;
        }
        else {
            switch(this.b & 7) {
                case 2: {
                    int v3 = o0.A();
                    k.R(v3);
                    int v4 = o0.d();
                    do {
                        list0.add(o0.n());
                    }
                    while(o0.d() < v4 + v3);
                    return;
                }
                case 5: {
                    break;
                }
                default: {
                    throw S.c();
                }
            }
            while(true) {
                list0.add(o0.n());
                if(o0.e()) {
                    break;
                }
                int v5 = o0.z();
                if(v5 != this.b) {
                    this.d = v5;
                    return;
                }
            }
        }
    }

    public void s(x x0) {
        int v1;
        int v = this.b & 7;
        j j0 = (j)this.e;
        switch(v) {
            case 1: {
                do {
                    ((U)x0).add(j0.k());
                    if(j0.c()) {
                        return;
                    }
                    v1 = j0.u();
                }
                while(v1 == this.b);
                this.d = v1;
                return;
            }
            case 2: {
                int v2 = j0.v();
                if((v2 & 7) != 0) {
                    throw new A("Failed to parse the message.");  // 初始化器: Ljava/io/IOException;-><init>(Ljava/lang/String;)V
                }
                int v3 = j0.b();
                do {
                    ((U)x0).add(j0.k());
                }
                while(j0.b() < v3 + v2);
                return;
            }
            default: {
                throw A.b();
            }
        }
    }

    public void t(List list0) {
        int v5;
        int v2;
        o o0 = (o)this.e;
        if(list0 instanceof Z) {
            switch(this.b & 7) {
                case 1: {
                    break;
                }
                case 2: {
                    int v = o0.A();
                    k.S(v);
                    int v1 = o0.d();
                    do {
                        ((Z)list0).k(o0.o());
                    }
                    while(o0.d() < v1 + v);
                    return;
                }
                default: {
                    throw S.c();
                }
            }
            do {
                ((Z)list0).k(o0.o());
                if(o0.e()) {
                    return;
                }
                v2 = o0.z();
            }
            while(v2 == this.b);
            this.d = v2;
            return;
        }
        switch(this.b & 7) {
            case 1: {
                break;
            }
            case 2: {
                int v3 = o0.A();
                k.S(v3);
                int v4 = o0.d();
                do {
                    list0.add(o0.o());
                }
                while(o0.d() < v4 + v3);
                return;
            }
            default: {
                throw S.c();
            }
        }
        do {
            list0.add(o0.o());
            if(o0.e()) {
                return;
            }
            v5 = o0.z();
        }
        while(v5 == this.b);
        this.d = v5;
    }

    public void u(x x0) {
        int v = this.b & 7;
        j j0 = (j)this.e;
        switch(v) {
            case 2: {
                int v1 = j0.v();
                if((v1 & 3) != 0) {
                    throw new A("Failed to parse the message.");  // 初始化器: Ljava/io/IOException;-><init>(Ljava/lang/String;)V
                }
                int v2 = j0.b();
                do {
                    ((U)x0).add(j0.l());
                }
                while(j0.b() < v2 + v1);
                return;
            }
            case 5: {
                break;
            }
            default: {
                throw A.b();
            }
        }
        while(true) {
            ((U)x0).add(j0.l());
            if(j0.c()) {
                break;
            }
            int v3 = j0.u();
            if(v3 != this.b) {
                this.d = v3;
                return;
            }
        }
    }

    public void v(List list0) {
        int v2;
        o o0 = (o)this.e;
        if(list0 instanceof z) {
            switch(this.b & 7) {
                case 2: {
                    int v = o0.A();
                    k.R(v);
                    int v1 = o0.d();
                    do {
                        ((z)list0).k(o0.p());
                    }
                    while(o0.d() < v1 + v);
                    return;
                }
                case 5: {
                    break;
                }
                default: {
                    throw S.c();
                }
            }
            do {
                ((z)list0).k(o0.p());
                if(o0.e()) {
                    return;
                }
                v2 = o0.z();
            }
            while(v2 == this.b);
            this.d = v2;
        }
        else {
            switch(this.b & 7) {
                case 2: {
                    int v3 = o0.A();
                    k.R(v3);
                    int v4 = o0.d();
                    do {
                        list0.add(o0.p());
                    }
                    while(o0.d() < v4 + v3);
                    return;
                }
                case 5: {
                    break;
                }
                default: {
                    throw S.c();
                }
            }
            while(true) {
                list0.add(o0.p());
                if(o0.e()) {
                    break;
                }
                int v5 = o0.z();
                if(v5 != this.b) {
                    this.d = v5;
                    return;
                }
            }
        }
    }

    public void w(x x0) {
        int v1;
        int v = this.b & 7;
        j j0 = (j)this.e;
        switch(v) {
            case 0: {
                do {
                    ((U)x0).add(j0.m());
                    if(j0.c()) {
                        return;
                    }
                    v1 = j0.u();
                }
                while(v1 == this.b);
                this.d = v1;
                return;
            }
            case 2: {
                int v2 = j0.v();
                int v3 = j0.b() + v2;
                do {
                    ((U)x0).add(j0.m());
                }
                while(j0.b() < v3);
                this.O(v3);
                return;
            }
            default: {
                throw A.b();
            }
        }
    }

    public void x(List list0) {
        int v5;
        int v2;
        o o0 = (o)this.e;
        if(list0 instanceof H) {
            switch(this.b & 7) {
                case 0: {
                    break;
                }
                case 2: {
                    int v = o0.A();
                    int v1 = o0.d() + v;
                    do {
                        ((H)list0).k(o0.q());
                    }
                    while(o0.d() < v1);
                    this.O(v1);
                    return;
                }
                default: {
                    throw S.c();
                }
            }
            do {
                ((H)list0).k(o0.q());
                if(o0.e()) {
                    return;
                }
                v2 = o0.z();
            }
            while(v2 == this.b);
            this.d = v2;
            return;
        }
        switch(this.b & 7) {
            case 0: {
                break;
            }
            case 2: {
                int v3 = o0.A();
                int v4 = o0.d() + v3;
                do {
                    list0.add(o0.q());
                }
                while(o0.d() < v4);
                this.O(v4);
                return;
            }
            default: {
                throw S.c();
            }
        }
        do {
            list0.add(o0.q());
            if(o0.e()) {
                return;
            }
            v5 = o0.z();
        }
        while(v5 == this.b);
        this.d = v5;
    }

    public void y(x x0) {
        int v1;
        int v = this.b & 7;
        j j0 = (j)this.e;
        switch(v) {
            case 0: {
                do {
                    ((U)x0).add(j0.n());
                    if(j0.c()) {
                        return;
                    }
                    v1 = j0.u();
                }
                while(v1 == this.b);
                this.d = v1;
                return;
            }
            case 2: {
                int v2 = j0.v();
                int v3 = j0.b() + v2;
                do {
                    ((U)x0).add(j0.n());
                }
                while(j0.b() < v3);
                this.O(v3);
                return;
            }
            default: {
                throw A.b();
            }
        }
    }

    public void z(List list0) {
        int v5;
        int v2;
        o o0 = (o)this.e;
        if(list0 instanceof Z) {
            switch(this.b & 7) {
                case 0: {
                    break;
                }
                case 2: {
                    int v = o0.A();
                    int v1 = o0.d() + v;
                    do {
                        ((Z)list0).k(o0.r());
                    }
                    while(o0.d() < v1);
                    this.O(v1);
                    return;
                }
                default: {
                    throw S.c();
                }
            }
            do {
                ((Z)list0).k(o0.r());
                if(o0.e()) {
                    return;
                }
                v2 = o0.z();
            }
            while(v2 == this.b);
            this.d = v2;
            return;
        }
        switch(this.b & 7) {
            case 0: {
                break;
            }
            case 2: {
                int v3 = o0.A();
                int v4 = o0.d() + v3;
                do {
                    list0.add(o0.r());
                }
                while(o0.d() < v4);
                this.O(v4);
                return;
            }
            default: {
                throw S.c();
            }
        }
        do {
            list0.add(o0.r());
            if(o0.e()) {
                return;
            }
            v5 = o0.z();
        }
        while(v5 == this.b);
        this.d = v5;
    }
}

