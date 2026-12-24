package g;

import android.content.Context;
import android.content.IntentFilter;
import android.view.MenuItem;
import e0.C0109d;
import n.C0267k;

/* loaded from: classes.dex */
public abstract class z {

    /* renamed from: a, reason: collision with root package name */
    public Object f1871a;

    /* renamed from: b, reason: collision with root package name */
    public Object f1872b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public z(Context context) {
        this.f1871a = context;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void c() {
        C0109d c0109d = (C0109d) this.f1871a;
        if (c0109d != null) {
            try {
                ((LayoutInflaterFactory2C0122C) this.f1872b).f1723k.unregisterReceiver(c0109d);
            } catch (IllegalArgumentException unused) {
            }
            this.f1871a = null;
        }
    }

    public abstract IntentFilter d();

    public abstract int e();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public MenuItem f(MenuItem menuItem) {
        if (!(menuItem instanceof v.a)) {
            return menuItem;
        }
        v.a aVar = (v.a) menuItem;
        if (((C0267k) this.f1872b) == null) {
            this.f1872b = new C0267k();
        }
        MenuItem menuItem2 = (MenuItem) ((C0267k) this.f1872b).getOrDefault(aVar, null);
        if (menuItem2 != null) {
            return menuItem2;
        }
        j.t tVar = new j.t((Context) this.f1871a, aVar);
        ((C0267k) this.f1872b).put(aVar, tVar);
        return tVar;
    }

    public abstract void g();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void h() {
        c();
        IntentFilter intentFilterD = d();
        if (intentFilterD.countActions() == 0) {
            return;
        }
        if (((C0109d) this.f1871a) == null) {
            this.f1871a = new C0109d(1, this);
        }
        ((LayoutInflaterFactory2C0122C) this.f1872b).f1723k.registerReceiver((C0109d) this.f1871a, intentFilterD);
    }

    public z(LayoutInflaterFactory2C0122C layoutInflaterFactory2C0122C) {
        this.f1872b = layoutInflaterFactory2C0122C;
    }
}
