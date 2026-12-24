package G0;

import L0.AbstractC0050a;
import java.lang.reflect.InvocationTargetException;

/* renamed from: G0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0025a extends X implements q0.d, InterfaceC0044u {

    /* renamed from: d, reason: collision with root package name */
    public final q0.i f221d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AbstractC0025a(q0.i iVar, boolean z2) {
        super(z2);
        I((O) iVar.i(C0043t.f252c));
        this.f221d = iVar.m(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.X
    public final void H(C0039o c0039o) {
        AbstractC0046w.e(this.f221d, c0039o);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.X
    public final void P(Object obj) {
        if (!(obj instanceof C0037m)) {
            W(obj);
            return;
        }
        C0037m c0037m = (C0037m) obj;
        Throwable th = c0037m.f241a;
        c0037m.getClass();
        V(th, C0037m.f240b.get(c0037m) != 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void X(int i2, AbstractC0025a abstractC0025a, y0.p pVar) {
        int iA = androidx.fragment.app.B.a(i2);
        m0.g gVar = m0.g.f2624a;
        if (iA == 0) {
            try {
                AbstractC0050a.i(androidx.work.C.t(androidx.work.C.m(pVar, abstractC0025a, this)), gVar, null);
                return;
            } finally {
                c(androidx.work.C.n(th));
            }
        }
        if (iA != 1) {
            if (iA == 2) {
                androidx.work.C.t(androidx.work.C.m(pVar, abstractC0025a, this)).c(gVar);
                return;
            }
            if (iA != 3) {
                throw new C0039o();
            }
            try {
                q0.i iVar = this.f221d;
                Object objM = AbstractC0050a.m(iVar, null);
                try {
                    z0.q.a(2, pVar);
                    Object objA = pVar.a(abstractC0025a, this);
                    if (objA != r0.a.f2796b) {
                        c(objA);
                    }
                } finally {
                    AbstractC0050a.h(iVar, objM);
                }
            } catch (Throwable th) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // q0.d
    public final void c(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Throwable thA = m0.d.a(obj);
        if (thA != null) {
            obj = new C0037m(thA, false);
        }
        Object objL = L(obj);
        if (objL == AbstractC0046w.f256d) {
            return;
        }
        t(objL);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // q0.d
    public final q0.i n() {
        return this.f221d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.InterfaceC0044u
    public final q0.i q() {
        return this.f221d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.X
    public final String x() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    public void W(Object obj) {
    }

    public void V(Throwable th, boolean z2) {
    }
}
