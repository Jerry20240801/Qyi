package N0;

import G0.AbstractC0042s;
import G0.H;
import L0.AbstractC0050a;
import L0.y;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class c extends H implements Executor {

    /* renamed from: d, reason: collision with root package name */
    public static final c f581d = new c();

    /* renamed from: e, reason: collision with root package name */
    public static final AbstractC0042s f582e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        AbstractC0042s jVar = l.f597d;
        int i2 = y.f448a;
        if (64 >= i2) {
            i2 = 64;
        }
        int iK = AbstractC0050a.k("kotlinx.coroutines.io.parallelism", i2, 0, 0, 12);
        jVar.getClass();
        if (iK < 1) {
            throw new IllegalArgumentException(("Expected positive parallelism level, but got " + iK).toString());
        }
        if (iK < k.f593d) {
            if (iK < 1) {
                throw new IllegalArgumentException(("Expected positive parallelism level, but got " + iK).toString());
            }
            jVar = new L0.j(jVar, iK);
        }
        f582e = jVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO".toString());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        l(q0.j.f2793b, runnable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.AbstractC0042s
    public final void l(q0.i iVar, Runnable runnable) {
        f582e.l(iVar, runnable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.AbstractC0042s
    public final void n(q0.i iVar, Runnable runnable) {
        f582e.n(iVar, runnable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.AbstractC0042s
    public final String toString() {
        return "Dispatchers.IO";
    }
}
