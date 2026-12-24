package k;

import android.view.View;

/* renamed from: k.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0210i implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final C0206g f2443b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0214k f2444c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public RunnableC0210i(C0214k c0214k, C0206g c0206g) {
        this.f2444c = c0214k;
        this.f2443b = c0206g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        j.k kVar;
        C0214k c0214k = this.f2444c;
        j.m mVar = c0214k.f2471c;
        if (mVar != null && (kVar = mVar.f2186e) != null) {
            kVar.j(mVar);
        }
        View view = (View) c0214k.h;
        if (view != null && view.getWindowToken() != null) {
            C0206g c0206g = this.f2443b;
            if (c0206g.b()) {
                c0214k.f2486s = c0206g;
            } else if (c0206g.f2253f != null) {
                c0206g.d(0, 0, false, false);
                c0214k.f2486s = c0206g;
            }
        }
        c0214k.f2488u = null;
    }
}
