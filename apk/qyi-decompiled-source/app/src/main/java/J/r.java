package j;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class r implements MenuItem.OnActionExpandListener {

    /* renamed from: a, reason: collision with root package name */
    public final MenuItem.OnActionExpandListener f2240a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t f2241b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public r(t tVar, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f2241b = tVar;
        this.f2240a = onActionExpandListener;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionCollapse(MenuItem menuItem) {
        return this.f2240a.onMenuItemActionCollapse(this.f2241b.f(menuItem));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionExpand(MenuItem menuItem) {
        return this.f2240a.onMenuItemActionExpand(this.f2241b.f(menuItem));
    }
}
