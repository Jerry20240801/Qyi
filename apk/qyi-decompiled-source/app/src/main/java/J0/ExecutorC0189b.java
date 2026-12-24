package j0;

import android.os.Handler;
import g0.C0151n;
import java.util.concurrent.Executor;

/* renamed from: j0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ExecutorC0189b implements Executor {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0151n f2259b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ExecutorC0189b(C0151n c0151n) {
        this.f2259b = c0151n;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        ((Handler) this.f2259b.f1900c).post(runnable);
    }
}
