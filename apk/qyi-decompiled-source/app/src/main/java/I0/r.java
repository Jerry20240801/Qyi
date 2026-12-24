package I0;

import G0.AbstractC0025a;
import G0.AbstractC0046w;
import G0.C0037m;
import G0.P;
import G0.V;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class r extends AbstractC0025a implements s, i {

    /* renamed from: e, reason: collision with root package name */
    public final i f341e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public r(q0.i iVar, e eVar) {
        super(iVar, true);
        this.f341e = eVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.AbstractC0025a
    public final void V(Throwable th, boolean z2) {
        if (this.f341e.o(th) || z2) {
            return;
        }
        AbstractC0046w.e(this.f221d, th);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.AbstractC0025a
    public final void W(Object obj) {
        this.f341e.o(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.X, G0.O
    public final void a(CancellationException cancellationException) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object objF = F();
        if (objF instanceof C0037m) {
            return;
        }
        if ((objF instanceof V) && ((V) objF).e()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new P(x(), null, this);
        }
        v(cancellationException);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // I0.v
    public final boolean d() {
        return this.f341e.d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // I0.v
    public final Object e(n0.q qVar, K0.c cVar) {
        return this.f341e.e(qVar, cVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // I0.v
    public final void f(F0.k kVar) {
        this.f341e.f(kVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // I0.u
    public final b iterator() {
        return this.f341e.iterator();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // I0.u
    public final Object j() {
        return this.f341e.j();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // I0.u
    public final Object l(q0.d dVar) {
        return this.f341e.l(dVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // I0.v
    public final boolean o(Throwable th) {
        return this.f341e.o(th);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // I0.v
    public final Object p(Object obj) {
        return this.f341e.p(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.X
    public final void v(CancellationException cancellationException) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.f341e.a(cancellationException);
        u(cancellationException);
    }
}
