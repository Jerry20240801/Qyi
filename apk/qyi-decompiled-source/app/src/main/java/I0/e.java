package I0;

import G0.AbstractC0046w;
import G0.C0029e;
import G0.C0039o;
import G0.InterfaceC0028d;
import G0.h0;
import L0.AbstractC0050a;
import L0.x;
import a.AbstractC0052a;
import androidx.work.C;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import n0.AbstractC0275g;

/* loaded from: classes.dex */
public class e implements i {

    /* renamed from: d, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f300d = AtomicLongFieldUpdater.newUpdater(e.class, "sendersAndCloseStatus");

    /* renamed from: e, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f301e = AtomicLongFieldUpdater.newUpdater(e.class, "receivers");

    /* renamed from: f, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f302f = AtomicLongFieldUpdater.newUpdater(e.class, "bufferEnd");

    /* renamed from: g, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f303g = AtomicLongFieldUpdater.newUpdater(e.class, "completedExpandBuffersAndPauseFlag");
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "sendSegment");

    /* renamed from: i, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f304i = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "receiveSegment");

    /* renamed from: j, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f305j = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "bufferEndSegment");

    /* renamed from: k, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f306k = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "_closeCause");

    /* renamed from: l, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f307l = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "closeHandler");
    private volatile Object _closeCause;

    /* renamed from: b, reason: collision with root package name */
    public final int f308b;
    private volatile long bufferEnd;
    private volatile Object bufferEndSegment;

