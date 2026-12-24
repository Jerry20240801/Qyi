package k;

import androidx.appcompat.widget.Toolbar;

/* loaded from: classes.dex */
public final /* synthetic */ class W0 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2374b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Toolbar f2375c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ W0(Toolbar toolbar, int i2) {
        this.f2374b = i2;
        this.f2375c = toolbar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2374b) {
            case 0:
                Z0 z02 = this.f2375c.f1060M;
                j.o oVar = z02 == null ? null : z02.f2390b;
                if (oVar != null) {
                    oVar.collapseActionView();
                    break;
                }
                break;
            default:
                this.f2375c.m();
                break;
        }
    }
}
