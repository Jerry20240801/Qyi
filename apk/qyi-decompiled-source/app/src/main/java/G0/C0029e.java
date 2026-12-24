package G0;

import L0.AbstractC0050a;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: G0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0029e extends A implements InterfaceC0028d, s0.c, h0 {

    /* renamed from: g, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f224g = AtomicIntegerFieldUpdater.newUpdater(C0029e.class, "_decisionAndIndex");
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(C0029e.class, Object.class, "_state");

    /* renamed from: i, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f225i = AtomicReferenceFieldUpdater.newUpdater(C0029e.class, Object.class, "_parentHandle");
    private volatile int _decisionAndIndex;
    private volatile Object _parentHandle;
    private volatile Object _state;

    /* renamed from: e, reason: collision with root package name */
    public final q0.d f226e;

    /* renamed from: f, reason: collision with root package name */
    public final q0.i f227f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0029e(int i2, q0.d dVar) {
        super(i2);
        this.f226e = dVar;
        this.f227f = dVar.n();
        this._decisionAndIndex = 536870911;
        this._state = C0026b.f222a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void t(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Object w(Object obj, int i2, y0.l lVar) {
        return ((obj instanceof C0037m) || !AbstractC0046w.g(i2) || lVar == null) ? obj : new C0036l(obj, lVar, (CancellationException) null, 16);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x009c, code lost:
    
        I0.a.d(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x009f, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a0, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a1, code lost:
    
        G0.AbstractC0046w.e(r8.f227f, new G0.C0039o("Exception in invokeOnCancellation handler for " + r8, r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:?, code lost:
    
        return;
     */
    @Override // G0.h0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(L0.v vVar, int i2) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i3;
        do {
            atomicIntegerFieldUpdater = f224g;
            i3 = atomicIntegerFieldUpdater.get(this);
            if ((i3 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once".toString());
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, ((i3 >> 29) << 29) + i2));
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C0026b) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, vVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return;
            }
            if (obj instanceof L0.v) {
                t(vVar, obj);
                throw null;
            }
            if (obj instanceof C0037m) {
                C0037m c0037m = (C0037m) obj;
                c0037m.getClass();
                if (!C0037m.f240b.compareAndSet(c0037m, 0, 1)) {
                    t(vVar, obj);
                    throw null;
                }
                if (obj instanceof C0030f) {
                    if (!(obj instanceof C0037m)) {
                        c0037m = null;
                    }
                    Throwable th = c0037m != null ? c0037m.f241a : null;
                    z0.i.c(vVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                    k(vVar, th);
                    return;
                }
                return;
            }
            if (!(obj instanceof C0036l)) {
                if (vVar instanceof L0.v) {
                    return;
                }
                z0.i.c(vVar, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                I0.a.d(vVar);
                I0.a.d(vVar);
                C0036l c0036l = new C0036l(obj, (y0.l) null, (CancellationException) null, 28);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0036l)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return;
            }
            C0036l c0036l2 = (C0036l) obj;
            c0036l2.getClass();
            if (!(vVar instanceof L0.v)) {
                z0.i.c(vVar, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                I0.a.d(vVar);
                if (c0036l2.f239d != null) {
                    break;
                }
                I0.a.d(vVar);
                C0036l c0036lA = C0036l.a(c0036l2, null, 29);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0036lA)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return;
            }
            return;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.A
    public final void b(Object obj, CancellationException cancellationException) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof a0) {
                throw new IllegalStateException("Not completed".toString());
            }
            if (obj2 instanceof C0037m) {
                return;
            }
            if (!(obj2 instanceof C0036l)) {
                C0036l c0036l = new C0036l(obj2, (y0.l) null, cancellationException, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, c0036l)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                return;
            }
            C0036l c0036l2 = (C0036l) obj2;
            if (!(!(c0036l2.f239d != null))) {
                throw new IllegalStateException("Must be called at most once".toString());
            }
            C0036l c0036lA = C0036l.a(c0036l2, cancellationException, 15);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, c0036lA)) {
                if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    break;
                }
            }
            y0.l lVar = c0036l2.f237b;
            if (lVar != null) {
                j(lVar, cancellationException);
                return;
            }
            return;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // q0.d
    public final void c(Object obj) {
        Throwable thA = m0.d.a(obj);
        if (thA != null) {
            obj = new C0037m(thA, false);
        }
        v(obj, this.f189d, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.A
    public final q0.d d() {
        return this.f226e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.A
    public final Throwable e(Object obj) {
        Throwable thE = super.e(obj);
        if (thE != null) {
            return thE;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.A
    public final Object f(Object obj) {
        return obj instanceof C0036l ? ((C0036l) obj).f236a : obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // s0.c
    public final s0.c h() {
        q0.d dVar = this.f226e;
        if (dVar instanceof s0.c) {
            return (s0.c) dVar;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.A
    public final Object i() {
        return h.get(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(y0.l lVar, Throwable th) {
        try {
            lVar.invoke(th);
        } catch (Throwable th2) {
            AbstractC0046w.e(this.f227f, new C0039o("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(L0.v vVar, Throwable th) {
        q0.i iVar = this.f227f;
        int i2 = f224g.get(this) & 536870911;
        if (i2 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken".toString());
        }
        try {
            vVar.g(i2, iVar);
        } catch (Throwable th2) {
            AbstractC0046w.e(iVar, new C0039o("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof a0) {
                C0030f c0030f = new C0030f(this, th, obj instanceof L0.v);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0030f)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                if (((a0) obj) instanceof L0.v) {
                    k((L0.v) obj, th);
                }
                if (!s()) {
                    m();
                }
                o(this.f189d);
                return;
            }
            return;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f225i;
        C c2 = (C) atomicReferenceFieldUpdater.get(this);
        if (c2 == null) {
            return;
        }
        c2.d();
        atomicReferenceFieldUpdater.set(this, Z.f220b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // q0.d
    public final q0.i n() {
        return this.f227f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void o(int i2) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i3;
        do {
            atomicIntegerFieldUpdater = f224g;
            i3 = atomicIntegerFieldUpdater.get(this);
            int i4 = i3 >> 29;
            if (i4 != 0) {
                if (i4 != 1) {
                    throw new IllegalStateException("Already resumed".toString());
                }
                boolean z2 = i2 == 4;
                q0.d dVar = this.f226e;
                if (z2 || !(dVar instanceof L0.h) || AbstractC0046w.g(i2) != AbstractC0046w.g(this.f189d)) {
                    AbstractC0046w.j(this, dVar, z2);
                    return;
                }
                AbstractC0042s abstractC0042s = ((L0.h) dVar).f415e;
                q0.i iVarN = ((L0.h) dVar).f416f.n();
                if (abstractC0042s.o()) {
                    abstractC0042s.l(iVarN, this);
                    return;
                }
                G gA = e0.a();
                if (gA.t()) {
                    gA.q(this);
                    return;
                }
                gA.s(true);
                try {
                    AbstractC0046w.j(this, dVar, true);
                    do {
                    } while (gA.u());
                } finally {
                    try {
                        return;
                    } finally {
                    }
                }
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, 1073741824 + (536870911 & i3)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object p() throws Throwable {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        boolean zS = s();
        do {
            atomicIntegerFieldUpdater = f224g;
            i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = i2 >> 29;
            if (i3 != 0) {
                if (i3 != 2) {
                    throw new IllegalStateException("Already suspended".toString());
                }
                if (zS) {
                    u();
                }
                Object obj = h.get(this);
                if (obj instanceof C0037m) {
                    throw ((C0037m) obj).f241a;
                }
                if (AbstractC0046w.g(this.f189d)) {
                    O o2 = (O) this.f227f.i(C0043t.f252c);
                    if (o2 != null && !o2.b()) {
                        CancellationException cancellationExceptionC = ((X) o2).C();
                        b(obj, cancellationExceptionC);
                        throw cancellationExceptionC;
                    }
                }
                return f(obj);
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, 536870912 + (536870911 & i2)));
        if (((C) f225i.get(this)) == null) {
            r();
        }
        if (zS) {
            u();
        }
        return r0.a.f2796b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void q() {
        C cR = r();
        if (cR != null && (!(h.get(this) instanceof a0))) {
            cR.d();
            f225i.set(this, Z.f220b);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final C r() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        O o2 = (O) this.f227f.i(C0043t.f252c);
        if (o2 == null) {
            return null;
        }
        C cF = AbstractC0046w.f(o2, true, new C0031g(this), 2);
        do {
            atomicReferenceFieldUpdater = f225i;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, cF)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return cF;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean s() {
        if (this.f189d == 2) {
            q0.d dVar = this.f226e;
            z0.i.c(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            if (L0.h.f414i.get((L0.h) dVar) != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        StringBuilder sb = new StringBuilder("CancellableContinuation(");
        sb.append(AbstractC0046w.k(this.f226e));
        sb.append("){");
        Object obj = h.get(this);
        sb.append(obj instanceof a0 ? "Active" : obj instanceof C0030f ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(AbstractC0046w.c(this));
        return sb.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void u() {
        q0.d dVar = this.f226e;
        Throwable th = null;
        L0.h hVar = dVar instanceof L0.h ? (L0.h) dVar : null;
        if (hVar != null) {
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = L0.h.f414i;
                Object obj = atomicReferenceFieldUpdater.get(hVar);
                L0.x xVar = AbstractC0050a.f404d;
                if (obj == xVar) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(hVar, xVar, this)) {
                        if (atomicReferenceFieldUpdater.get(hVar) != xVar) {
                            break;
                        }
                    }
                    break loop0;
                } else {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(hVar, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(hVar) != obj) {
                            throw new IllegalArgumentException("Failed requirement.".toString());
                        }
                    }
                    th = (Throwable) obj;
                }
            }
            if (th == null) {
                return;
            }
            m();
            l(th);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void v(Object obj, int i2, y0.l lVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof a0) {
                Object objW = w(obj, i2, lVar);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, objW)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                if (!s()) {
                    m();
                }
                o(i2);
                return;
            }
            if (obj2 instanceof C0030f) {
                C0030f c0030f = (C0030f) obj2;
                c0030f.getClass();
                if (C0030f.f229c.compareAndSet(c0030f, 0, 1)) {
                    if (lVar != null) {
                        j(lVar, c0030f.f241a);
                        return;
                    }
                    return;
                }
            }
            throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
        }
    }
}
