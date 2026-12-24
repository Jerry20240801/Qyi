package androidx.work;

import G0.S;
import i0.C0171a;
import i0.C0181k;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import l0.InterfaceFutureC0250a;

/* loaded from: classes.dex */
public final class m implements InterfaceFutureC0250a {

    /* renamed from: a, reason: collision with root package name */
    public final C0181k f1520a = new C0181k();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public m(S s2) {
        s2.J(false, true, new F0.k(2, this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // l0.InterfaceFutureC0250a
    public final void a(Runnable runnable, Executor executor) {
        this.f1520a.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z2) {
        return this.f1520a.cancel(z2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f1520a.get();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f1520a.f2091a instanceof C0171a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f1520a.isDone();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.util.concurrent.Future
    public final Object get(long j2, TimeUnit timeUnit) {
        return this.f1520a.get(j2, timeUnit);
    }
}
