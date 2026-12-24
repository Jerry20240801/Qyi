package G0;

import L0.AbstractC0050a;
import a.AbstractC0052a;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public abstract class A extends N0.h {

    /* renamed from: d, reason: collision with root package name */
    public int f189d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public A(int i2) {
        super(0L, N0.k.f596g);
        this.f189d = i2;
    }

    public abstract void b(Object obj, CancellationException cancellationException);

    public abstract q0.d d();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Throwable e(Object obj) {
        C0037m c0037m = obj instanceof C0037m ? (C0037m) obj : null;
        if (c0037m != null) {
            return c0037m.f241a;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(Throwable th, Throwable th2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            AbstractC0052a.a(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        z0.i.b(th);
        AbstractC0046w.e(d().n(), new C0045v("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object objN = m0.g.f2624a;
        N0.i iVar = this.f587c;
        try {
            q0.d dVarD = d();
            z0.i.c(dVarD, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            L0.h hVar = (L0.h) dVarD;
            q0.d dVar = hVar.f416f;
            Object obj = hVar.h;
            q0.i iVarN = dVar.n();
            Object objM = AbstractC0050a.m(iVarN, obj);
            if (objM != AbstractC0050a.f406f) {
                AbstractC0046w.l(dVar, iVarN);
            }
            try {
                q0.i iVarN2 = dVar.n();
                Object objI = i();
                Throwable thE = e(objI);
                O o2 = (thE == null && AbstractC0046w.g(this.f189d)) ? (O) iVarN2.i(C0043t.f252c) : null;
                if (o2 != null && !o2.b()) {
                    CancellationException cancellationExceptionC = ((X) o2).C();
                    b(objI, cancellationExceptionC);
                    dVar.c(androidx.work.C.n(cancellationExceptionC));
                } else if (thE != null) {
                    dVar.c(androidx.work.C.n(thE));
                } else {
                    dVar.c(f(objI));
                }
                AbstractC0050a.h(iVarN, objM);
                try {
                    iVar.getClass();
                } catch (Throwable th) {
                    objN = androidx.work.C.n(th);
                }
                g(null, m0.d.a(objN));
            } catch (Throwable th2) {
                AbstractC0050a.h(iVarN, objM);
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                iVar.getClass();
            } catch (Throwable th4) {
                objN = androidx.work.C.n(th4);
            }
            g(th3, m0.d.a(objN));
        }
    }

    public Object f(Object obj) {
        return obj;
    }
}
