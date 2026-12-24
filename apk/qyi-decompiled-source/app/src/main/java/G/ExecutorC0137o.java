package g;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* renamed from: g.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ExecutorC0137o implements Executor {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1842b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayDeque f1843c;

    /* renamed from: d, reason: collision with root package name */
    public final Executor f1844d;

    /* renamed from: e, reason: collision with root package name */
    public Runnable f1845e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f1846f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ExecutorC0137o(ExecutorService executorService) {
        this.f1842b = 1;
        this.f1844d = executorService;
        this.f1843c = new ArrayDeque();
        this.f1846f = new Object();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        switch (this.f1842b) {
            case 0:
                synchronized (this.f1846f) {
                    try {
                        Runnable runnable = (Runnable) this.f1843c.poll();
                        this.f1845e = runnable;
                        if (runnable != null) {
                            this.f1844d.execute(runnable);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            default:
                Runnable runnable2 = (Runnable) this.f1843c.poll();
                this.f1845e = runnable2;
                if (runnable2 != null) {
                    this.f1844d.execute(runnable2);
                    return;
                }
                return;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f1842b) {
            case 0:
                synchronized (this.f1846f) {
                    try {
                        this.f1843c.add(new M.g(this, 4, runnable));
                        if (this.f1845e == null) {
                            a();
                        }
                    } finally {
                    }
                }
                return;
            default:
                synchronized (this.f1846f) {
                    try {
                        this.f1843c.add(new L0.i(this, 6, runnable));
                        if (this.f1845e == null) {
                            a();
                        }
                    } finally {
                    }
                }
                return;
        }
    }

    public ExecutorC0137o(p pVar) {
        this.f1842b = 0;
        this.f1846f = new Object();
        this.f1843c = new ArrayDeque();
        this.f1844d = pVar;
    }
}
