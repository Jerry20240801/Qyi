package G0;

import a.AbstractC0052a;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public class X implements O, InterfaceC0034j, b0 {

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f218b = AtomicReferenceFieldUpdater.newUpdater(X.class, Object.class, "_state");

    /* renamed from: c, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f219c = AtomicReferenceFieldUpdater.newUpdater(X.class, Object.class, "_parentHandle");
    private volatile Object _parentHandle;
    private volatile Object _state;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public X(boolean z2) {
        this._state = z2 ? AbstractC0046w.f260i : AbstractC0046w.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:7:0x0014 */
    public static C0033i N(L0.l lVar) {
        while (lVar.j()) {
            L0.l lVarF = lVar.f();
            if (lVarF == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = L0.l.f426c;
                Object obj = atomicReferenceFieldUpdater.get(lVar);
                while (true) {
                    lVar = (L0.l) obj;
                    if (!lVar.j()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(lVar);
                }
            } else {
                lVar = lVarF;
            }
        }
        while (true) {
            lVar = lVar.i();
            if (!lVar.j()) {
                if (lVar instanceof C0033i) {
                    return (C0033i) lVar;
                }
                if (lVar instanceof Y) {
                    return null;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String S(Object obj) {
        if (!(obj instanceof V)) {
            return obj instanceof K ? ((K) obj).b() ? "Active" : "New" : obj instanceof C0037m ? "Cancelled" : "Completed";
        }
        V v2 = (V) obj;
        return v2.e() ? "Cancelling" : v2.f() ? "Completing" : "Active";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Throwable] */
    public final Throwable A(Object obj) {
        CancellationException cancellationExceptionD;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        X x2 = (X) ((b0) obj);
        Object objF = x2.F();
        if (objF instanceof V) {
            cancellationExceptionD = ((V) objF).d();
        } else if (objF instanceof C0037m) {
            cancellationExceptionD = ((C0037m) objF).f241a;
        } else {
            if (objF instanceof K) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objF).toString());
            }
            cancellationExceptionD = null;
        }
        CancellationException p2 = cancellationExceptionD instanceof CancellationException ? cancellationExceptionD : null;
        if (p2 == null) {
            p2 = new P("Parent job is ".concat(S(objF)), cancellationExceptionD, x2);
        }
        return p2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v1, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object B(V v2, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Throwable p2 = null;
        C0037m c0037m = obj instanceof C0037m ? (C0037m) obj : null;
        Throwable th = c0037m != null ? c0037m.f241a : null;
        synchronized (v2) {
            v2.e();
            ArrayList<Throwable> arrayListG = v2.g(th);
            if (!arrayListG.isEmpty()) {
                Iterator it = arrayListG.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (!(((Throwable) next) instanceof CancellationException)) {
                        p2 = next;
                        break;
                    }
                }
                p2 = p2;
                if (p2 == null) {
                    p2 = (Throwable) arrayListG.get(0);
                }
            } else if (v2.e()) {
                p2 = new P(x(), null, this);
            }
            if (p2 != null && arrayListG.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListG.size()));
                for (Throwable th2 : arrayListG) {
                    if (th2 != p2 && th2 != p2 && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                        AbstractC0052a.a(p2, th2);
                    }
                }
            }
        }
        if (p2 != null && p2 != th) {
            obj = new C0037m(p2, false);
        }
        if (p2 != null && (w(p2) || G(p2))) {
            z0.i.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            C0037m.f240b.compareAndSet((C0037m) obj, 0, 1);
        }
        P(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f218b;
        Object l2 = obj instanceof K ? new L((K) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, v2, l2) && atomicReferenceFieldUpdater.get(this) == v2) {
        }
        z(v2, obj);
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final CancellationException C() {
        CancellationException cancellationException;
        Object objF = F();
        if (!(objF instanceof V)) {
            if (objF instanceof K) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(objF instanceof C0037m)) {
                return new P(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th = ((C0037m) objF).f241a;
            cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            return cancellationException == null ? new P(x(), th, this) : cancellationException;
        }
        Throwable thD = ((V) objF).d();
        if (thD == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String strConcat = getClass().getSimpleName().concat(" is cancelling");
        cancellationException = thD instanceof CancellationException ? (CancellationException) thD : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        if (strConcat == null) {
            strConcat = x();
        }
        return new P(strConcat, thD, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean D() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Y E(K k2) {
        Y yC = k2.c();
        if (yC != null) {
            return yC;
        }
        if (k2 instanceof D) {
            return new Y();
        }
        if (k2 instanceof T) {
            R((T) k2);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + k2).toString());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object F() {
        while (true) {
            Object obj = f218b.get(this);
            if (!(obj instanceof L0.r)) {
                return obj;
            }
            ((L0.r) obj).a(this);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean G(Throwable th) {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void I(O o2) {
        boolean z2;
        Z z3 = Z.f220b;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f219c;
        if (o2 == null) {
            atomicReferenceFieldUpdater.set(this, z3);
            return;
        }
        X x2 = (X) o2;
        do {
            Object objF = x2.F();
            boolean z4 = objF instanceof D;
            z2 = false;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f218b;
            if (z4) {
                if (!((D) objF).f192b) {
                    D d2 = AbstractC0046w.f260i;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(x2, objF, d2)) {
                        if (atomicReferenceFieldUpdater2.get(x2) != objF) {
                            z2 = -1;
                            break;
                        }
                    }
                    x2.getClass();
                    z2 = true;
                }
            } else if (objF instanceof J) {
                Y y2 = ((J) objF).f199b;
                while (!atomicReferenceFieldUpdater2.compareAndSet(x2, objF, y2)) {
                    if (atomicReferenceFieldUpdater2.get(x2) != objF) {
                        z2 = -1;
                        break;
                    }
                }
                x2.getClass();
                z2 = true;
            }
            if (!z2) {
                break;
            }
        } while (!z2);
        InterfaceC0032h interfaceC0032h = (InterfaceC0032h) AbstractC0046w.f(x2, true, new C0033i(this), 2);
        atomicReferenceFieldUpdater.set(this, interfaceC0032h);
        if (!(F() instanceof K)) {
            interfaceC0032h.d();
            atomicReferenceFieldUpdater.set(this, z3);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00b8 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C J(boolean z2, boolean z3, y0.l lVar) {
        T n2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Throwable thD;
        if (z2) {
            n2 = lVar instanceof Q ? (Q) lVar : null;
            if (n2 == null) {
                n2 = new M(lVar);
            }
        } else {
            n2 = lVar instanceof T ? (T) lVar : null;
            if (n2 == null) {
                n2 = new N(lVar);
            }
        }
        n2.f206e = this;
        while (true) {
            Object objF = F();
            if (objF instanceof D) {
                D d2 = (D) objF;
                if (d2.f192b) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f218b;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, objF, n2)) {
                        if (atomicReferenceFieldUpdater2.get(this) != objF) {
                            break;
                        }
                    }
                    return n2;
                }
                Y y2 = new Y();
                K j2 = d2.f192b ? y2 : new J(y2);
                do {
                    atomicReferenceFieldUpdater = f218b;
                    if (atomicReferenceFieldUpdater.compareAndSet(this, d2, j2)) {
                        break;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == d2);
            } else {
                if (!(objF instanceof K)) {
                    if (z3) {
                        C0037m c0037m = objF instanceof C0037m ? (C0037m) objF : null;
                        lVar.invoke(c0037m != null ? c0037m.f241a : null);
                    }
                    return Z.f220b;
                }
                Y yC = ((K) objF).c();
                if (yC == null) {
                    z0.i.c(objF, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    R((T) objF);
                } else {
                    C c2 = Z.f220b;
                    if (z2 && (objF instanceof V)) {
                        synchronized (objF) {
                            try {
                                thD = ((V) objF).d();
                                if (thD == null || ((lVar instanceof C0033i) && !((V) objF).f())) {
                                    if (r((K) objF, yC, n2)) {
                                        if (thD == null) {
                                            return n2;
                                        }
                                        c2 = n2;
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (thD == null) {
                        }
                    } else {
                        thD = null;
                        if (thD == null) {
                            if (z3) {
                                lVar.invoke(thD);
                            }
                            return c2;
                        }
                        if (r((K) objF, yC, n2)) {
                            return n2;
                        }
                    }
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean K() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object L(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object objT;
        do {
            objT = T(F(), obj);
            if (objT == AbstractC0046w.f255c) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                C0037m c0037m = obj instanceof C0037m ? (C0037m) obj : null;
                throw new IllegalStateException(str, c0037m != null ? c0037m.f241a : null);
            }
        } while (objT == AbstractC0046w.f257e);
        return objT;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String M() {
        return getClass().getSimpleName();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void O(Y y2, Throwable th) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object objH = y2.h();
        z0.i.c(objH, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        C0039o c0039o = null;
        for (L0.l lVarI = (L0.l) objH; !lVarI.equals(y2); lVarI = lVarI.i()) {
            if (lVarI instanceof Q) {
                T t2 = (T) lVarI;
                try {
                    t2.l(th);
                } catch (Throwable th2) {
                    if (c0039o != null) {
                        AbstractC0052a.a(c0039o, th2);
                    } else {
                        c0039o = new C0039o("Exception in completion handler " + t2 + " for " + this, th2);
                    }
                }
            }
        }
        if (c0039o != null) {
            H(c0039o);
        }
        w(th);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void R(T t2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Y y2 = new Y();
        t2.getClass();
        L0.l.f426c.lazySet(y2, t2);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = L0.l.f425b;
        atomicReferenceFieldUpdater2.lazySet(y2, t2);
        loop0: while (true) {
            if (t2.h() == t2) {
                while (!atomicReferenceFieldUpdater2.compareAndSet(t2, t2, y2)) {
                    if (atomicReferenceFieldUpdater2.get(t2) != t2) {
                        break;
                    }
                }
                y2.g(t2);
                break loop0;
            }
            break;
        }
        L0.l lVarI = t2.i();
        do {
            atomicReferenceFieldUpdater = f218b;
            if (atomicReferenceFieldUpdater.compareAndSet(this, t2, lVarI)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == t2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object T(Object obj, Object obj2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        if (!(obj instanceof K)) {
            return AbstractC0046w.f255c;
        }
        if (((obj instanceof D) || (obj instanceof T)) && !(obj instanceof C0033i) && !(obj2 instanceof C0037m)) {
            K k2 = (K) obj;
            Object l2 = obj2 instanceof K ? new L((K) obj2) : obj2;
            do {
                atomicReferenceFieldUpdater = f218b;
                if (atomicReferenceFieldUpdater.compareAndSet(this, k2, l2)) {
                    P(obj2);
                    z(k2, obj2);
                    return obj2;
                }
            } while (atomicReferenceFieldUpdater.get(this) == k2);
            return AbstractC0046w.f257e;
        }
        K k3 = (K) obj;
        Y yE = E(k3);
        if (yE == null) {
            return AbstractC0046w.f257e;
        }
        C0033i c0033iN = null;
        V v2 = k3 instanceof V ? (V) k3 : null;
        if (v2 == null) {
            v2 = new V(yE, null);
        }
        synchronized (v2) {
            if (v2.f()) {
                return AbstractC0046w.f255c;
            }
            V.f210c.set(v2, 1);
            if (v2 != k3) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f218b;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, k3, v2)) {
                    if (atomicReferenceFieldUpdater2.get(this) != k3) {
                        return AbstractC0046w.f257e;
                    }
                }
            }
            boolean zE = v2.e();
            C0037m c0037m = obj2 instanceof C0037m ? (C0037m) obj2 : null;
            if (c0037m != null) {
                v2.a(c0037m.f241a);
            }
            Throwable thD = v2.d();
            if (!(!zE)) {
                thD = null;
            }
            if (thD != null) {
                O(yE, thD);
            }
            C0033i c0033i = k3 instanceof C0033i ? (C0033i) k3 : null;
            if (c0033i == null) {
                Y yC = k3.c();
                if (yC != null) {
                    c0033iN = N(yC);
                }
            } else {
                c0033iN = c0033i;
            }
            return (c0033iN == null || !U(v2, c0033iN, obj2)) ? B(v2, obj2) : AbstractC0046w.f256d;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean U(V v2, C0033i c0033i, Object obj) {
        while (AbstractC0046w.f(c0033i.f233f, false, new U(this, v2, c0033i, obj), 1) == Z.f220b) {
            c0033i = N(c0033i);
            if (c0033i == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.O
    public void a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new P(x(), null, this);
        }
        v(cancellationException);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.O
    public boolean b() {
        Object objF = F();
        return (objF instanceof K) && ((K) objF).b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // q0.i
    public final q0.i g(q0.h hVar) {
        return androidx.work.C.w(this, hVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // q0.g
    public final q0.h getKey() {
        return C0043t.f252c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // q0.i
    public final q0.g i(q0.h hVar) {
        return androidx.work.C.q(this, hVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // q0.i
    public final Object k(Object obj, y0.p pVar) {
        return pVar.a(obj, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // q0.i
    public final q0.i m(q0.i iVar) {
        return androidx.work.C.x(this, iVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:6:0x0013 */
    public final boolean r(K k2, Y y2, T t2) {
        char c2;
        W w2 = new W(t2, this, k2);
        do {
            L0.l lVarF = y2.f();
            if (lVarF == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = L0.l.f426c;
                Object obj = atomicReferenceFieldUpdater.get(y2);
                while (true) {
                    lVarF = (L0.l) obj;
                    if (!lVarF.j()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(lVarF);
                }
            }
            L0.l.f426c.lazySet(t2, lVarF);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = L0.l.f425b;
            atomicReferenceFieldUpdater2.lazySet(t2, y2);
            w2.f215c = y2;
            while (true) {
                if (atomicReferenceFieldUpdater2.compareAndSet(lVarF, y2, w2)) {
                    c2 = w2.a(lVarF) == null ? (char) 1 : (char) 2;
                } else if (atomicReferenceFieldUpdater2.get(lVarF) != y2) {
                    c2 = 0;
                    break;
                }
            }
            if (c2 == 1) {
                return true;
            }
        } while (c2 != 2);
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void t(Object obj) {
        s(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(M() + '{' + S(F()) + '}');
        sb.append('@');
        sb.append(AbstractC0046w.c(this));
        return sb.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean u(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        L0.x xVar;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object objT = AbstractC0046w.f255c;
        if (this instanceof S) {
            do {
                Object objF = F();
                if (!(objF instanceof K) || ((objF instanceof V) && ((V) objF).f())) {
                    objT = AbstractC0046w.f255c;
                    break;
                }
                objT = T(objF, new C0037m(A(obj), false));
            } while (objT == AbstractC0046w.f257e);
            if (objT == AbstractC0046w.f256d) {
                return true;
            }
        }
        if (objT == AbstractC0046w.f255c) {
            Throwable thA = null;
            loop1: while (true) {
                Object objF2 = F();
                if (!(objF2 instanceof V)) {
                    if (!(objF2 instanceof K)) {
                        xVar = AbstractC0046w.f258f;
                        break;
                    }
                    if (thA == null) {
                        thA = A(obj);
                    }
                    K k2 = (K) objF2;
                    if (k2.b()) {
                        Y yE = E(k2);
                        if (yE == null) {
                            continue;
                        } else {
                            V v2 = new V(yE, thA);
                            do {
                                atomicReferenceFieldUpdater = f218b;
                                if (atomicReferenceFieldUpdater.compareAndSet(this, k2, v2)) {
                                    O(yE, thA);
                                    xVar = AbstractC0046w.f255c;
                                    break loop1;
                                }
                            } while (atomicReferenceFieldUpdater.get(this) == k2);
                        }
                    } else {
                        Object objT2 = T(objF2, new C0037m(thA, false));
                        if (objT2 == AbstractC0046w.f255c) {
                            throw new IllegalStateException(("Cannot happen in " + objF2).toString());
                        }
                        if (objT2 != AbstractC0046w.f257e) {
                            objT = objT2;
                            break;
                        }
                    }
                } else {
                    synchronized (objF2) {
                        try {
                            V v3 = (V) objF2;
                            v3.getClass();
                            if (V.f212e.get(v3) == AbstractC0046w.f259g) {
                                xVar = AbstractC0046w.f258f;
                            } else {
                                boolean zE = ((V) objF2).e();
                                if (thA == null) {
                                    thA = A(obj);
                                }
                                ((V) objF2).a(thA);
                                Throwable thD = zE ^ true ? ((V) objF2).d() : null;
                                if (thD != null) {
                                    O(((V) objF2).f213b, thD);
                                }
                                xVar = AbstractC0046w.f255c;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
            objT = xVar;
        }
        if (objT == AbstractC0046w.f255c || objT == AbstractC0046w.f256d) {
            return true;
        }
        if (objT == AbstractC0046w.f258f) {
            return false;
        }
        s(objT);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void v(CancellationException cancellationException) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        u(cancellationException);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean w(Throwable th) {
        if (K()) {
            return true;
        }
        boolean z2 = th instanceof CancellationException;
        InterfaceC0032h interfaceC0032h = (InterfaceC0032h) f219c.get(this);
        return (interfaceC0032h == null || interfaceC0032h == Z.f220b) ? z2 : interfaceC0032h.e(th) || z2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String x() {
        return "Job was cancelled";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean y(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return u(th) && D();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void z(K k2, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f219c;
        InterfaceC0032h interfaceC0032h = (InterfaceC0032h) atomicReferenceFieldUpdater.get(this);
        if (interfaceC0032h != null) {
            interfaceC0032h.d();
            atomicReferenceFieldUpdater.set(this, Z.f220b);
        }
        C0039o c0039o = null;
        C0037m c0037m = obj instanceof C0037m ? (C0037m) obj : null;
        Throwable th = c0037m != null ? c0037m.f241a : null;
        if (k2 instanceof T) {
            try {
                ((T) k2).l(th);
                return;
            } catch (Throwable th2) {
                H(new C0039o("Exception in completion handler " + k2 + " for " + this, th2));
                return;
            }
        }
        Y yC = k2.c();
        if (yC != null) {
            Object objH = yC.h();
            z0.i.c(objH, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            for (L0.l lVarI = (L0.l) objH; !lVarI.equals(yC); lVarI = lVarI.i()) {
                if (lVarI instanceof T) {
                    T t2 = (T) lVarI;
                    try {
                        t2.l(th);
                    } catch (Throwable th3) {
                        if (c0039o != null) {
                            AbstractC0052a.a(c0039o, th3);
                        } else {
                            c0039o = new C0039o("Exception in completion handler " + t2 + " for " + this, th3);
                        }
                    }
                }
            }
            if (c0039o != null) {
                H(c0039o);
            }
        }
    }

    public void Q() {
    }

    public void H(C0039o c0039o) {
        throw c0039o;
    }

    public void P(Object obj) {
    }

    public void s(Object obj) {
    }
}
