package G0;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public abstract class T extends L0.l implements C, K, y0.l {

    /* renamed from: e, reason: collision with root package name */
    public X f206e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.K
    public final boolean b() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.K
    public final Y c() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.C
    public final void d() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2;
        X xK = k();
        while (true) {
            Object objF = xK.F();
            if (objF instanceof T) {
                if (objF != this) {
                    return;
                }
                D d2 = AbstractC0046w.f260i;
                do {
                    atomicReferenceFieldUpdater2 = X.f218b;
                    if (atomicReferenceFieldUpdater2.compareAndSet(xK, objF, d2)) {
                        return;
                    }
                } while (atomicReferenceFieldUpdater2.get(xK) == objF);
            } else {
                if (!(objF instanceof K) || ((K) objF).c() == null) {
                    return;
                }
                while (true) {
                    Object objH = h();
                    if (objH instanceof L0.s) {
                        L0.l lVar = ((L0.s) objH).f441a;
                        return;
                    }
                    if (objH == this) {
                        return;
                    }
                    z0.i.c(objH, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                    L0.l lVar2 = (L0.l) objH;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = L0.l.f427d;
                    L0.s sVar = (L0.s) atomicReferenceFieldUpdater3.get(lVar2);
                    if (sVar == null) {
                        sVar = new L0.s(lVar2);
                        atomicReferenceFieldUpdater3.lazySet(lVar2, sVar);
                    }
                    do {
                        atomicReferenceFieldUpdater = L0.l.f425b;
                        if (atomicReferenceFieldUpdater.compareAndSet(this, objH, sVar)) {
                            lVar2.f();
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == objH);
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final X k() {
        X x2 = this.f206e;
        if (x2 != null) {
            return x2;
        }
        z0.i.g("job");
        throw null;
    }

    public abstract void l(Throwable th);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // L0.l
    public final String toString() {
        return getClass().getSimpleName() + '@' + AbstractC0046w.c(this) + "[job@" + AbstractC0046w.c(k()) + ']';
    }
}
