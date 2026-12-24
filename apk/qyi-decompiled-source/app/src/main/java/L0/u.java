package L0;

import G0.AbstractC0025a;
import G0.C0037m;
import androidx.work.C;

/* loaded from: classes.dex */
public class u extends AbstractC0025a implements s0.c {

    /* renamed from: e, reason: collision with root package name */
    public final q0.d f442e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public u(q0.d dVar, q0.i iVar) {
        super(iVar, true);
        this.f442e = dVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.X
    public final boolean K() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // s0.c
    public final s0.c h() {
        q0.d dVar = this.f442e;
        if (dVar instanceof s0.c) {
            return (s0.c) dVar;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.X
    public final void s(Object obj) {
        q0.d dVarT = C.t(this.f442e);
        if (obj instanceof C0037m) {
            obj = C.n(((C0037m) obj).f241a);
        }
        AbstractC0050a.i(dVarT, obj, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.X
    public final void t(Object obj) {
        if (obj instanceof C0037m) {
            obj = C.n(((C0037m) obj).f241a);
        }
        this.f442e.c(obj);
    }
}
