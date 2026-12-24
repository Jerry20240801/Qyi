package androidx.work;

import android.content.Context;
import i0.C0181k;
import l0.InterfaceFutureC0250a;

/* loaded from: classes.dex */
public abstract class Worker extends r {
    C0181k mFuture;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    public abstract q doWork();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public i getForegroundInfo() {
        throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for \n `getForegroundInfo()`");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.work.r
    public InterfaceFutureC0250a getForegroundInfoAsync() {
        C0181k c0181k = new C0181k();
        getBackgroundExecutor().execute(new L0.i(this, 4, c0181k));
        return c0181k;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.work.r
    public final InterfaceFutureC0250a startWork() {
        this.mFuture = new C0181k();
        getBackgroundExecutor().execute(new E(this));
        return this.mFuture;
    }
}
