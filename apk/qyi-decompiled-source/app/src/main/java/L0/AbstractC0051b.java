package L0;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: L0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0051b extends r {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f407a = AtomicReferenceFieldUpdater.newUpdater(AbstractC0051b.class, Object.class, "_consensus");
    private volatile Object _consensus = AbstractC0050a.f401a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // L0.r
    public final Object a(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f407a;
        Object obj2 = atomicReferenceFieldUpdater.get(this);
        x xVar = AbstractC0050a.f401a;
        if (obj2 == xVar) {
            x xVarC = c(obj);
            obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 == xVar) {
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, xVar, xVarC)) {
                        obj2 = xVarC;
                        break;
                    }
                    if (atomicReferenceFieldUpdater.get(this) != xVar) {
                        obj2 = atomicReferenceFieldUpdater.get(this);
                        break;
                    }
                }
            }
        }
        b(obj, obj2);
        return obj2;
    }

    public abstract void b(Object obj, Object obj2);

    public abstract x c(Object obj);
}
