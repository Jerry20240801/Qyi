package g;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import g0.C0149l;
import i.AbstractC0162b;
import i.C0169i;
import i.InterfaceC0161a;
import java.lang.ref.WeakReference;
import k.C0214k;

/* loaded from: classes.dex */
public final class N extends AbstractC0162b implements j.k {

    /* renamed from: c, reason: collision with root package name */
    public final Context f1768c;

    /* renamed from: d, reason: collision with root package name */
    public final j.m f1769d;

    /* renamed from: e, reason: collision with root package name */
    public InterfaceC0161a f1770e;

    /* renamed from: f, reason: collision with root package name */
    public WeakReference f1771f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ O f1772g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public N(O o2, Context context, C0149l c0149l) {
        this.f1772g = o2;
        this.f1768c = context;
        this.f1770e = c0149l;
        j.m mVar = new j.m(context);
        mVar.f2192l = 1;
        this.f1769d = mVar;
        mVar.f2186e = this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // i.AbstractC0162b
    public final void a() {
        O o2 = this.f1772g;
        if (o2.f1782i != this) {
            return;
        }
        if (o2.f1789p) {
            o2.f1783j = this;
            o2.f1784k = this.f1770e;
        } else {
            this.f1770e.d(this);
        }
        this.f1770e = null;
        o2.p(false);
        ActionBarContextView actionBarContextView = o2.f1780f;
        if (actionBarContextView.f982k == null) {
            actionBarContextView.e();
        }
        o2.f1777c.setHideOnContentScrollEnabled(o2.f1794u);
        o2.f1782i = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // i.AbstractC0162b
    public final View b() {
        WeakReference weakReference = this.f1771f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // i.AbstractC0162b
    public final j.m c() {
        return this.f1769d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // i.AbstractC0162b
    public final MenuInflater d() {
        return new C0169i(this.f1768c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // i.AbstractC0162b
    public final CharSequence e() {
        return this.f1772g.f1780f.getSubtitle();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // i.AbstractC0162b
    public final CharSequence f() {
        return this.f1772g.f1780f.getTitle();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // i.AbstractC0162b
    public final void g() {
        if (this.f1772g.f1782i != this) {
            return;
        }
        j.m mVar = this.f1769d;
        mVar.w();
        try {
            this.f1770e.a(this, mVar);
        } finally {
            mVar.v();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // i.AbstractC0162b
    public final boolean h() {
        return this.f1772g.f1780f.f990s;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // i.AbstractC0162b
    public final void i(View view) {
        this.f1772g.f1780f.setCustomView(view);
        this.f1771f = new WeakReference(view);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.k
    public final void j(j.m mVar) {
        if (this.f1770e == null) {
            return;
        }
        g();
        C0214k c0214k = this.f1772g.f1780f.f976d;
        if (c0214k != null) {
            c0214k.l();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // i.AbstractC0162b
    public final void k(int i2) {
        m(this.f1772g.f1775a.getResources().getString(i2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.k
    public final boolean l(j.m mVar, MenuItem menuItem) {
        InterfaceC0161a interfaceC0161a = this.f1770e;
        if (interfaceC0161a != null) {
            return interfaceC0161a.b(this, menuItem);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // i.AbstractC0162b
    public final void m(CharSequence charSequence) {
        this.f1772g.f1780f.setSubtitle(charSequence);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // i.AbstractC0162b
    public final void n(int i2) {
        o(this.f1772g.f1775a.getResources().getString(i2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // i.AbstractC0162b
    public final void o(CharSequence charSequence) {
        this.f1772g.f1780f.setTitle(charSequence);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // i.AbstractC0162b
    public final void p(boolean z2) {
        this.f2004b = z2;
        this.f1772g.f1780f.setTitleOptional(z2);
    }
}
