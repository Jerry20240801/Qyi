package G0;

import L0.AbstractC0050a;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: G0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0031g extends Q {

    /* renamed from: f, reason: collision with root package name */
    public final C0029e f231f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0031g(C0029e c0029e) {
        this.f231f = c0029e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // y0.l
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        l((Throwable) obj);
        return m0.g.f2624a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.T
    public final void l(Throwable th) {
        X xK = k();
        C0029e c0029e = this.f231f;
        c0029e.getClass();
        CancellationException cancellationExceptionC = xK.C();
        if (c0029e.s()) {
            q0.d dVar = c0029e.f226e;
            z0.i.c(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            L0.h hVar = (L0.h) dVar;
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = L0.h.f414i;
                Object obj = atomicReferenceFieldUpdater.get(hVar);
                L0.x xVar = AbstractC0050a.f404d;
                if (!z0.i.a(obj, xVar)) {
                    if (!(obj instanceof Throwable)) {
                        while (!atomicReferenceFieldUpdater.compareAndSet(hVar, obj, null)) {
                            if (atomicReferenceFieldUpdater.get(hVar) != obj) {
                                break;
                            }
                        }
                        break loop0;
                    }
                    return;
                }
                while (!atomicReferenceFieldUpdater.compareAndSet(hVar, xVar, cancellationExceptionC)) {
                    if (atomicReferenceFieldUpdater.get(hVar) != xVar) {
                        break;
                    }
                }
                return;
            }
        }
        c0029e.l(cancellationExceptionC);
        if (c0029e.s()) {
            return;
        }
        c0029e.m();
    }
}