    /* renamed from: c, reason: collision with root package name */
    public final y0.l f309c;
    private volatile Object closeHandler;
    private volatile long completedExpandBuffersAndPauseFlag;
    private volatile Object receiveSegment;
    private volatile long receivers;
    private volatile Object sendSegment;
    private volatile long sendersAndCloseStatus;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public e(int i2, y0.l lVar) {
        this.f308b = i2;
        this.f309c = lVar;
        if (i2 < 0) {
            throw new IllegalArgumentException(("Invalid channel capacity: " + i2 + ", should be >=0").toString());
        }
        m mVar = g.f311a;
        this.bufferEnd = i2 != 0 ? i2 != Integer.MAX_VALUE ? i2 : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag = f302f.get(this);
        m mVar2 = new m(0L, null, this, 3);
        this.sendSegment = mVar2;
        this.receiveSegment = mVar2;
        if (x()) {
            mVar2 = g.f311a;
            z0.i.c(mVar2, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment = mVar2;
        this._closeCause = g.f328s;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A(e eVar, q0.d dVar) throws Throwable {
        c cVar;
        Object objB;
        if (dVar instanceof c) {
            cVar = (c) dVar;
            int i2 = cVar.f296g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cVar.f296g = i2 - Integer.MIN_VALUE;
            } else {
                cVar = new c(eVar, dVar);
            }
        }
        c cVar2 = cVar;
        Object obj = cVar2.f294e;
        Object obj2 = r0.a.f2796b;
        int i3 = cVar2.f296g;
        if (i3 == 0) {
            C.G(obj);
            m mVar = (m) f304i.get(eVar);
            while (true) {
                eVar.getClass();
                if (eVar.v(f300d.get(eVar), true)) {
                    return new j(eVar.r());
                }
                long andIncrement = f301e.getAndIncrement(eVar);
                long j2 = g.f312b;
                long j3 = andIncrement / j2;
                int i4 = (int) (andIncrement % j2);
                if (mVar.f444c != j3) {
                    m mVarQ = eVar.q(j3, mVar);
                    if (mVarQ == null) {
                        continue;
                    } else {
                        mVar = mVarQ;
                    }
                }
                Object objF = eVar.F(mVar, i4, andIncrement, null);
                if (objF == g.f322m) {
                    throw new IllegalStateException("unexpected".toString());
                }
                if (objF == g.f324o) {
                    if (andIncrement < eVar.t()) {
                        mVar.a();
                    }
                } else {
                    if (objF != g.f323n) {
                        mVar.a();
                        return objF;
                    }
                    cVar2.f296g = 1;
                    objB = eVar.B(mVar, i4, andIncrement, cVar2);
                    if (objB == obj2) {
                        return obj2;
                    }
                }
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C.G(obj);
            objB = ((l) obj).f334a;
        }
        return objB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean E(Object obj) {
        if (obj instanceof InterfaceC0028d) {
            z0.i.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return g.a((InterfaceC0028d) obj, m0.g.f2624a, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final m b(e eVar, long j2, m mVar) {
        Object objC;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j3;
        long j4;
        eVar.getClass();
        m mVar2 = g.f311a;
        f fVar = f.f310j;
        loop0: while (true) {
            objC = AbstractC0050a.c(mVar, j2);
            if (!AbstractC0050a.f(objC)) {
                L0.v vVarD = AbstractC0050a.d(objC);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
                    L0.v vVar = (L0.v) atomicReferenceFieldUpdater.get(eVar);
                    if (vVar.f444c >= vVarD.f444c) {
                        break loop0;
                    }
                    if (!vVarD.i()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(eVar, vVar, vVarD)) {
                        if (atomicReferenceFieldUpdater.get(eVar) != vVar) {
                            if (vVarD.e()) {
                                vVarD.d();
                            }
                        }
                    }
                    if (vVar.e()) {
                        vVar.d();
                    }
                }
            } else {
                break;
            }
        }
        boolean zF = AbstractC0050a.f(objC);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f301e;
        if (zF) {
            eVar.d();
            if (mVar.f444c * g.f312b >= atomicLongFieldUpdater2.get(eVar)) {
                return null;
            }
            mVar.a();
            return null;
        }
        m mVar3 = (m) AbstractC0050a.d(objC);
        long j5 = mVar3.f444c;
        if (j5 <= j2) {
            return mVar3;
        }
        long j6 = g.f312b * j5;
        do {
            atomicLongFieldUpdater = f300d;
            j3 = atomicLongFieldUpdater.get(eVar);
            j4 = 1152921504606846975L & j3;
            if (j4 >= j6) {
                break;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(eVar, j3, j4 + (((int) (j3 >> 60)) << 60)));
        if (j5 * g.f312b >= atomicLongFieldUpdater2.get(eVar)) {
            return null;
        }
        mVar3.a();
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(e eVar, n0.q qVar, C0029e c0029e) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        y0.l lVar = eVar.f309c;
        if (lVar != null) {
            AbstractC0050a.a(lVar, qVar, c0029e.f227f);
        }
        c0029e.c(C.n(eVar.s()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int g(e eVar, m mVar, int i2, Object obj, long j2, Object obj2, boolean z2) {
        eVar.getClass();
        mVar.m(i2, obj);
        if (z2) {
            return eVar.G(mVar, i2, obj, j2, obj2, z2);
        }
        Object objK = mVar.k(i2);
        if (objK == null) {
            if (eVar.h(j2)) {
                if (mVar.j(null, i2, g.f314d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (mVar.j(null, i2, obj2)) {
                    return 2;
                }
            }
        } else if (objK instanceof h0) {
            mVar.m(i2, null);
            if (eVar.D(objK, obj)) {
                mVar.n(i2, g.f318i);
                return 0;
            }
            x xVar = g.f320k;
            if (mVar.f336f.getAndSet((i2 * 2) + 1, xVar) != xVar) {
                mVar.l(i2, true);
            }
            return 5;
        }
        return eVar.G(mVar, i2, obj, j2, obj2, z2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void u(e eVar) {
        eVar.getClass();
        AtomicLongFieldUpdater atomicLongFieldUpdater = f303g;
        if ((atomicLongFieldUpdater.addAndGet(eVar, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(eVar) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object B(m mVar, int i2, long j2, q0.d dVar) throws Throwable {
        d dVar2;
        l lVar;
        L0.q qVar;
        int i3;
        m mVar2;
        if (dVar instanceof d) {
            dVar2 = (d) dVar;
            int i4 = dVar2.f299g;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                dVar2.f299g = i4 - Integer.MIN_VALUE;
            } else {
                dVar2 = new d(this, dVar);
            }
        }
        Object objP = dVar2.f297e;
        r0.a aVar = r0.a.f2796b;
        int i5 = dVar2.f299g;
        boolean z2 = true;
        if (i5 == 0) {
            C.G(objP);
            dVar2.getClass();
            dVar2.getClass();
            dVar2.f299g = 1;
            C0029e c0029eD = AbstractC0046w.d(C.t(dVar2));
            try {
                t tVar = new t(c0029eD);
                Object objF = F(mVar, i2, j2, tVar);
                if (objF == g.f322m) {
                    tVar.a(mVar, i2);
                } else {
                    Object obj = g.f324o;
                    y0.l lVar2 = this.f309c;
                    q0.i iVar = c0029eD.f227f;
                    if (objF == obj) {
                        if (j2 < t()) {
                            mVar.a();
                        }
                        m mVar3 = (m) f304i.get(this);
                        while (true) {
                            if (v(f300d.get(this), z2)) {
                                c0029eD.c(new l(new j(r())));
                                break;
                            }
                            long andIncrement = f301e.getAndIncrement(this);
                            long j3 = g.f312b;
                            long j4 = andIncrement / j3;
                            int i6 = (int) (andIncrement % j3);
                            if (mVar3.f444c != j4) {
                                m mVarQ = q(j4, mVar3);
                                if (mVarQ != null) {
                                    mVar2 = mVarQ;
                                }
                            } else {
                                mVar2 = mVar3;
                            }
                            m mVar4 = mVar2;
                            Object objF2 = F(mVar2, i6, andIncrement, tVar);
                            if (objF2 == g.f322m) {
                                tVar.a(mVar4, i6);
                                break;
                            }
                            if (objF2 == g.f324o) {
                                if (andIncrement < t()) {
                                    mVar4.a();
                                }
                                mVar3 = mVar4;
                                z2 = true;
                            } else {
                                if (objF2 == g.f323n) {
                                    throw new IllegalStateException("unexpected".toString());
                                }
                                mVar4.a();
                                lVar = new l(objF2);
                                qVar = lVar2 != null ? new L0.q(lVar2, objF2, iVar) : null;
                                i3 = c0029eD.f189d;
                            }
                        }
                    } else {
                        mVar.a();
                        lVar = new l(objF);
                        qVar = lVar2 != null ? new L0.q(lVar2, objF, iVar) : null;
                        i3 = c0029eD.f189d;
                    }
                    c0029eD.v(lVar, i3, qVar);
                }
                objP = c0029eD.p();
                if (objP == aVar) {
                    return aVar;
                }
            } catch (Throwable th) {
                c0029eD.u();
                throw th;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C.G(objP);
        }
        return ((l) objP).f334a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void C(h0 h0Var, boolean z2) {
        Throwable thS;
        if (h0Var instanceof InterfaceC0028d) {
            q0.d dVar = (q0.d) h0Var;
            if (z2) {
                thS = r();
                if (thS == null) {
                    thS = new n("Channel was closed");
                }
            } else {
                thS = s();
            }
            dVar.c(C.n(thS));
            return;
        }
        if (h0Var instanceof t) {
            ((t) h0Var).f342b.c(new l(new j(r())));
            return;
        }
        if (!(h0Var instanceof b)) {
            throw new IllegalStateException(("Unexpected waiter: " + h0Var).toString());
        }
        b bVar = (b) h0Var;
        C0029e c0029e = bVar.f292c;
        z0.i.b(c0029e);
        bVar.f292c = null;
        bVar.f291b = g.f321l;
        Throwable thR = bVar.f293d.r();
        if (thR == null) {
            c0029e.c(Boolean.FALSE);
        } else {
            c0029e.c(C.n(thR));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean D(Object obj, Object obj2) {
        boolean z2 = obj instanceof t;
        y0.l lVar = this.f309c;
        if (z2) {
            z0.i.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            C0029e c0029e = ((t) obj).f342b;
            return g.a(c0029e, new l(obj2), lVar != null ? new L0.q(lVar, obj2, c0029e.f227f) : null);
        }
        if (!(obj instanceof b)) {
            if (obj instanceof InterfaceC0028d) {
                z0.i.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
                InterfaceC0028d interfaceC0028d = (InterfaceC0028d) obj;
                return g.a(interfaceC0028d, obj2, lVar != null ? new L0.q(lVar, obj2, ((C0029e) interfaceC0028d).f227f) : null);
            }
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
        z0.i.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
        b bVar = (b) obj;
        C0029e c0029e2 = bVar.f292c;
        z0.i.b(c0029e2);
        bVar.f292c = null;
        bVar.f291b = obj2;
        Boolean bool = Boolean.TRUE;
        y0.l lVar2 = bVar.f293d.f309c;
        return g.a(c0029e2, bool, lVar2 != null ? new L0.q(lVar2, obj2, c0029e2.f227f) : null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object F(m mVar, int i2, long j2, Object obj) {
        Object objK = mVar.k(i2);
        AtomicReferenceArray atomicReferenceArray = mVar.f336f;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f300d;
        if (objK == null) {
            if (j2 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return g.f323n;
                }
                if (mVar.j(objK, i2, obj)) {
                    n();
                    return g.f322m;
                }
            }
        } else if (objK == g.f314d && mVar.j(objK, i2, g.f318i)) {
            n();
            Object obj2 = atomicReferenceArray.get(i2 * 2);
            mVar.m(i2, null);
            return obj2;
        }
        while (true) {
            Object objK2 = mVar.k(i2);
            if (objK2 == null || objK2 == g.f315e) {
                if (j2 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (mVar.j(objK2, i2, g.h)) {
                        n();
                        return g.f324o;
                    }
                } else {
                    if (obj == null) {
                        return g.f323n;
                    }
                    if (mVar.j(objK2, i2, obj)) {
                        n();
                        return g.f322m;
                    }
                }
            } else if (objK2 != g.f314d) {
                x xVar = g.f319j;
                if (objK2 == xVar) {
                    return g.f324o;
                }
                if (objK2 == g.h) {
                    return g.f324o;
                }
                if (objK2 == g.f321l) {
                    n();
                    return g.f324o;
                }
                if (objK2 != g.f317g && mVar.j(objK2, i2, g.f316f)) {
                    boolean z2 = objK2 instanceof w;
                    if (z2) {
                        objK2 = ((w) objK2).f343a;
                    }
                    if (E(objK2)) {
                        mVar.n(i2, g.f318i);
                        n();
                        Object obj3 = atomicReferenceArray.get(i2 * 2);
                        mVar.m(i2, null);
                        return obj3;
                    }
                    mVar.n(i2, xVar);
                    mVar.h();
                    if (z2) {
                        n();
                    }
                    return g.f324o;
                }
            } else if (mVar.j(objK2, i2, g.f318i)) {
                n();
                Object obj4 = atomicReferenceArray.get(i2 * 2);
                mVar.m(i2, null);
                return obj4;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int G(m mVar, int i2, Object obj, long j2, Object obj2, boolean z2) {
        while (true) {
            Object objK = mVar.k(i2);
            if (objK == null) {
                if (!h(j2) || z2) {
                    if (z2) {
                        if (mVar.j(null, i2, g.f319j)) {
                            mVar.h();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (mVar.j(null, i2, obj2)) {
                            return 2;
                        }
                    }
                } else if (mVar.j(null, i2, g.f314d)) {
                    return 1;
                }
            } else {
                if (objK != g.f315e) {
                    x xVar = g.f320k;
                    if (objK == xVar) {
                        mVar.m(i2, null);
                        return 5;
                    }
                    if (objK == g.h) {
                        mVar.m(i2, null);
                        return 5;
                    }
                    if (objK == g.f321l) {
                        mVar.m(i2, null);
                        d();
                        return 4;
                    }
                    mVar.m(i2, null);
                    if (objK instanceof w) {
                        objK = ((w) objK).f343a;
                    }
                    if (D(objK, obj)) {
                        mVar.n(i2, g.f318i);
                        return 0;
                    }
                    if (mVar.f336f.getAndSet((i2 * 2) + 1, xVar) == xVar) {
                        return 5;
                    }
                    mVar.l(i2, true);
                    return 5;
                }
                if (mVar.j(objK, i2, g.f314d)) {
                    return 1;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void H(long j2) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j3;
        long j4;
        if (x()) {
            return;
        }
        do {
            atomicLongFieldUpdater = f302f;
        } while (atomicLongFieldUpdater.get(this) <= j2);
        int i2 = g.f313c;
        int i3 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f303g;
            if (i3 >= i2) {
                do {
                    j3 = atomicLongFieldUpdater2.get(this);
                } while (!atomicLongFieldUpdater2.compareAndSet(this, j3, 4611686018427387904L + (j3 & 4611686018427387903L)));
                while (true) {
                    long j5 = atomicLongFieldUpdater.get(this);
                    long j6 = atomicLongFieldUpdater2.get(this);
                    long j7 = j6 & 4611686018427387903L;
                    boolean z2 = (j6 & 4611686018427387904L) != 0;
                    if (j5 == j7 && j5 == atomicLongFieldUpdater.get(this)) {
                        break;
                    } else if (!z2) {
                        atomicLongFieldUpdater2.compareAndSet(this, j6, j7 + 4611686018427387904L);
                    }
                }
                do {
                    j4 = atomicLongFieldUpdater2.get(this);
                } while (!atomicLongFieldUpdater2.compareAndSet(this, j4, j4 & 4611686018427387903L));
                return;
            }
            long j8 = atomicLongFieldUpdater.get(this);
            if (j8 == (atomicLongFieldUpdater2.get(this) & 4611686018427387903L) && j8 == atomicLongFieldUpdater.get(this)) {
                return;
            } else {
                i3++;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // I0.u
    public final void a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        i(cancellationException, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // I0.v
    public final boolean d() {
        return v(f300d.get(this), false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v32, resolved type: G0.e */
    /* JADX DEBUG: Multi-variable search result rejected for r2v36, resolved type: G0.e */
    /* JADX DEBUG: Multi-variable search result rejected for r2v8, resolved type: G0.e */
    /* JADX DEBUG: Multi-variable search result rejected for r2v9, resolved type: G0.e */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01d1, code lost:
    
        r2.u();
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01d4, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:?, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ee, code lost:
    
        r5 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f2, code lost:
    
        c(r26, r27, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00f5, code lost:
    
        r2 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00f6, code lost:
    
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00fa, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00fb, code lost:
    
        r2 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x014c, code lost:
    
        if (r24 >= r5.get(r26)) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x014e, code lost:
    
        r19.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0151, code lost:
    
        r1 = r27;
        r2 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0155, code lost:
    
        c(r26, r1, r2);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    @Override // I0.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object e(n0.q qVar, K0.c cVar) throws Throwable {
        m mVar;
        Object objZ;
        C0029e c0029e;
        C0029e c0029e2;
        m0.g gVar;
        C0029e c0029e3;
        m mVar2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
        m mVar3 = (m) atomicReferenceFieldUpdater.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f300d;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zV = v(andIncrement, false);
            int i2 = g.f312b;
            long j3 = i2;
            long j4 = j2 / j3;
            int i3 = (int) (j2 % j3);
            long j5 = mVar3.f444c;
            m0.g gVar2 = m0.g.f2624a;
            r0.a aVar = r0.a.f2796b;
            if (j5 != j4) {
                m mVarB = b(this, j4, mVar3);
                if (mVarB != null) {
                    mVar = mVarB;
                } else if (zV) {
                    objZ = z(qVar, cVar);
                    if (objZ != aVar) {
                        return gVar2;
                    }
                }
            } else {
                mVar = mVar3;
            }
            int iG = g(this, mVar, i3, qVar, j2, null, zV);
            if (iG == 0) {
                mVar.a();
                return gVar2;
            }
            if (iG == 1) {
                break;
            }
            if (iG != 2) {
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = f301e;
                if (iG == 3) {
                    C0029e c0029eD = AbstractC0046w.d(C.t(cVar));
                    m mVar4 = mVar;
                    try {
                        int iG2 = g(this, mVar4, i3, qVar, j2, c0029eD, false);
                        try {
                            if (iG2 == 0) {
                                c0029e2 = c0029eD;
                                gVar = gVar2;
                                mVar.a();
                            } else if (iG2 == 1) {
                                c0029e2 = c0029eD;
                                gVar = gVar2;
                                c0029e2.c(gVar);
                                objZ = c0029e2.p();
                                if (objZ != aVar) {
                                    objZ = gVar;
                                }
                                if (objZ != aVar) {
                                    return gVar;
                                }
                            } else {
                                if (iG2 == 2) {
                                    c0029e2 = c0029eD;
                                    gVar = gVar2;
                                    c0029e2.a(mVar, i3 + i2);
                                } else if (iG2 == 4) {
                                    c0029e2 = c0029eD;
                                    gVar = gVar2;
                                    if (j2 < atomicLongFieldUpdater2.get(this)) {
                                        mVar.a();
                                    }
                                    c(this, qVar, c0029e2);
                                } else {
                                    if (iG2 != 5) {
                                        throw new IllegalStateException("unexpected".toString());
                                    }
                                    mVar.a();
                                    m mVar5 = (m) atomicReferenceFieldUpdater.get(this);
                                    while (true) {
                                        long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                        long j6 = andIncrement2 & 1152921504606846975L;
                                        boolean zV2 = v(andIncrement2, false);
                                        int i4 = g.f312b;
                                        long j7 = i4;
                                        long j8 = j6 / j7;
                                        int i5 = (int) (j6 % j7);
                                        if (mVar5.f444c != j8) {
                                            try {
                                                m mVarB2 = b(this, j8, mVar5);
                                                if (mVarB2 != null) {
                                                    c0029e3 = c0029eD;
                                                    mVar2 = mVarB2;
                                                } else if (zV2) {
                                                    break;
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                C0029e c0029e4 = c0029eD;
                                            }
                                        } else {
                                            c0029e3 = c0029eD;
                                            mVar2 = mVar5;
                                        }
                                        c0029eD = c0029e3;
                                        m mVar6 = mVar2;
                                        int iG3 = g(this, mVar2, i5, qVar, j6, c0029eD, zV2);
                                        if (iG3 == 0) {
                                            c0029e2 = c0029eD;
                                            gVar = gVar2;
                                            mVar6.a();
                                            break;
                                        }
                                        if (iG3 == 1) {
                                            break;
                                        }
                                        if (iG3 == 2) {
                                            n0.q qVar2 = qVar;
                                            c0029e2 = c0029eD;
                                            if (zV2) {
                                                mVar6.h();
                                            } else {
                                                c0029e2.a(mVar6, i5 + i4);
                                            }
                                        } else {
                                            if (iG3 == 3) {
                                                throw new IllegalStateException("unexpected".toString());
                                            }
                                            if (iG3 == 4) {
                                                break;
                                            }
                                            if (iG3 == 5) {
                                                mVar6.a();
                                            }
                                            mVar5 = mVar6;
                                        }
                                    }
                                }
                                objZ = c0029e2.p();
                                if (objZ != aVar) {
                                }
                                if (objZ != aVar) {
                                }
                            }
                            c0029e2.c(gVar);
                            objZ = c0029e2.p();
                            if (objZ != aVar) {
                            }
                            if (objZ != aVar) {
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            c0029e = mVar4;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        c0029e = c0029eD;
                    }
                } else if (iG != 4) {
                    if (iG == 5) {
                        mVar.a();
                    }
                    mVar3 = mVar;
                } else {
                    if (j2 < atomicLongFieldUpdater2.get(this)) {
                        mVar.a();
                    }
                    Object objZ2 = z(qVar, cVar);
                    if (objZ2 == aVar) {
                        return objZ2;
                    }
                }
            } else {
                if (!zV) {
                    return gVar2;
                }
                mVar.h();
                objZ = z(qVar, cVar);
                if (objZ != aVar) {
                    return gVar2;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // I0.v
    public final void f(F0.k kVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = f307l;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, kVar)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            x xVar = g.f326q;
            if (obj != xVar) {
                if (obj == g.f327r) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked".toString());
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
            x xVar2 = g.f327r;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, xVar, xVar2)) {
                if (atomicReferenceFieldUpdater.get(this) != xVar) {
                    break;
                }
            }
            kVar.invoke(r());
            return;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean h(long j2) {
        return j2 < f302f.get(this) || j2 < f301e.get(this) + ((long) this.f308b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean i(Throwable th, boolean z2) {
        boolean z3;
        long j2;
        long j3;
        long j4;
        Object obj;
        long j5;
        long j6;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f300d;
        if (z2) {
            do {
                j6 = atomicLongFieldUpdater.get(this);
                if (((int) (j6 >> 60)) != 0) {
                    break;
                }
                m mVar = g.f311a;
            } while (!atomicLongFieldUpdater.compareAndSet(this, j6, (1 << 60) + (j6 & 1152921504606846975L)));
        }
        x xVar = g.f328s;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f306k;
            if (atomicReferenceFieldUpdater.compareAndSet(this, xVar, th)) {
                z3 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(this) != xVar) {
                z3 = false;
                break;
            }
        }
        if (z2) {
            do {
                j5 = atomicLongFieldUpdater.get(this);
            } while (!atomicLongFieldUpdater.compareAndSet(this, j5, (3 << 60) + (j5 & 1152921504606846975L)));
        } else {
            do {
                j2 = atomicLongFieldUpdater.get(this);
                int i2 = (int) (j2 >> 60);
                if (i2 == 0) {
                    j3 = j2 & 1152921504606846975L;
                    j4 = 2;
                } else {
                    if (i2 != 1) {
                        break;
                    }
                    j3 = j2 & 1152921504606846975L;
                    j4 = 3;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(this, j2, (j4 << 60) + j3));
        }
        d();
        if (z3) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f307l;
                obj = atomicReferenceFieldUpdater2.get(this);
                x xVar2 = obj == null ? g.f326q : g.f327r;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj, xVar2)) {
                    if (atomicReferenceFieldUpdater2.get(this) != obj) {
                        break;
                    }
                }
            }
            if (obj != null) {
                z0.q.a(1, obj);
                ((y0.l) obj).invoke(r());
            }
        }
        return z3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // I0.u
    public final b iterator() {
        return new b(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // I0.u
    public final Object j() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f301e;
        long j2 = atomicLongFieldUpdater.get(this);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f300d;
        long j3 = atomicLongFieldUpdater2.get(this);
        if (v(j3, true)) {
            return new j(r());
        }
        long j4 = j3 & 1152921504606846975L;
        Object obj = l.f333b;
        if (j2 >= j4) {
            return obj;
        }
        Object obj2 = g.f320k;
        m mVar = (m) f304i.get(this);
        while (!v(atomicLongFieldUpdater2.get(this), true)) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j5 = g.f312b;
            long j6 = andIncrement / j5;
            int i2 = (int) (andIncrement % j5);
            if (mVar.f444c != j6) {
                m mVarQ = q(j6, mVar);
                if (mVarQ == null) {
                    continue;
                } else {
                    mVar = mVarQ;
                }
            }
            Object objF = F(mVar, i2, andIncrement, obj2);
            if (objF == g.f322m) {
                h0 h0Var = obj2 instanceof h0 ? (h0) obj2 : null;
                if (h0Var != null) {
                    h0Var.a(mVar, i2);
                }
                H(andIncrement);
                mVar.h();
            } else if (objF == g.f324o) {
                if (andIncrement < t()) {
                    mVar.a();
                }
            } else {
                if (objF == g.f323n) {
                    throw new IllegalStateException("unexpected".toString());
                }
                mVar.a();
                obj = objF;
            }
            return obj;
        }
        return new j(r());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x008f, code lost:
    
        r1 = (I0.m) ((L0.d) L0.d.f410b.get(r1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final m k(long j2) {
        Object objG;
        long j3;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj = f305j.get(this);
        m mVar = (m) h.get(this);
        if (mVar.f444c > ((m) obj).f444c) {
            obj = mVar;
        }
        m mVar2 = (m) f304i.get(this);
        if (mVar2.f444c > ((m) obj).f444c) {
            obj = mVar2;
        }
        L0.d dVar = (L0.d) obj;
        loop0: while (true) {
            dVar.getClass();
            Object obj2 = L0.d.f409a.get(dVar);
            x xVar = AbstractC0050a.f402b;
            objG = null;
            if (obj2 == xVar) {
                break;
            }
            L0.d dVar2 = (L0.d) obj2;
            if (dVar2 == null) {
                do {
                    atomicReferenceFieldUpdater = L0.d.f409a;
                    if (atomicReferenceFieldUpdater.compareAndSet(dVar, null, xVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(dVar) == null);
            } else {
                dVar = dVar2;
            }
        }
        m mVar3 = (m) dVar;
        if (w()) {
            m mVar4 = mVar3;
            loop2: do {
                int i2 = g.f312b - 1;
                while (true) {
                    if (-1 >= i2) {
                        break;
                    }
                    j3 = (mVar4.f444c * g.f312b) + i2;
                    if (j3 < f301e.get(this)) {
                        break loop2;
                    }
                    while (true) {
                        Object objK = mVar4.k(i2);
                        if (objK != null && objK != g.f315e) {
                            if (objK == g.f314d) {
                                break loop2;
                            }
                        } else {
                            if (mVar4.j(objK, i2, g.f321l)) {
                                mVar4.h();
                                break;
                            }
                        }
                    }
                    i2--;
                }
            } while (mVar4 != null);
            j3 = -1;
            if (j3 != -1) {
                m(j3);
            }
        }
        loop5: for (m mVar5 = mVar3; mVar5 != null; mVar5 = (m) ((L0.d) L0.d.f410b.get(mVar5))) {
            for (int i3 = g.f312b - 1; -1 < i3; i3--) {
                if ((mVar5.f444c * g.f312b) + i3 < j2) {
                    break loop5;
                }
                while (true) {
                    Object objK2 = mVar5.k(i3);
                    if (objK2 != null && objK2 != g.f315e) {
                        if (!(objK2 instanceof w)) {
                            if (!(objK2 instanceof h0)) {
                                break;
                            }
                            if (mVar5.j(objK2, i3, g.f321l)) {
                                objG = AbstractC0050a.g(objG, objK2);
                                mVar5.l(i3, true);
                                break;
                            }
                        } else {
                            if (mVar5.j(objK2, i3, g.f321l)) {
                                objG = AbstractC0050a.g(objG, ((w) objK2).f343a);
                                mVar5.l(i3, true);
                                break;
                            }
                        }
                    } else {
                        if (mVar5.j(objK2, i3, g.f321l)) {
                            mVar5.h();
                            break;
                        }
                    }
                }
            }
        }
        if (objG != null) {
            if (objG instanceof ArrayList) {
                ArrayList arrayList = (ArrayList) objG;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    C((h0) arrayList.get(size), true);
                }
            } else {
                C((h0) objG, true);
            }
        }
        return mVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // I0.u
    public final Object l(q0.d dVar) {
        return A(this, dVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m(long j2) {
        C0039o c0039oB;
        m mVar = (m) f304i.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f301e;
            long j3 = atomicLongFieldUpdater.get(this);
            if (j2 < Math.max(this.f308b + j3, f302f.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j3, j3 + 1)) {
                long j4 = g.f312b;
                long j5 = j3 / j4;
                int i2 = (int) (j3 % j4);
                if (mVar.f444c != j5) {
                    m mVarQ = q(j5, mVar);
                    if (mVarQ == null) {
                        continue;
                    } else {
                        mVar = mVarQ;
                    }
                }
                Object objF = F(mVar, i2, j3, null);
                if (objF != g.f324o) {
                    mVar.a();
                    y0.l lVar = this.f309c;
                    if (lVar != null && (c0039oB = AbstractC0050a.b(lVar, objF, null)) != null) {
                        throw c0039oB;
                    }
                } else if (j3 < t()) {
                    mVar.a();
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0195, code lost:
    
        u(r16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0198, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n() {
        Object objC;
        if (x()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f305j;
        m mVar = (m) atomicReferenceFieldUpdater.get(this);
        loop0: while (true) {
            long andIncrement = f302f.getAndIncrement(this);
            long j2 = andIncrement / g.f312b;
            if (t() <= andIncrement) {
                if (mVar.f444c < j2 && mVar.b() != null) {
                    y(j2, mVar);
                }
                u(this);
                return;
            }
            if (mVar.f444c != j2) {
                f fVar = f.f310j;
                while (true) {
                    objC = AbstractC0050a.c(mVar, j2);
                    if (!AbstractC0050a.f(objC)) {
                        L0.v vVarD = AbstractC0050a.d(objC);
                        while (true) {
                            L0.v vVar = (L0.v) atomicReferenceFieldUpdater.get(this);
                            if (vVar.f444c >= vVarD.f444c) {
                                break;
                            }
                            if (!vVarD.i()) {
                                break;
                            }
                            while (!atomicReferenceFieldUpdater.compareAndSet(this, vVar, vVarD)) {
                                if (atomicReferenceFieldUpdater.get(this) != vVar) {
                                    if (vVarD.e()) {
                                        vVarD.d();
                                    }
                                }
                            }
                            if (vVar.e()) {
                                vVar.d();
                            }
                        }
                    } else {
                        break;
                    }
                }
                m mVar2 = null;
                if (AbstractC0050a.f(objC)) {
                    d();
                    y(j2, mVar);
                    u(this);
                } else {
                    m mVar3 = (m) AbstractC0050a.d(objC);
                    long j3 = mVar3.f444c;
                    if (j3 > j2) {
                        long j4 = j3 * g.f312b;
                        if (f302f.compareAndSet(this, andIncrement + 1, j4)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = f303g;
                            if ((atomicLongFieldUpdater.addAndGet(this, j4 - andIncrement) & 4611686018427387904L) != 0) {
                                while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
                                }
                            }
                        } else {
                            u(this);
                        }
                    } else {
                        mVar2 = mVar3;
                    }
                }
                if (mVar2 == null) {
                    continue;
                } else {
                    mVar = mVar2;
                }
            }
            int i2 = (int) (andIncrement % g.f312b);
            Object objK = mVar.k(i2);
            boolean z2 = objK instanceof h0;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f301e;
            if (!z2 || andIncrement < atomicLongFieldUpdater2.get(this) || !mVar.j(objK, i2, g.f317g)) {
                while (true) {
                    Object objK2 = mVar.k(i2);
                    if (!(objK2 instanceof h0)) {
                        if (objK2 != g.f319j) {
                            if (objK2 != null) {
                                if (objK2 == g.f314d || objK2 == g.h || objK2 == g.f318i || objK2 == g.f320k || objK2 == g.f321l) {
                                    break loop0;
                                }
                                if (objK2 != g.f316f) {
                                    throw new IllegalStateException(("Unexpected cell state: " + objK2).toString());
                                }
                            } else if (mVar.j(objK2, i2, g.f315e)) {
                                break loop0;
                            }
                        } else {
                            break;
                        }
                    } else if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                        if (mVar.j(objK2, i2, new w((h0) objK2))) {
                            break loop0;
                        }
                    } else if (mVar.j(objK2, i2, g.f317g)) {
                        if (E(objK2)) {
                            mVar.n(i2, g.f314d);
                            break;
                        } else {
                            mVar.n(i2, g.f319j);
                            mVar.h();
                        }
                    }
                }
            } else if (E(objK)) {
                mVar.n(i2, g.f314d);
                break;
            } else {
                mVar.n(i2, g.f319j);
                mVar.h();
                u(this);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // I0.v
    public final boolean o(Throwable th) {
        return i(th, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:66:?, code lost:
    
        return r1;
     */
    @Override // I0.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object p(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        m mVar;
        m mVar2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f300d;
        boolean z2 = v(atomicLongFieldUpdater.get(this), false) ? false : !h(r0 & 1152921504606846975L);
        k kVar = l.f333b;
        if (!z2) {
            R.e eVar = g.f319j;
            m mVar3 = (m) h.get(this);
            while (true) {
                long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
                long j2 = andIncrement & 1152921504606846975L;
                boolean zV = v(andIncrement, false);
                int i2 = g.f312b;
                long j3 = i2;
                long j4 = j2 / j3;
                int i3 = (int) (j2 % j3);
                if (mVar3.f444c != j4) {
                    m mVarB = b(this, j4, mVar3);
                    if (mVarB != null) {
                        mVar = mVarB;
                    } else if (zV) {
                        return new j(s());
                    }
                } else {
                    mVar = mVar3;
                }
                m mVar4 = mVar;
                int iG = g(this, mVar, i3, obj, j2, eVar, zV);
                m0.g gVar = m0.g.f2624a;
                if (iG == 0) {
                    mVar4.a();
                    break;
                }
                if (iG == 1) {
                    break;
                }
                if (iG == 2) {
                    if (zV) {
                        mVar4.h();
                        return new j(s());
                    }
                    h0 h0Var = eVar instanceof h0 ? (h0) eVar : null;
                    if (h0Var != null) {
                        mVar2 = mVar4;
                        h0Var.a(mVar2, i3 + i2);
                    } else {
                        mVar2 = mVar4;
                    }
                    mVar2.h();
                    return kVar;
                }
                if (iG == 3) {
                    throw new IllegalStateException("unexpected".toString());
                }
                if (iG == 4) {
                    if (j2 < f301e.get(this)) {
                        mVar4.a();
                    }
                    return new j(s());
                }
                if (iG == 5) {
                    mVar4.a();
                }
                mVar3 = mVar4;
            }
        } else {
            return kVar;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final m q(long j2, m mVar) {
        Object objC;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j3;
        m mVar2 = g.f311a;
        f fVar = f.f310j;
        loop0: while (true) {
            objC = AbstractC0050a.c(mVar, j2);
            if (!AbstractC0050a.f(objC)) {
                L0.v vVarD = AbstractC0050a.d(objC);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f304i;
                    L0.v vVar = (L0.v) atomicReferenceFieldUpdater.get(this);
                    if (vVar.f444c >= vVarD.f444c) {
                        break loop0;
                    }
                    if (!vVarD.i()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, vVar, vVarD)) {
                        if (atomicReferenceFieldUpdater.get(this) != vVar) {
                            if (vVarD.e()) {
                                vVarD.d();
                            }
                        }
                    }
                    if (vVar.e()) {
                        vVar.d();
                    }
                }
            } else {
                break;
            }
        }
        if (AbstractC0050a.f(objC)) {
            d();
            if (mVar.f444c * g.f312b >= t()) {
                return null;
            }
            mVar.a();
            return null;
        }
        m mVar3 = (m) AbstractC0050a.d(objC);
        boolean zX = x();
        long j4 = mVar3.f444c;
        if (!zX && j2 <= f302f.get(this) / g.f312b) {
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f305j;
                L0.v vVar2 = (L0.v) atomicReferenceFieldUpdater2.get(this);
                if (vVar2.f444c >= j4 || !mVar3.i()) {
                    break;
                }
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, vVar2, mVar3)) {
                    if (atomicReferenceFieldUpdater2.get(this) != vVar2) {
                        if (mVar3.e()) {
                            mVar3.d();
                        }
                    }
                }
                if (vVar2.e()) {
                    vVar2.d();
                }
            }
        }
        if (j4 <= j2) {
            return mVar3;
        }
        long j5 = g.f312b * j4;
        do {
            atomicLongFieldUpdater = f301e;
            j3 = atomicLongFieldUpdater.get(this);
            if (j3 >= j5) {
                break;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j3, j5));
        if (j4 * g.f312b >= t()) {
            return null;
        }
        mVar3.a();
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Throwable r() {
        return (Throwable) f306k.get(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Throwable s() {
        Throwable thR = r();
        return thR == null ? new o("Channel was closed") : thR;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long t() {
        return f300d.get(this) & 1152921504606846975L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v8, resolved type: I0.m[] */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01a2, code lost:
    
        r3 = (I0.m) r3.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01a9, code lost:
    
        if (r3 != null) goto L89;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        int i2 = (int) (f300d.get(this) >> 60);
        if (i2 == 2) {
            sb.append("closed,");
        } else if (i2 == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.f308b + ',');
        sb.append("data=[");
        int i3 = 0;
        List listK = AbstractC0275g.K(f304i.get(this), h.get(this), f305j.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listK) {
            if (((m) obj) != g.f311a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j2 = ((m) next).f444c;
            do {
                Object next2 = it.next();
                long j3 = ((m) next2).f444c;
                if (j2 > j3) {
                    next = next2;
                    j2 = j3;
                }
            } while (it.hasNext());
        }
        m mVar = (m) next;
        long j4 = f301e.get(this);
        long jT = t();
        loop2: while (true) {
            int i4 = g.f312b;
            int i5 = i3;
            while (true) {
                if (i5 >= i4) {
                    break;
                }
                long j5 = (mVar.f444c * g.f312b) + i5;
                if (j5 >= jT && j5 >= j4) {
                    break loop2;
                }
                Object objK = mVar.k(i5);
                Object obj2 = mVar.f336f.get(i5 * 2);
                if (objK instanceof InterfaceC0028d) {
                    string = (j5 >= j4 || j5 < jT) ? (j5 >= jT || j5 < j4) ? "cont" : "send" : "receive";
                } else if (objK instanceof t) {
                    string = "receiveCatching";
                } else if (objK instanceof w) {
                    string = "EB(" + objK + ')';
                } else if (z0.i.a(objK, g.f316f) ? true : z0.i.a(objK, g.f317g)) {
                    string = "resuming_sender";
                } else if (objK == null ? true : objK.equals(g.f315e) ? true : z0.i.a(objK, g.f318i) ? true : z0.i.a(objK, g.h) ? true : z0.i.a(objK, g.f320k) ? true : z0.i.a(objK, g.f319j) ? true : z0.i.a(objK, g.f321l)) {
                    i5++;
                } else {
                    string = objK.toString();
                }
                if (obj2 != null) {
                    sb.append("(" + string + ',' + obj2 + "),");
                } else {
                    sb.append(string + ',');
                }
                i5++;
            }
            i3 = 0;
        }
        if (sb.length() == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        if (sb.charAt(F0.l.F(sb)) == ',') {
            z0.i.d(sb.deleteCharAt(sb.length() - 1), "this.deleteCharAt(index)");
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00c6, code lost:
    
        r0 = (I0.m) ((L0.d) L0.d.f410b.get(r0));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean v(long j2, boolean z2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int i2 = (int) (j2 >> 60);
        if (i2 == 0 || i2 == 1) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f301e;
        if (i2 == 2) {
            k(j2 & 1152921504606846975L);
            if (z2) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f304i;
                    m mVarQ = (m) atomicReferenceFieldUpdater.get(this);
                    long j3 = atomicLongFieldUpdater.get(this);
                    if (t() <= j3) {
                        break;
                    }
                    long j4 = g.f312b;
                    long j5 = j3 / j4;
                    if (mVarQ.f444c != j5 && (mVarQ = q(j5, mVarQ)) == null) {
                        if (((m) atomicReferenceFieldUpdater.get(this)).f444c < j5) {
                            break;
                        }
                    } else {
                        mVarQ.a();
                        int i3 = (int) (j3 % j4);
                        while (true) {
                            Object objK = mVarQ.k(i3);
                            if (objK == null || objK == g.f315e) {
                                if (mVarQ.j(objK, i3, g.h)) {
                                    n();
                                    break;
                                }
                            } else {
                                if (objK == g.f314d) {
                                    return false;
                                }
                                if (objK != g.f319j && objK != g.f321l && objK != g.f318i && objK != g.h) {
                                    if (objK == g.f317g) {
                                        return false;
                                    }
                                    if (objK != g.f316f && j3 == atomicLongFieldUpdater.get(this)) {
                                        return false;
                                    }
                                }
                            }
                        }
                        f301e.compareAndSet(this, j3, j3 + 1);
                    }
                }
            }
        } else {
            if (i2 != 3) {
                throw new IllegalStateException(("unexpected close status: " + i2).toString());
            }
            m mVarK = k(j2 & 1152921504606846975L);
            C0039o c0039oB = null;
            Object objG = null;
            loop0: do {
                int i4 = g.f312b - 1;
                while (true) {
                    if (-1 >= i4) {
                        break;
                    }
                    long j6 = (mVarK.f444c * g.f312b) + i4;
                    while (true) {
                        Object objK2 = mVarK.k(i4);
                        if (objK2 == g.f318i) {
                            break loop0;
                        }
                        x xVar = g.f314d;
                        AtomicReferenceArray atomicReferenceArray = mVarK.f336f;
                        y0.l lVar = this.f309c;
                        if (objK2 == xVar) {
                            if (j6 < atomicLongFieldUpdater.get(this)) {
                                break loop0;
                            }
                            if (mVarK.j(objK2, i4, g.f321l)) {
                                if (lVar != null) {
                                    c0039oB = AbstractC0050a.b(lVar, atomicReferenceArray.get(i4 * 2), c0039oB);
                                }
                                mVarK.m(i4, null);
                                mVarK.h();
                            }
                        } else if (objK2 == g.f315e || objK2 == null) {
                            if (mVarK.j(objK2, i4, g.f321l)) {
                                mVarK.h();
                                break;
                            }
                        } else if (!(objK2 instanceof h0) && !(objK2 instanceof w)) {
                            x xVar2 = g.f317g;
                            if (objK2 == xVar2 || objK2 == g.f316f) {
                                break loop0;
                            }
                            if (objK2 != xVar2) {
                                break;
                            }
                        } else {
                            if (j6 < atomicLongFieldUpdater.get(this)) {
                                break loop0;
                            }
                            h0 h0Var = objK2 instanceof w ? ((w) objK2).f343a : (h0) objK2;
                            if (mVarK.j(objK2, i4, g.f321l)) {
                                if (lVar != null) {
                                    c0039oB = AbstractC0050a.b(lVar, atomicReferenceArray.get(i4 * 2), c0039oB);
                                }
                                objG = AbstractC0050a.g(objG, h0Var);
                                mVarK.m(i4, null);
                                mVarK.h();
                            }
                        }
                    }
                    i4--;
                }
            } while (mVarK != null);
            if (objG != null) {
                if (objG instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) objG;
                    for (int size = arrayList.size() - 1; -1 < size; size--) {
                        C((h0) arrayList.get(size), false);
                    }
                } else {
                    C((h0) objG, false);
                }
            }
            if (c0039oB != null) {
                throw c0039oB;
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean w() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean x() {
        long j2 = f302f.get(this);
        return j2 == 0 || j2 == Long.MAX_VALUE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0011, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(long j2, m mVar) {
        m mVar2;
        m mVar3;
        while (mVar.f444c < j2 && (mVar3 = (m) mVar.b()) != null) {
            mVar = mVar3;
        }
        while (true) {
            if (!mVar.c() || (mVar2 = (m) mVar.b()) == null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f305j;
                    L0.v vVar = (L0.v) atomicReferenceFieldUpdater.get(this);
                    if (vVar.f444c >= mVar.f444c) {
                        return;
                    }
                    if (!mVar.i()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, vVar, mVar)) {
                        if (atomicReferenceFieldUpdater.get(this) != vVar) {
                            if (mVar.e()) {
                                mVar.d();
                            }
                        }
                    }
                    if (vVar.e()) {
                        vVar.d();
                        return;
                    }
                    return;
                }
            }
            mVar = mVar2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object z(n0.q qVar, K0.c cVar) throws Throwable {
        C0039o c0039oB;
        C0029e c0029e = new C0029e(1, C.t(cVar));
        c0029e.q();
        y0.l lVar = this.f309c;
        if (lVar == null || (c0039oB = AbstractC0050a.b(lVar, qVar, null)) == null) {
            c0029e.c(C.n(s()));
        } else {
            AbstractC0052a.a(c0039oB, s());
            c0029e.c(C.n(c0039oB));
        }
        Object objP = c0029e.p();
        return objP == r0.a.f2796b ? objP : m0.g.f2624a;
    }
}
