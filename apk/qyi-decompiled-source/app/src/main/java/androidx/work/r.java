package androidx.work;

import android.content.Context;
import android.net.Network;
import android.net.Uri;
import i0.C0181k;
import j0.InterfaceC0188a;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import l0.InterfaceFutureC0250a;

/* loaded from: classes.dex */
public abstract class r {
    private Context mAppContext;
    private volatile int mStopReason = -256;
    private boolean mUsed;
    private WorkerParameters mWorkerParams;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public r(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context is null");
        }
        if (workerParameters == null) {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        this.mAppContext = context;
        this.mWorkerParams = workerParameters;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Context getApplicationContext() {
        return this.mAppContext;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Executor getBackgroundExecutor() {
        return this.mWorkerParams.f1444f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public InterfaceFutureC0250a getForegroundInfoAsync() {
        C0181k c0181k = new C0181k();
        c0181k.k(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for `getForegroundInfoAsync()`"));
        return c0181k;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final UUID getId() {
        return this.mWorkerParams.f1439a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final h getInputData() {
        return this.mWorkerParams.f1440b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Network getNetwork() {
        return (Network) this.mWorkerParams.f1442d.f129e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int getRunAttemptCount() {
        return this.mWorkerParams.f1443e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int getStopReason() {
        return this.mStopReason;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Set<String> getTags() {
        return this.mWorkerParams.f1441c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public InterfaceC0188a getTaskExecutor() {
        return this.mWorkerParams.f1445g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final List<String> getTriggeredContentAuthorities() {
        return (List) this.mWorkerParams.f1442d.f127c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final List<Uri> getTriggeredContentUris() {
        return (List) this.mWorkerParams.f1442d.f128d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public G getWorkerFactory() {
        return this.mWorkerParams.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean isStopped() {
        return this.mStopReason != -256;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean isUsed() {
        return this.mUsed;
    }

    public void onStopped() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final InterfaceFutureC0250a setForegroundAsync(i iVar) {
        j jVar = this.mWorkerParams.f1447j;
        Context applicationContext = getApplicationContext();
        UUID id = getId();
        h0.t tVar = (h0.t) jVar;
        tVar.getClass();
        C0181k c0181k = new C0181k();
        tVar.f1985a.a(new h0.s(tVar, c0181k, id, iVar, applicationContext));
        return c0181k;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public InterfaceFutureC0250a setProgressAsync(h hVar) {
        B b2 = this.mWorkerParams.f1446i;
        getApplicationContext();
        UUID id = getId();
        h0.v vVar = (h0.v) b2;
        vVar.getClass();
        C0181k c0181k = new C0181k();
        vVar.f1995b.a(new h0.u(vVar, id, hVar, c0181k, 0));
        return c0181k;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setUsed() {
        this.mUsed = true;
    }

    public abstract InterfaceFutureC0250a startWork();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void stop(int i2) {
        this.mStopReason = i2;
        onStopped();
    }
}
