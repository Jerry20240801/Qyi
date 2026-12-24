package G0;

import L0.AbstractC0050a;
import a.AbstractC0052a;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: G0.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0046w {

    /* renamed from: a, reason: collision with root package name */
    public static final L0.x f253a = new L0.x("RESUME_TOKEN", 0);

    /* renamed from: b, reason: collision with root package name */
    public static final L0.x f254b = new L0.x("CLOSED_EMPTY", 0);

    /* renamed from: c, reason: collision with root package name */
    public static final L0.x f255c = new L0.x("COMPLETING_ALREADY", 0);

    /* renamed from: d, reason: collision with root package name */
    public static final L0.x f256d = new L0.x("COMPLETING_WAITING_CHILDREN", 0);

    /* renamed from: e, reason: collision with root package name */
    public static final L0.x f257e = new L0.x("COMPLETING_RETRY", 0);

    /* renamed from: f, reason: collision with root package name */
    public static final L0.x f258f = new L0.x("TOO_LATE_TO_CANCEL", 0);

    /* renamed from: g, reason: collision with root package name */
    public static final L0.x f259g = new L0.x("SEALED", 0);
    public static final D h = new D(false);

    /* renamed from: i, reason: collision with root package name */
    public static final D f260i = new D(true);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final L0.e a(q0.i iVar) {
        if (iVar.i(C0043t.f252c) == null) {
            iVar = iVar.m(b());
        }
        return new L0.e(iVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static S b() {
        return new S(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final String c(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final C0029e d(q0.d dVar) {
        C0029e c0029e;
        C0029e c0029e2;
        if (!(dVar instanceof L0.h)) {
            return new C0029e(1, dVar);
        }
        L0.h hVar = (L0.h) dVar;
        hVar.getClass();
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = L0.h.f414i;
            Object obj = atomicReferenceFieldUpdater.get(hVar);
            L0.x xVar = AbstractC0050a.f404d;
            c0029e = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(hVar, xVar);
                c0029e2 = null;
                break;
            }
            if (obj instanceof C0029e) {
                while (!atomicReferenceFieldUpdater.compareAndSet(hVar, obj, xVar)) {
                    if (atomicReferenceFieldUpdater.get(hVar) != obj) {
                        break;
                    }
                }
                c0029e2 = (C0029e) obj;
                break loop0;
            }
            if (obj != xVar && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (c0029e2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C0029e.h;
            Object obj2 = atomicReferenceFieldUpdater2.get(c0029e2);
            if (!(obj2 instanceof C0036l) || ((C0036l) obj2).f238c == null) {
                C0029e.f224g.set(c0029e2, 536870911);
                atomicReferenceFieldUpdater2.set(c0029e2, C0026b.f222a);
                c0029e = c0029e2;
            } else {
                c0029e2.m();
            }
            if (c0029e != null) {
                return c0029e;
            }
        }
        return new C0029e(2, dVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void e(q0.i iVar, Throwable th) {
        try {
            H0.b bVar = (H0.b) iVar.i(C0043t.f251b);
            if (bVar != null) {
                bVar.l(iVar, th);
            } else {
                AbstractC0050a.e(iVar, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                AbstractC0052a.a(runtimeException, th);
                th = runtimeException;
            }
            AbstractC0050a.e(iVar, th);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ C f(O o2, boolean z2, T t2, int i2) {
        if ((i2 & 1) != 0) {
            z2 = false;
        }
        return ((X) o2).J(z2, (i2 & 2) != 0, t2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean g(int i2) {
        return i2 == 1 || i2 == 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void h(InterfaceC0044u interfaceC0044u, y0.p pVar) {
        AbstractC0025a c0Var = new c0(i(interfaceC0044u, q0.j.f2793b), true);
        c0Var.X(1, c0Var, pVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final q0.i i(InterfaceC0044u interfaceC0044u, q0.i iVar) {
        q0.i iVarM;
        q0.i iVarQ = interfaceC0044u.q();
        Boolean bool = Boolean.FALSE;
        C0040p c0040p = C0040p.f245d;
        boolean zBooleanValue = ((Boolean) iVarQ.k(bool, c0040p)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) iVar.k(bool, c0040p)).booleanValue();
        if (zBooleanValue || zBooleanValue2) {
            q0.j jVar = q0.j.f2793b;
            q0.i iVar2 = (q0.i) iVarQ.k(jVar, new C0040p(2, 2));
            Object objK = iVar;
            if (zBooleanValue2) {
                objK = iVar.k(jVar, C0040p.f244c);
            }
            iVarM = iVar2.m((q0.i) objK);
        } else {
            iVarM = iVarQ.m(iVar);
        }
        N0.d dVar = B.f190a;
        return (iVarM == dVar || iVarM.i(q0.e.f2792b) != null) ? iVarM : iVarM.m(dVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void j(A a2, q0.d dVar, boolean z2) {
        Object objI = a2.i();
        Throwable thE = a2.e(objI);
        Object objN = thE != null ? androidx.work.C.n(thE) : a2.f(objI);
        if (!z2) {
            dVar.c(objN);
            return;
        }
        z0.i.c(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        L0.h hVar = (L0.h) dVar;
        q0.d dVar2 = hVar.f416f;
        q0.i iVarN = dVar2.n();
        Object objM = AbstractC0050a.m(iVarN, hVar.h);
        if (objM != AbstractC0050a.f406f) {
            l(dVar2, iVarN);
        }
        try {
            dVar2.c(objN);
        } finally {
            AbstractC0050a.h(iVarN, objM);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final String k(q0.d dVar) {
        Object objN;
        if (dVar instanceof L0.h) {
            return dVar.toString();
        }
        try {
            objN = dVar + '@' + c(dVar);
        } catch (Throwable th) {
            objN = androidx.work.C.n(th);
        }
        if (m0.d.a(objN) != null) {
            objN = dVar.getClass().getName() + '@' + c(dVar);
        }
        return (String) objN;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void l(q0.d dVar, q0.i iVar) {
        if ((dVar instanceof s0.c) && iVar.i(g0.f232b) != null) {
            s0.c cVarH = (s0.c) dVar;
            do {
                cVarH = cVarH.h();
            } while (cVarH != null);
        }
    }
}
