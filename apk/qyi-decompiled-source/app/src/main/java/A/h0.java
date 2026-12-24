package A;

import android.view.WindowInsets;

/* loaded from: classes.dex */
public class h0 extends j0 {

    /* renamed from: a, reason: collision with root package name */
    public final WindowInsets.Builder f53a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public h0() {
        this.f53a = g0.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // A.j0
    public r0 b() {
        a();
        r0 r0VarC = r0.c(this.f53a.build(), null);
        r0VarC.f86a.k(null);
        return r0VarC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // A.j0
    public void c(t.c cVar) {
        this.f53a.setStableInsets(cVar.b());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // A.j0
    public void d(t.c cVar) {
        this.f53a.setSystemWindowInsets(cVar.b());
    }

    public h0(r0 r0Var) {
        WindowInsets.Builder builderB;
        super(r0Var);
        WindowInsets windowInsetsB = r0Var.b();
        if (windowInsetsB != null) {
            builderB = g0.c(windowInsetsB);
        } else {
            builderB = g0.b();
        }
        this.f53a = builderB;
    }
}
