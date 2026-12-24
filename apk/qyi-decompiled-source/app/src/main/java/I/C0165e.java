package i;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
import k.C0214k;

/* renamed from: i.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0165e extends AbstractC0162b implements j.k {

    /* renamed from: c, reason: collision with root package name */
    public Context f2011c;

    /* renamed from: d, reason: collision with root package name */
    public ActionBarContextView f2012d;

    /* renamed from: e, reason: collision with root package name */
    public InterfaceC0161a f2013e;

    /* renamed from: f, reason: collision with root package name */
    public WeakReference f2014f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f2015g;
    public j.m h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // i.AbstractC0162b
    public final void a() {
        if (this.f2015g) {
            return;
        }
        this.f2015g = true;
        this.f2013e.d(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // i.AbstractC0162b
    public final View b() {
        WeakReference weakReference = this.f2014f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // i.AbstractC0162b
    public final j.m c() {
        return this.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // i.AbstractC0162b
    public final MenuInflater d() {
        return new C0169i(this.f2012d.getContext());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // i.AbstractC0162b
    public final CharSequence e() {
        return this.f2012d.getSubtitle();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // i.AbstractC0162b
    public final CharSequence f() {
        return this.f2012d.getTitle();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // i.AbstractC0162b
    public final void g() {
        this.f2013e.a(this, this.h);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // i.AbstractC0162b
    public final boolean h() {
        return this.f2012d.f990s;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // i.AbstractC0162b
    public final void i(View view) {
        this.f2012d.setCustomView(view);
        this.f2014f = view != null ? new WeakReference(view) : null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.k
    public final void j(j.m mVar) {
        g();
        C0214k c0214k = this.f2012d.f976d;
        if (c0214k != null) {
            c0214k.l();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // i.AbstractC0162b
    public final void k(int i2) {
        m(this.f2011c.getString(i2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.k
    public final boolean l(j.m mVar, MenuItem menuItem) {
        return this.f2013e.b(this, menuItem);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // i.AbstractC0162b
    public final void m(CharSequence charSequence) {
        this.f2012d.setSubtitle(charSequence);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // i.AbstractC0162b
    public final void n(int i2) {
        o(this.f2011c.getString(i2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // i.AbstractC0162b
    public final void o(CharSequence charSequence) {
        this.f2012d.setTitle(charSequence);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // i.AbstractC0162b
    public final void p(boolean z2) {
        this.f2004b = z2;
        this.f2012d.setTitleOptional(z2);
    }
}
