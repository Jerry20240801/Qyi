package j;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;
import g.C0127e;
import g.DialogC0131i;

/* loaded from: classes.dex */
public final class i implements y, AdapterView.OnItemClickListener {

    /* renamed from: a, reason: collision with root package name */
    public Context f2169a;

    /* renamed from: b, reason: collision with root package name */
    public LayoutInflater f2170b;

    /* renamed from: c, reason: collision with root package name */
    public m f2171c;

    /* renamed from: d, reason: collision with root package name */
    public ExpandedMenuView f2172d;

    /* renamed from: e, reason: collision with root package name */
    public x f2173e;

    /* renamed from: f, reason: collision with root package name */
    public h f2174f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public i(Context context) {
        this.f2169a = context;
        this.f2170b = LayoutInflater.from(context);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.y
    public final void a(m mVar, boolean z2) {
        x xVar = this.f2173e;
        if (xVar != null) {
            xVar.a(mVar, z2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.y
    public final void c() {
        h hVar = this.f2174f;
        if (hVar != null) {
            hVar.notifyDataSetChanged();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.y
    public final boolean d(o oVar) {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.y
    public final void f(Context context, m mVar) {
        if (this.f2169a != null) {
            this.f2169a = context;
            if (this.f2170b == null) {
                this.f2170b = LayoutInflater.from(context);
            }
        }
        this.f2171c = mVar;
        h hVar = this.f2174f;
        if (hVar != null) {
            hVar.notifyDataSetChanged();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.y
    public final boolean g() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.y
    public final void h(x xVar) {
        this.f2173e = xVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.y
    public final boolean j(E e2) {
        if (!e2.hasVisibleItems()) {
            return false;
        }
        n nVar = new n();
        nVar.f2205a = e2;
        Context context = e2.f2182a;
        K0.d dVar = new K0.d(context);
        C0127e c0127e = (C0127e) dVar.f379d;
        i iVar = new i(c0127e.f1802a);
        nVar.f2207c = iVar;
        iVar.f2173e = nVar;
        e2.b(iVar, context);
        i iVar2 = nVar.f2207c;
        if (iVar2.f2174f == null) {
            iVar2.f2174f = new h(iVar2);
        }
        c0127e.f1808g = iVar2.f2174f;
        c0127e.h = nVar;
        View view = e2.f2195o;
        if (view != null) {
            c0127e.f1806e = view;
        } else {
            c0127e.f1804c = e2.f2194n;
            c0127e.f1805d = e2.f2193m;
        }
        c0127e.f1807f = nVar;
        DialogC0131i dialogC0131iB = dVar.b();
        nVar.f2206b = dialogC0131iB;
        dialogC0131iB.setOnDismissListener(nVar);
        WindowManager.LayoutParams attributes = nVar.f2206b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        nVar.f2206b.show();
        x xVar = this.f2173e;
        if (xVar == null) {
            return true;
        }
        xVar.c(e2);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.y
    public final boolean k(o oVar) {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i2, long j2) {
        this.f2171c.q(this.f2174f.getItem(i2), this, 0);
    }
}
