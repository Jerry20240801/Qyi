package j;

import A.C0003d;
import android.view.ActionProvider;

/* loaded from: classes.dex */
public final class p implements ActionProvider.VisibilityListener {

    /* renamed from: a, reason: collision with root package name */
    public C0003d f2236a;

    /* renamed from: b, reason: collision with root package name */
    public final ActionProvider f2237b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f2238c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public p(t tVar, ActionProvider actionProvider) {
        this.f2238c = tVar;
        this.f2237b = actionProvider;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z2) {
        C0003d c0003d = this.f2236a;
        if (c0003d != null) {
            m mVar = ((o) c0003d.f35b).f2223n;
            mVar.h = true;
            mVar.p(true);
        }
    }
}
