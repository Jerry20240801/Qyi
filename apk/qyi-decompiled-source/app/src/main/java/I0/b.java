package I0;

import G0.AbstractC0046w;
import G0.C0029e;
import G0.h0;
import L0.x;
import androidx.work.C;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class b implements h0 {

    /* renamed from: b, reason: collision with root package name */
    public Object f291b = g.f325p;

    /* renamed from: c, reason: collision with root package name */
    public C0029e f292c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f293d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public b(e eVar) {
        this.f293d = eVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.h0
    public final void a(L0.v vVar, int i2) {
        C0029e c0029e = this.f292c;
        if (c0029e != null) {
            c0029e.a(vVar, i2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object b(J0.g gVar) throws Throwable {
        C0029e c0029e;
        Boolean bool;
        L0.q qVar;
        int i2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e.f304i;
        e eVar = this.f293d;
        m mVar = (m) atomicReferenceFieldUpdater.get(eVar);
        while (true) {
            eVar.getClass();
            if (eVar.v(e.f300d.get(eVar), true)) {
                this.f291b = g.f321l;
                Throwable thR = eVar.r();
                if (thR == null) {
                    return Boolean.FALSE;
                }
                int i3 = L0.w.f445a;
                throw thR;
            }
            long andIncrement = e.f301e.getAndIncrement(eVar);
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
            x xVar = g.f322m;
            if (objF == xVar) {
                throw new IllegalStateException("unreachable".toString());
            }
            x xVar2 = g.f324o;
            if (objF != xVar2) {
                if (objF != g.f323n) {
                    mVar.a();
                    this.f291b = objF;
                    return Boolean.TRUE;
                }
                e eVar2 = this.f293d;
                C0029e c0029eD = AbstractC0046w.d(C.t(gVar));
                try {
                    this.f292c = c0029eD;
                    c0029e = c0029eD;
                } catch (Throwable th) {
                    th = th;
                    c0029e = c0029eD;
                }
                try {
                    Object objF2 = eVar2.F(mVar, i4, andIncrement, this);
                    if (objF2 == xVar) {
                        a(mVar, i4);
                    } else {
                        q0.i iVar = c0029e.f227f;
                        y0.l lVar = eVar2.f309c;
                        if (objF2 == xVar2) {
                            if (andIncrement < eVar2.t()) {
                                mVar.a();
                            }
                            m mVar2 = (m) e.f304i.get(eVar2);
                            while (true) {
                                if (eVar2.v(e.f300d.get(eVar2), true)) {
                                    C0029e c0029e2 = this.f292c;
                                    z0.i.b(c0029e2);
                                    this.f292c = null;
                                    this.f291b = g.f321l;
                                    Throwable thR2 = eVar.r();
                                    if (thR2 == null) {
                                        c0029e2.c(Boolean.FALSE);
                                    } else {
                                        c0029e2.c(C.n(thR2));
                                    }
                                } else {
                                    long andIncrement2 = e.f301e.getAndIncrement(eVar2);
                                    long j4 = g.f312b;
                                    long j5 = andIncrement2 / j4;
                                    int i5 = (int) (andIncrement2 % j4);
                                    if (mVar2.f444c != j5) {
                                        m mVarQ2 = eVar2.q(j5, mVar2);
                                        if (mVarQ2 != null) {
                                            mVar2 = mVarQ2;
                                        }
                                    }
                                    y0.l lVar2 = lVar;
                                    Object objF3 = eVar2.F(mVar2, i5, andIncrement2, this);
                                    if (objF3 == g.f322m) {
                                        a(mVar2, i5);
                                        break;
                                    }
                                    if (objF3 == g.f324o) {
                                        if (andIncrement2 < eVar2.t()) {
                                            mVar2.a();
                                        }
                                        lVar = lVar2;
                                    } else {
                                        if (objF3 == g.f323n) {
                                            throw new IllegalStateException("unexpected".toString());
                                        }
                                        mVar2.a();
                                        this.f291b = objF3;
                                        this.f292c = null;
                                        bool = Boolean.TRUE;
                                        qVar = lVar2 != null ? new L0.q(lVar2, objF3, iVar) : null;
                                        i2 = c0029e.f189d;
                                    }
                                }
                            }
                        } else {
                            mVar.a();
                            this.f291b = objF2;
                            this.f292c = null;
                            bool = Boolean.TRUE;
                            qVar = lVar != null ? new L0.q(lVar, objF2, iVar) : null;
                            i2 = c0029e.f189d;
                        }
                        c0029e.v(bool, i2, qVar);
                    }
                    return c0029e.p();
                } catch (Throwable th2) {
                    th = th2;
                    c0029e.u();
                    throw th;
                }
            }
            if (andIncrement < eVar.t()) {
                mVar.a();
            }
        }
    }
}
