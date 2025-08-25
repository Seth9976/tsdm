package n;

import A.c;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.os.Build.VERSION;
import android.util.Log;
import android.view.KeyCharacterMap.KeyData;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem.OnMenuItemClickListener;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.appcompat.widget.ActionMenuView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import o.B0;
import o.m;
import o.n;

public class i implements Menu {
    public final Context a;
    public final Resources b;
    public boolean c;
    public final boolean d;
    public m e;
    public final ArrayList f;
    public final ArrayList g;
    public boolean h;
    public final ArrayList i;
    public final ArrayList j;
    public boolean k;
    public CharSequence l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public final ArrayList q;
    public final CopyOnWriteArrayList r;
    public j s;
    public boolean t;
    public static final int[] u;

    static {
        i.u = new int[]{1, 4, 5, 3, 2, 0};
    }

    public i(Context context0) {
        boolean z1;
        boolean z = false;
        this.m = false;
        this.n = false;
        this.o = false;
        this.p = false;
        this.q = new ArrayList();
        this.r = new CopyOnWriteArrayList();
        this.t = false;
        this.a = context0;
        Resources resources0 = context0.getResources();
        this.b = resources0;
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = true;
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = true;
        if(resources0.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration0 = ViewConfiguration.get(context0);
            if(Build.VERSION.SDK_INT >= 28) {
                z1 = c.q(viewConfiguration0);
            }
            else {
                Resources resources1 = context0.getResources();
                int v = resources1.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android");
                z1 = v != 0 && resources1.getBoolean(v);
            }
            if(z1) {
                z = true;
            }
        }
        this.d = z;
    }

    public final j a(int v, int v1, int v2, CharSequence charSequence0) {
        int v6;
        int v3 = (0xFFFF0000 & v2) >> 16;
        if(v3 < 0 || v3 >= 6) {
            throw new IllegalArgumentException("order does not contain a valid category.");
        }
        int v4 = i.u[v3] << 16 | 0xFFFF & v2;
        j j0 = new j(this, v, v1, v2, v4, charSequence0);
        ArrayList arrayList0 = this.f;
        for(int v5 = arrayList0.size() - 1; true; --v5) {
            v6 = 0;
            if(v5 < 0) {
                break;
            }
            if(((j)arrayList0.get(v5)).d <= v4) {
                v6 = v5 + 1;
                break;
            }
        }
        arrayList0.add(v6, j0);
        this.o(true);
        return j0;
    }

    @Override  // android.view.Menu
    public final MenuItem add(int v) {
        return this.a(0, 0, 0, this.b.getString(v));
    }

    @Override  // android.view.Menu
    public final MenuItem add(int v, int v1, int v2, int v3) {
        return this.a(v, v1, v2, this.b.getString(v3));
    }

    @Override  // android.view.Menu
    public final MenuItem add(int v, int v1, int v2, CharSequence charSequence0) {
        return this.a(v, v1, v2, charSequence0);
    }

    @Override  // android.view.Menu
    public final MenuItem add(CharSequence charSequence0) {
        return this.a(0, 0, 0, charSequence0);
    }

    @Override  // android.view.Menu
    public final int addIntentOptions(int v, int v1, int v2, ComponentName componentName0, Intent[] arr_intent, Intent intent0, int v3, MenuItem[] arr_menuItem) {
        PackageManager packageManager0 = this.a.getPackageManager();
        List list0 = packageManager0.queryIntentActivityOptions(componentName0, arr_intent, intent0, 0);
        int v5 = list0 == null ? 0 : list0.size();
        if((v3 & 1) == 0) {
            this.removeGroup(v);
        }
        for(int v4 = 0; v4 < v5; ++v4) {
            ResolveInfo resolveInfo0 = (ResolveInfo)list0.get(v4);
            Intent intent1 = new Intent((resolveInfo0.specificIndex >= 0 ? arr_intent[resolveInfo0.specificIndex] : intent0));
            intent1.setComponent(new ComponentName(resolveInfo0.activityInfo.applicationInfo.packageName, resolveInfo0.activityInfo.name));
            j j0 = this.a(v, v1, v2, resolveInfo0.loadLabel(packageManager0));
            j0.setIcon(resolveInfo0.loadIcon(packageManager0));
            j0.g = intent1;
            if(arr_menuItem != null) {
                int v6 = resolveInfo0.specificIndex;
                if(v6 >= 0) {
                    arr_menuItem[v6] = j0;
                }
            }
        }
        return v5;
    }

