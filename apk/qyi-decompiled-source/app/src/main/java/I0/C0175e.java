package i0;

import g0.AbstractC0143f;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: i0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0175e extends AbstractC0143f {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f2077a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f2078b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f2079c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f2080d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f2081e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0175e(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f2077a = atomicReferenceFieldUpdater;
        this.f2078b = atomicReferenceFieldUpdater2;
        this.f2079c = atomicReferenceFieldUpdater3;
        this.f2080d = atomicReferenceFieldUpdater4;
        this.f2081e = atomicReferenceFieldUpdater5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g0.AbstractC0143f
    public final boolean e(AbstractC0179i abstractC0179i, C0174d c0174d, C0174d c0174d2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f2080d;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC0179i, c0174d, c0174d2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC0179i) == c0174d);
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g0.AbstractC0143f
    public final boolean f(AbstractC0179i abstractC0179i, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f2081e;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC0179i, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC0179i) == obj);
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g0.AbstractC0143f
    public final boolean g(AbstractC0179i abstractC0179i, C0178h c0178h, C0178h c0178h2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f2079c;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC0179i, c0178h, c0178h2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC0179i) == c0178h);
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g0.AbstractC0143f
    public final void w(C0178h c0178h, C0178h c0178h2) {
        this.f2078b.lazySet(c0178h, c0178h2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g0.AbstractC0143f
    public final void x(C0178h c0178h, Thread thread) {
        this.f2077a.lazySet(c0178h, thread);
    }
}
