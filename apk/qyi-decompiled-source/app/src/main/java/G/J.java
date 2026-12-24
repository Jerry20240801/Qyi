package g;

import A.V;
import android.content.Context;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.Window;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;
import k.C0214k;
import k.Z0;
import k.e1;

/* loaded from: classes.dex */
public final class J extends AbstractC0123a {

    /* renamed from: a, reason: collision with root package name */
    public final e1 f1753a;

    /* renamed from: b, reason: collision with root package name */
    public final Window.Callback f1754b;

    /* renamed from: c, reason: collision with root package name */
    public final I f1755c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f1756d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f1757e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f1758f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f1759g = new ArrayList();
    public final F.b h = new F.b(5, this);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public J(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        I i2 = new I(this);
        toolbar.getClass();
        e1 e1Var = new e1(toolbar, false);
        this.f1753a = e1Var;
        callback.getClass();
        this.f1754b = callback;
        e1Var.f2422k = callback;
        toolbar.setOnMenuItemClickListener(i2);
        if (!e1Var.f2419g) {
            e1Var.h = charSequence;
            if ((e1Var.f2414b & 8) != 0) {
                Toolbar toolbar2 = e1Var.f2413a;
                toolbar2.setTitle(charSequence);
                if (e1Var.f2419g) {
                    V.i(toolbar2.getRootView(), charSequence);
                }
            }
        }
        this.f1755c = new I(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g.AbstractC0123a
    public final boolean a() {
        C0214k c0214k;
        ActionMenuView actionMenuView = this.f1753a.f2413a.f1068a;
        return (actionMenuView == null || (c0214k = actionMenuView.f1027t) == null || !c0214k.e()) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g.AbstractC0123a
    public final boolean b() {
        j.o oVar;
        Z0 z02 = this.f1753a.f2413a.f1060M;
        if (z02 == null || (oVar = z02.f2390b) == null) {
            return false;
        }
        if (z02 == null) {
            oVar = null;
        }
        if (oVar == null) {
            return true;
        }
        oVar.collapseActionView();
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g.AbstractC0123a
    public final void c(boolean z2) {
        if (z2 == this.f1758f) {
            return;
        }
        this.f1758f = z2;
        ArrayList arrayList = this.f1759g;
        if (arrayList.size() <= 0) {
            return;
        }
        I0.a.d(arrayList.get(0));
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g.AbstractC0123a
    public final int d() {
        return this.f1753a.f2414b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g.AbstractC0123a
    public final Context e() {
        return this.f1753a.f2413a.getContext();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g.AbstractC0123a
    public final boolean f() {
        e1 e1Var = this.f1753a;
        Toolbar toolbar = e1Var.f2413a;
        F.b bVar = this.h;
        toolbar.removeCallbacks(bVar);
        Toolbar toolbar2 = e1Var.f2413a;
        WeakHashMap weakHashMap = V.f20a;
        toolbar2.postOnAnimation(bVar);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g.AbstractC0123a
    public final void h() {
        this.f1753a.f2413a.removeCallbacks(this.h);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g.AbstractC0123a
    public final boolean i(int i2, KeyEvent keyEvent) {
        Menu menuP = p();
        if (menuP == null) {
            return false;
        }
        menuP.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuP.performShortcut(i2, keyEvent, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g.AbstractC0123a
    public final boolean j(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            k();
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g.AbstractC0123a
    public final boolean k() {
        return this.f1753a.f2413a.u();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g.AbstractC0123a
    public final void n(CharSequence charSequence) {
        e1 e1Var = this.f1753a;
        if (e1Var.f2419g) {
            return;
        }
        e1Var.h = charSequence;
        if ((e1Var.f2414b & 8) != 0) {
            Toolbar toolbar = e1Var.f2413a;
            toolbar.setTitle(charSequence);
            if (e1Var.f2419g) {
                V.i(toolbar.getRootView(), charSequence);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Menu p() {
        boolean z2 = this.f1757e;
        e1 e1Var = this.f1753a;
        if (!z2) {
            N.k kVar = new N.k(this);
            I i2 = new I(this);
            Toolbar toolbar = e1Var.f2413a;
            toolbar.f1061N = kVar;
            toolbar.f1062O = i2;
            ActionMenuView actionMenuView = toolbar.f1068a;
            if (actionMenuView != null) {
                actionMenuView.f1028u = kVar;
                actionMenuView.f1029v = i2;
            }
            this.f1757e = true;
        }
        return e1Var.f2413a.getMenu();
    }

    @Override // g.AbstractC0123a
    public final void g() {
    }

    @Override // g.AbstractC0123a
    public final void l(boolean z2) {
    }

    @Override // g.AbstractC0123a
    public final void m(boolean z2) {
    }
}