    @Override  // android.view.Menu
    public final SubMenu addSubMenu(int v) {
        return this.addSubMenu(0, 0, 0, this.b.getString(v));
    }

    @Override  // android.view.Menu
    public final SubMenu addSubMenu(int v, int v1, int v2, int v3) {
        return this.addSubMenu(v, v1, v2, this.b.getString(v3));
    }

    @Override  // android.view.Menu
    public final SubMenu addSubMenu(int v, int v1, int v2, CharSequence charSequence0) {
        j j0 = this.a(v, v1, v2, charSequence0);
        s s0 = new s(this.a, this, j0);
        j0.o = s0;
        s0.setHeaderTitle(j0.e);
        return s0;
    }

    @Override  // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence0) {
        return this.addSubMenu(0, 0, 0, charSequence0);
    }

    public final void b(o o0, Context context0) {
        WeakReference weakReference0 = new WeakReference(o0);
        this.r.add(weakReference0);
        o0.b(context0, this);
        this.k = true;
    }

    public final void c(boolean z) {
        if(this.p) {
            return;
        }
        this.p = true;
        CopyOnWriteArrayList copyOnWriteArrayList0 = this.r;
        for(Object object0: copyOnWriteArrayList0) {
            WeakReference weakReference0 = (WeakReference)object0;
            o o0 = (o)weakReference0.get();
            if(o0 == null) {
                copyOnWriteArrayList0.remove(weakReference0);
            }
            else {
                o0.a(this, z);
            }
        }
        this.p = false;
    }

    @Override  // android.view.Menu
    public final void clear() {
        j j0 = this.s;
        if(j0 != null) {
            this.d(j0);
        }
        this.f.clear();
        this.o(true);
    }

    public final void clearHeader() {
        this.l = null;
        this.o(false);
    }

    @Override  // android.view.Menu
    public final void close() {
        this.c(true);
    }

    public boolean d(j j0) {
        CopyOnWriteArrayList copyOnWriteArrayList0 = this.r;
        boolean z = false;
        if(!copyOnWriteArrayList0.isEmpty() && this.s == j0) {
            this.s();
            for(Object object0: copyOnWriteArrayList0) {
                WeakReference weakReference0 = (WeakReference)object0;
                o o0 = (o)weakReference0.get();
                if(o0 == null) {
                    copyOnWriteArrayList0.remove(weakReference0);
                }
                else {
                    z = o0.k(j0);
                    if(z) {
                        break;
                    }
                }
            }
            this.r();
            if(z) {
                this.s = null;
            }
        }
        return z;
    }

    public boolean e(i i0, MenuItem menuItem0) {
        m m0 = this.e;
        if(m0 != null) {
            n n0 = ((ActionMenuView)m0.i).G;
            if(n0 != null) {
                Iterator iterator0 = ((CopyOnWriteArrayList)((B0)n0).a.O.j).iterator();
                if(iterator0.hasNext()) {
                    Object object0 = iterator0.next();
                    object0.getClass();
                    throw new ClassCastException();
                }
            }
        }
        return false;
    }

    public boolean f(j j0) {
        CopyOnWriteArrayList copyOnWriteArrayList0 = this.r;
        boolean z = false;
        if(copyOnWriteArrayList0.isEmpty()) {
            return false;
        }
        this.s();
        for(Object object0: copyOnWriteArrayList0) {
            WeakReference weakReference0 = (WeakReference)object0;
            o o0 = (o)weakReference0.get();
            if(o0 == null) {
                copyOnWriteArrayList0.remove(weakReference0);
            }
            else {
                z = o0.j(j0);
                if(z) {
                    break;
                }
            }
        }
        this.r();
        if(z) {
            this.s = j0;
        }
        return z;
    }

    @Override  // android.view.Menu
    public final MenuItem findItem(int v) {
        ArrayList arrayList0 = this.f;
        int v1 = arrayList0.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            MenuItem menuItem0 = (j)arrayList0.get(v2);
            if(menuItem0.a == v) {
                return menuItem0;
            }
            if(((j)menuItem0).hasSubMenu()) {
                MenuItem menuItem1 = menuItem0.o.findItem(v);
                if(menuItem1 != null) {
                    return menuItem1;
                }
            }
        }
        return null;
    }

    public final j g(int v, KeyEvent keyEvent0) {
        ArrayList arrayList0 = this.q;
        arrayList0.clear();
        this.h(arrayList0, v, keyEvent0);
        if(!arrayList0.isEmpty()) {
            int v1 = keyEvent0.getMetaState();
            KeyCharacterMap.KeyData keyCharacterMap$KeyData0 = new KeyCharacterMap.KeyData();
            keyEvent0.getKeyData(keyCharacterMap$KeyData0);
            int v2 = arrayList0.size();
            if(v2 == 1) {
                return (j)arrayList0.get(0);
            }
            boolean z = this.m();
            for(int v3 = 0; v3 < v2; ++v3) {
                j j0 = (j)arrayList0.get(v3);
                int v4 = z ? j0.j : j0.h;
                if(v4 == keyCharacterMap$KeyData0.meta[0] && (v1 & 2) == 0 || v4 == keyCharacterMap$KeyData0.meta[2] && (v1 & 2) != 0 || z && v4 == 8 && v == 67) {
                    return j0;
                }
            }
        }
        return null;
    }

    @Override  // android.view.Menu
    public final MenuItem getItem(int v) {
        return (MenuItem)this.f.get(v);
    }

    public final void h(ArrayList arrayList0, int v, KeyEvent keyEvent0) {
        boolean z = this.m();
        int v1 = keyEvent0.getModifiers();
        KeyCharacterMap.KeyData keyCharacterMap$KeyData0 = new KeyCharacterMap.KeyData();
        if(keyEvent0.getKeyData(keyCharacterMap$KeyData0) || v == 67) {
            ArrayList arrayList1 = this.f;
            int v2 = arrayList1.size();
            for(int v3 = 0; v3 < v2; ++v3) {
                j j0 = (j)arrayList1.get(v3);
                if(j0.hasSubMenu()) {
                    j0.o.h(arrayList0, v, keyEvent0);
                }
                int v4 = z ? j0.j : j0.h;
                if((v1 & 0x1100F) == ((z ? j0.k : j0.i) & 0x1100F) && v4 != 0 && ((v4 == keyCharacterMap$KeyData0.meta[0] || v4 == keyCharacterMap$KeyData0.meta[2] || z && v4 == 8 && v == 67) && j0.isEnabled())) {
                    arrayList0.add(j0);
                }
            }
        }
    }

    @Override  // android.view.Menu
    public final boolean hasVisibleItems() {
        ArrayList arrayList0 = this.f;
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            if(((j)arrayList0.get(v1)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public final void i() {
        ArrayList arrayList0 = this.k();
        if(!this.k) {
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList0 = this.r;
        boolean z = false;
        for(Object object0: copyOnWriteArrayList0) {
            WeakReference weakReference0 = (WeakReference)object0;
            o o0 = (o)weakReference0.get();
            if(o0 == null) {
                copyOnWriteArrayList0.remove(weakReference0);
            }
            else {
                z |= o0.e();
            }
        }
        ArrayList arrayList1 = this.i;
        ArrayList arrayList2 = this.j;
        if(z) {
            arrayList1.clear();
            arrayList2.clear();
            int v = arrayList0.size();
            for(int v1 = 0; v1 < v; ++v1) {
                j j0 = (j)arrayList0.get(v1);
                if((j0.x & 0x20) == 0x20) {
                    arrayList1.add(j0);
                }
                else {
                    arrayList2.add(j0);
                }
            }
        }
        else {
            arrayList1.clear();
            arrayList2.clear();
            arrayList2.addAll(this.k());
        }
        this.k = false;
    }

    @Override  // android.view.Menu
    public final boolean isShortcutKey(int v, KeyEvent keyEvent0) {
        return this.g(v, keyEvent0) != null;
    }

    public i j() {
        return this;
    }

    public final ArrayList k() {
        ArrayList arrayList0 = this.g;
        if(!this.h) {
            return arrayList0;
        }
        arrayList0.clear();
        ArrayList arrayList1 = this.f;
        int v = arrayList1.size();
        for(int v1 = 0; v1 < v; ++v1) {
            j j0 = (j)arrayList1.get(v1);
            if(j0.isVisible()) {
                arrayList0.add(j0);
            }
        }
        this.h = false;
        this.k = true;
        return arrayList0;
    }

    public boolean l() {
        return this.t;
    }

    public boolean m() {
        return this.c;
    }

    public boolean n() {
        return this.d;
    }

    public final void o(boolean z) {
        if(this.m) {
            this.n = true;
            if(z) {
                this.o = true;
            }
        }
        else {
            if(z) {
                this.h = true;
                this.k = true;
            }
            CopyOnWriteArrayList copyOnWriteArrayList0 = this.r;
            if(!copyOnWriteArrayList0.isEmpty()) {
                this.s();
                for(Object object0: copyOnWriteArrayList0) {
                    WeakReference weakReference0 = (WeakReference)object0;
                    o o0 = (o)weakReference0.get();
                    if(o0 == null) {
                        copyOnWriteArrayList0.remove(weakReference0);
                    }
                    else {
                        o0.g();
                    }
                }
                this.r();
            }
        }
    }

    public final boolean p(MenuItem menuItem0, k k0, int v) {
        boolean z1;
        boolean z = false;
        if(((j)menuItem0) != null && ((j)menuItem0).isEnabled()) {
            MenuItem.OnMenuItemClickListener menuItem$OnMenuItemClickListener0 = ((j)menuItem0).p;
            if(menuItem$OnMenuItemClickListener0 == null || !menuItem$OnMenuItemClickListener0.onMenuItemClick(((j)menuItem0))) {
                i i0 = ((j)menuItem0).n;
                if(i0.e(i0, ((j)menuItem0))) {
                    z1 = true;
                }
                else {
                    Intent intent0 = ((j)menuItem0).g;
                    if(intent0 == null) {
                        z1 = false;
                    }
                    else {
                        try {
                            i0.a.startActivity(intent0);
                            z1 = true;
                        }
                        catch(ActivityNotFoundException activityNotFoundException0) {
                            Log.e("MenuItemImpl", "Can\'t find activity to handle intent; ignoring", activityNotFoundException0);
                            z1 = false;
                        }
                    }
                }
            }
            else {
                z1 = true;
            }
            if((((j)menuItem0).y & 8) != 0 && ((j)menuItem0).z != null) {
                z1 |= ((j)menuItem0).expandActionView();
                if(z1) {
                    this.c(true);
                    return true;
                }
            }
            else if(((j)menuItem0).hasSubMenu()) {
                if((v & 4) == 0) {
                    this.c(false);
                }
                if(!((j)menuItem0).hasSubMenu()) {
                    s s0 = new s(this.a, this, ((j)menuItem0));
                    ((j)menuItem0).o = s0;
                    s0.setHeaderTitle(((j)menuItem0).e);
                }
                s s1 = ((j)menuItem0).o;
                CopyOnWriteArrayList copyOnWriteArrayList0 = this.r;
                if(!copyOnWriteArrayList0.isEmpty()) {
                    if(k0 != null) {
                        z = k0.d(s1);
                    }
                    for(Object object0: copyOnWriteArrayList0) {
                        WeakReference weakReference0 = (WeakReference)object0;
                        o o0 = (o)weakReference0.get();
                        if(o0 == null) {
                            copyOnWriteArrayList0.remove(weakReference0);
                        }
                        else if(!z) {
                            z = o0.d(s1);
                        }
                    }
                }
                z1 |= z;
                if(!z1) {
                    this.c(true);
                }
            }
            else if((v & 1) == 0) {
                this.c(true);
                return z1;
            }
            return z1;
        }
        return false;
    }

    @Override  // android.view.Menu
    public final boolean performIdentifierAction(int v, int v1) {
        return this.p(this.findItem(v), null, v1);
    }

    @Override  // android.view.Menu
    public final boolean performShortcut(int v, KeyEvent keyEvent0, int v1) {
        j j0 = this.g(v, keyEvent0);
        boolean z = j0 == null ? false : this.p(j0, null, v1);
        if((v1 & 2) != 0) {
            this.c(true);
        }
        return z;
    }

    public final void q(int v, CharSequence charSequence0, int v1, View view0) {
        if(view0 == null) {
            if(v > 0) {
                this.l = this.b.getText(v);
            }
            else if(charSequence0 != null) {
                this.l = charSequence0;
            }
            if(v1 > 0) {
                this.a.getDrawable(v1);
            }
        }
        else {
            this.l = null;
        }
        this.o(false);
    }

    public final void r() {
        this.m = false;
        if(this.n) {
            this.n = false;
            this.o(this.o);
        }
    }

    @Override  // android.view.Menu
    public final void removeGroup(int v) {
        ArrayList arrayList0 = this.f;
        int v1 = arrayList0.size();
        int v3;
        for(v3 = 0; true; ++v3) {
            if(v3 >= v1) {
                v3 = -1;
                break;
            }
            if(((j)arrayList0.get(v3)).b == v) {
                break;
            }
        }
        if(v3 >= 0) {
            int v4 = arrayList0.size();
            for(int v2 = 0; v2 < v4 - v3 && ((j)arrayList0.get(v3)).b == v; ++v2) {
                ArrayList arrayList1 = this.f;
                if(v3 < arrayList1.size()) {
                    arrayList1.remove(v3);
                }
            }
            this.o(true);
        }
    }

    @Override  // android.view.Menu
    public final void removeItem(int v) {
        ArrayList arrayList0 = this.f;
        int v1 = arrayList0.size();
        int v2;
        for(v2 = 0; true; ++v2) {
            if(v2 >= v1) {
                v2 = -1;
                break;
            }
            if(((j)arrayList0.get(v2)).a == v) {
                break;
            }
        }
        if(v2 >= 0) {
            ArrayList arrayList1 = this.f;
            if(v2 < arrayList1.size()) {
                arrayList1.remove(v2);
                this.o(true);
            }
        }
    }

    public final void s() {
        if(!this.m) {
            this.m = true;
            this.n = false;
            this.o = false;
        }
    }

    @Override  // android.view.Menu
    public final void setGroupCheckable(int v, boolean z, boolean z1) {
        ArrayList arrayList0 = this.f;
        int v1 = arrayList0.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            j j0 = (j)arrayList0.get(v2);
            if(j0.b == v) {
                j0.x = j0.x & -5 | (z1 ? 4 : 0);
                j0.setCheckable(z);
            }
        }
    }

    @Override  // android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.t = z;
    }

    @Override  // android.view.Menu
    public final void setGroupEnabled(int v, boolean z) {
        ArrayList arrayList0 = this.f;
        int v1 = arrayList0.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            j j0 = (j)arrayList0.get(v2);
            if(j0.b == v) {
                j0.setEnabled(z);
            }
        }
    }

    @Override  // android.view.Menu
    public final void setGroupVisible(int v, boolean z) {
        ArrayList arrayList0 = this.f;
        int v1 = arrayList0.size();
        boolean z1 = false;
        for(int v2 = 0; v2 < v1; ++v2) {
            j j0 = (j)arrayList0.get(v2);
            if(j0.b == v) {
                int v3 = j0.x;
                int v4 = v3 & -9 | (z ? 0 : 8);
                j0.x = v4;
                if(v3 != v4) {
                    z1 = true;
                }
            }
        }
        if(z1) {
            this.o(true);
        }
    }

    @Override  // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.c = z;
        this.o(false);
    }

    @Override  // android.view.Menu
    public final int size() {
        return this.f.size();
    }
}

