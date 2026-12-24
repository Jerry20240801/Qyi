package G0;

import L0.AbstractC0050a;
import L0.AbstractC0051b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class W extends AbstractC0051b {

    /* renamed from: b, reason: collision with root package name */
    public final L0.l f214b;

    /* renamed from: c, reason: collision with root package name */
    public L0.l f215c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ X f216d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f217e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public W(L0.l lVar, X x2, K k2) {
        this.f216d = x2;
        this.f217e = k2;
        this.f214b = lVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // L0.AbstractC0051b
    public final void b(Object obj, Object obj2) {
        L0.l lVar = (L0.l) obj;
        boolean z2 = obj2 == null;
        L0.l lVar2 = this.f214b;
        L0.l lVar3 = z2 ? lVar2 : this.f215c;
        if (lVar3 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = L0.l.f425b;
            while (!atomicReferenceFieldUpdater.compareAndSet(lVar, this, lVar3)) {
                if (atomicReferenceFieldUpdater.get(lVar) != this) {
                    return;
                }
            }
            if (z2) {
                L0.l lVar4 = this.f215c;
                z0.i.b(lVar4);
                lVar2.g(lVar4);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // L0.AbstractC0051b
    public final L0.x c(Object obj) {
        if (this.f216d.F() == this.f217e) {
            return null;
        }
        return AbstractC0050a.f405e;
    }
}
