package j;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class s implements MenuItem.OnMenuItemClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final MenuItem.OnMenuItemClickListener f2242a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t f2243b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public s(t tVar, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f2243b = tVar;
        this.f2242a = onMenuItemClickListener;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        return this.f2242a.onMenuItemClick(this.f2243b.f(menuItem));
    }
}
