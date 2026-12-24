package N;

import androidx.appcompat.widget.ActionMenuView;
import g.J;
import j.x;
import k.C0206g;
import k.C0214k;

/* loaded from: classes.dex */
public final class k implements x {

    /* renamed from: a, reason: collision with root package name */
    public boolean f545a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f546b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public k(boolean z2, String str) {
        this.f545a = z2;
        this.f546b = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.x
    public void a(j.m mVar, boolean z2) {
        C0214k c0214k;
        if (this.f545a) {
            return;
        }
        this.f545a = true;
        J j2 = (J) this.f546b;
        ActionMenuView actionMenuView = j2.f1753a.f2413a.f1068a;
        if (actionMenuView != null && (c0214k = actionMenuView.f1027t) != null) {
            c0214k.e();
            C0206g c0206g = c0214k.f2487t;
            if (c0206g != null && c0206g.b()) {
                c0206g.f2256j.dismiss();
            }
        }
        j2.f1754b.onPanelClosed(108, mVar);
        this.f545a = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.x
    public boolean c(j.m mVar) {
        ((J) this.f546b).f1754b.onMenuOpened(108, mVar);
        return true;
    }

    public k(J j2) {
        this.f546b = j2;
    }
}
