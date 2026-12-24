package L0;

import G0.AbstractC0042s;
import G0.AbstractC0048y;
import G0.InterfaceC0049z;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes.dex */
public final class j extends AbstractC0042s implements InterfaceC0049z {
    public static final AtomicIntegerFieldUpdater h = AtomicIntegerFieldUpdater.newUpdater(j.class, "runningWorkers");

    /* renamed from: d, reason: collision with root package name */
    public final AbstractC0042s f421d;

    /* renamed from: e, reason: collision with root package name */
    public final int f422e;

    /* renamed from: f, reason: collision with root package name */
    public final m f423f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f424g;
    private volatile int runningWorkers;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: G0.s */
    /* JADX WARN: Multi-variable type inference failed */
    public j(AbstractC0042s abstractC0042s, int i2) {
        this.f421d = abstractC0042s;
        this.f422e = i2;
        if ((abstractC0042s instanceof InterfaceC0049z ? (InterfaceC0049z) abstractC0042s : null) == null) {
            int i3 = AbstractC0048y.f263a;
        }
        this.f423f = new m();
        this.f424g = new Object();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.AbstractC0042s
    public final void l(q0.i iVar, Runnable runnable) {
        Runnable runnableP;
        this.f423f.a(runnable);
        if (h.get(this) >= this.f422e || !q() || (runnableP = p()) == null) {
            return;
        }
        this.f421d.l(this, new i(this, 0, runnableP));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.AbstractC0042s
    public final void n(q0.i iVar, Runnable runnable) {
        Runnable runnableP;
        this.f423f.a(runnable);
        if (h.get(this) >= this.f422e || !q() || (runnableP = p()) == null) {
            return;
        }
        this.f421d.n(this, new i(this, 0, runnableP));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Runnable p() {
        while (true) {
            Runnable runnable = (Runnable) this.f423f.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f424g) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = h;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f423f.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean q() {
        synchronized (this.f424g) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = h;
            if (atomicIntegerFieldUpdater.get(this) >= this.f422e) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }
}
