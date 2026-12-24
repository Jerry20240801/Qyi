package G0;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import n0.C0272d;

/* loaded from: classes.dex */
public abstract class F extends G implements InterfaceC0049z {

    /* renamed from: g, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f193g = AtomicReferenceFieldUpdater.newUpdater(F.class, Object.class, "_queue");
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(F.class, Object.class, "_delayed");

    /* renamed from: i, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f194i = AtomicIntegerFieldUpdater.newUpdater(F.class, "_isCompleted");
    private volatile Object _delayed;
    private volatile int _isCompleted = 0;
    private volatile Object _queue;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.AbstractC0042s
    public final void l(q0.i iVar, Runnable runnable) {
        w(runnable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.G
    public void v() {
        e0.f228a.set(null);
        f194i.set(this, 1);
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f193g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            L0.x xVar = AbstractC0046w.f254b;
            if (obj != null) {
                if (!(obj instanceof L0.o)) {
                    if (obj != xVar) {
                        L0.o oVar = new L0.o(8, true);
                        oVar.a((Runnable) obj);
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, oVar)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj) {
                                break;
                            }
                        }
                        break loop0;
                    }
                    break;
                }
                ((L0.o) obj).b();
                break;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, xVar)) {
                if (atomicReferenceFieldUpdater.get(this) != null) {
                    break;
                }
            }
            break loop0;
        }
        while (y() <= 0) {
        }
        System.nanoTime();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x004a, code lost:
    
        G0.RunnableC0047x.f261j.w(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void w(Runnable runnable) {
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f193g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (f194i.get(this) != 0) {
                break;
            }
            if (obj != null) {
                if (!(obj instanceof L0.o)) {
                    if (obj != AbstractC0046w.f254b) {
                        L0.o oVar = new L0.o(8, true);
                        oVar.a((Runnable) obj);
                        oVar.a(runnable);
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, oVar)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj) {
                                break;
                            }
                        }
                        break loop0;
                    }
                    break;
                }
                L0.o oVar2 = (L0.o) obj;
                int iA = oVar2.a(runnable);
                if (iA == 0) {
                    break;
                }
                if (iA == 1) {
                    L0.o oVarC = oVar2.c();
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, oVarC) && atomicReferenceFieldUpdater.get(this) == obj) {
                    }
                } else if (iA == 2) {
                    break;
                }
            } else {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                        break;
                    }
                }
                break loop0;
            }
        }
        Thread threadR = r();
        if (Thread.currentThread() != threadR) {
            LockSupport.unpark(threadR);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean x() {
        C0272d c0272d = this.f197f;
        if (!(c0272d != null ? c0272d.isEmpty() : true)) {
            return false;
        }
        Object obj = f193g.get(this);
        if (obj == null) {
            return true;
        }
        if (obj instanceof L0.o) {
            long j2 = L0.o.f431f.get((L0.o) obj);
            if (((int) (1073741823 & j2)) == ((int) ((j2 & 1152921503533105152L) >> 30))) {
                return true;
            }
        } else if (obj == AbstractC0046w.f254b) {
            return true;
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long y() {
        Runnable runnable;
        if (u()) {
            return 0L;
        }
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f193g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            runnable = null;
            if (obj == null) {
                break;
            }
            if (!(obj instanceof L0.o)) {
                if (obj != AbstractC0046w.f254b) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    runnable = (Runnable) obj;
                    break loop0;
                }
                break;
            }
            L0.o oVar = (L0.o) obj;
            Object objD = oVar.d();
            if (objD != L0.o.f432g) {
                runnable = (Runnable) objD;
                break;
            }
            L0.o oVarC = oVar.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, oVarC) && atomicReferenceFieldUpdater.get(this) == obj) {
            }
        }
        if (runnable != null) {
            runnable.run();
            return 0L;
        }
        C0272d c0272d = this.f197f;
        if (((c0272d == null || c0272d.isEmpty()) ? Long.MAX_VALUE : 0L) == 0) {
            return 0L;
        }
        Object obj2 = f193g.get(this);
        if (obj2 == null) {
        } else if (obj2 instanceof L0.o) {
            long j2 = L0.o.f431f.get((L0.o) obj2);
            if (((int) (1073741823 & j2)) != ((int) ((j2 & 1152921503533105152L) >> 30))) {
                return 0L;
            }
        } else if (obj2 != AbstractC0046w.f254b) {
            return 0L;
        }
        return Long.MAX_VALUE;
    }
}
