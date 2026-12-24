package g;

import android.view.MenuItem;
import android.view.Window;
import k.b1;

/* loaded from: classes.dex */
public final class I implements b1, j.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J f1752a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.k
    public void j(j.m mVar) {
        J j2 = this.f1752a;
        boolean zO = j2.f1753a.f2413a.o();
        Window.Callback callback = j2.f1754b;
        if (zO) {
            callback.onPanelClosed(108, mVar);
        } else if (callback.onPreparePanel(0, null, mVar)) {
            callback.onMenuOpened(108, mVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.k
    public boolean l(j.m mVar, MenuItem menuItem) {
        return false;
    }
}
