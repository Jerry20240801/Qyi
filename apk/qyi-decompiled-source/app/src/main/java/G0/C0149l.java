package g0;

import A.I;
import A.V;
import A.c0;
import android.view.Menu;
import android.view.MenuItem;
import android.view.ViewGroup;
import androidx.work.impl.WorkDatabase;
import g.InterfaceC0134l;
import g.LayoutInflaterFactory2C0122C;
import g.t;
import i.AbstractC0162b;
import i.InterfaceC0161a;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import n0.AbstractC0274f;

/* renamed from: g0.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0149l implements InterfaceC0161a {

    /* renamed from: a, reason: collision with root package name */
    public final Object f1894a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f1895b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0149l(WorkDatabase workDatabase) {
        this.f1894a = workDatabase;
        this.f1895b = new C0139b(workDatabase, 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // i.InterfaceC0161a
    public boolean a(AbstractC0162b abstractC0162b, Menu menu) {
        ViewGroup viewGroup = ((LayoutInflaterFactory2C0122C) this.f1895b).f1690A;
        WeakHashMap weakHashMap = V.f20a;
        I.c(viewGroup);
        return ((InterfaceC0161a) this.f1894a).a(abstractC0162b, menu);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // i.InterfaceC0161a
    public boolean b(AbstractC0162b abstractC0162b, MenuItem menuItem) {
        return ((InterfaceC0161a) this.f1894a).b(abstractC0162b, menuItem);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // i.InterfaceC0161a
    public boolean c(AbstractC0162b abstractC0162b, j.m mVar) {
        return ((InterfaceC0161a) this.f1894a).c(abstractC0162b, mVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // i.InterfaceC0161a
    public void d(AbstractC0162b abstractC0162b) {
        ((InterfaceC0161a) this.f1894a).d(abstractC0162b);
        LayoutInflaterFactory2C0122C layoutInflaterFactory2C0122C = (LayoutInflaterFactory2C0122C) this.f1895b;
        if (layoutInflaterFactory2C0122C.f1735w != null) {
            layoutInflaterFactory2C0122C.f1724l.getDecorView().removeCallbacks(layoutInflaterFactory2C0122C.f1736x);
        }
        if (layoutInflaterFactory2C0122C.f1734v != null) {
            c0 c0Var = layoutInflaterFactory2C0122C.f1737y;
            if (c0Var != null) {
                c0Var.b();
            }
            c0 c0VarA = V.a(layoutInflaterFactory2C0122C.f1734v);
            c0VarA.a(0.0f);
            layoutInflaterFactory2C0122C.f1737y = c0VarA;
            c0VarA.d(new t(2, this));
        }
        InterfaceC0134l interfaceC0134l = layoutInflaterFactory2C0122C.f1726n;
        if (interfaceC0134l != null) {
            interfaceC0134l.onSupportActionModeFinished(layoutInflaterFactory2C0122C.f1733u);
        }
        layoutInflaterFactory2C0122C.f1733u = null;
        ViewGroup viewGroup = layoutInflaterFactory2C0122C.f1690A;
        WeakHashMap weakHashMap = V.f20a;
        I.c(viewGroup);
        layoutInflaterFactory2C0122C.J();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean e(C0147j c0147j) {
        boolean zContainsKey;
        synchronized (this.f1894a) {
            zContainsKey = ((LinkedHashMap) this.f1895b).containsKey(c0147j);
        }
        return zContainsKey;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Y.n f(C0147j c0147j) {
        Y.n nVar;
        z0.i.e(c0147j, "id");
        synchronized (this.f1894a) {
            nVar = (Y.n) ((LinkedHashMap) this.f1895b).remove(c0147j);
        }
        return nVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public List g(String str) {
        List listO;
        z0.i.e(str, "workSpecId");
        synchronized (this.f1894a) {
            try {
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.f1895b;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (z0.i.a(((C0147j) entry.getKey()).f1890a, str)) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                Iterator it = linkedHashMap2.keySet().iterator();
                while (it.hasNext()) {
                    ((LinkedHashMap) this.f1895b).remove((C0147j) it.next());
                }
                listO = AbstractC0274f.O(linkedHashMap2.values());
            } catch (Throwable th) {
                throw th;
            }
        }
        return listO;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Y.n h(C0147j c0147j) {
        Y.n nVar;
        synchronized (this.f1894a) {
            try {
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.f1895b;
                Object nVar2 = linkedHashMap.get(c0147j);
                if (nVar2 == null) {
                    nVar2 = new Y.n(c0147j);
                    linkedHashMap.put(c0147j, nVar2);
                }
                nVar = (Y.n) nVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return nVar;
    }

    public C0149l() {
        this.f1894a = new Object();
        this.f1895b = new LinkedHashMap();
    }

    public C0149l(LayoutInflaterFactory2C0122C layoutInflaterFactory2C0122C, InterfaceC0161a interfaceC0161a) {
        this.f1895b = layoutInflaterFactory2C0122C;
        this.f1894a = interfaceC0161a;
    }
}
