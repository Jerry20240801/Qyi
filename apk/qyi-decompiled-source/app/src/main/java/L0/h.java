package L0;

import G0.AbstractC0042s;
import G0.AbstractC0046w;
import G0.C0037m;
import G0.C0038n;
import G0.G;
import G0.e0;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class h extends G0.A implements s0.c, q0.d {

    /* renamed from: i, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f414i = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "_reusableCancellableContinuation");
    private volatile Object _reusableCancellableContinuation;

    /* renamed from: e, reason: collision with root package name */
    public final AbstractC0042s f415e;

    /* renamed from: f, reason: collision with root package name */
    public final q0.d f416f;

    /* renamed from: g, reason: collision with root package name */
    public Object f417g;
    public final Object h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public h(AbstractC0042s abstractC0042s, s0.b bVar) {
        super(-1);
        this.f415e = abstractC0042s;
        this.f416f = bVar;
        this.f417g = AbstractC0050a.f403c;
        q0.i iVar = bVar.f2843c;
        z0.i.b(iVar);
        this.h = AbstractC0050a.l(iVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.A
    public final void b(Object obj, CancellationException cancellationException) {
        if (obj instanceof C0038n) {
            ((C0038n) obj).f243b.invoke(cancellationException);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // q0.d
    public final void c(Object obj) {
        q0.d dVar = this.f416f;
        q0.i iVarN = dVar.n();
        Throwable thA = m0.d.a(obj);
        Object c0037m = thA == null ? obj : new C0037m(thA, false);
        AbstractC0042s abstractC0042s = this.f415e;
        if (abstractC0042s.o()) {
            this.f417g = c0037m;
            this.f189d = 0;
            abstractC0042s.l(iVarN, this);
            return;
        }
        G gA = e0.a();
        if (gA.t()) {
            this.f417g = c0037m;
            this.f189d = 0;
            gA.q(this);
            return;
        }
        gA.s(true);
        try {
            q0.i iVarN2 = dVar.n();
            Object objM = AbstractC0050a.m(iVarN2, this.h);
            try {
                dVar.c(obj);
                while (gA.u()) {
                }
            } finally {
                AbstractC0050a.h(iVarN2, objM);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // s0.c
    public final s0.c h() {
        q0.d dVar = this.f416f;
        if (dVar instanceof s0.c) {
            return (s0.c) dVar;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.A
    public final Object i() {
        Object obj = this.f417g;
        this.f417g = AbstractC0050a.f403c;
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // q0.d
    public final q0.i n() {
        return this.f416f.n();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "DispatchedContinuation[" + this.f415e + ", " + AbstractC0046w.k(this.f416f) + ']';
    }

    @Override // G0.A
    public final q0.d d() {
        return this;
    }
}
