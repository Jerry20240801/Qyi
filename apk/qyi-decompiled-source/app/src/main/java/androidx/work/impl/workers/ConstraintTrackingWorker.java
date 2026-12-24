package androidx.work.impl.workers;

import android.content.Context;
import android.os.Build;
import androidx.activity.b;
import androidx.work.WorkerParameters;
import androidx.work.r;
import androidx.work.s;
import c0.AbstractC0097c;
import c0.C0096b;
import c0.e;
import g0.C0153p;
import i0.C0181k;
import k0.AbstractC0245a;
import l0.InterfaceFutureC0250a;
import z0.i;

/* loaded from: classes.dex */
public final class ConstraintTrackingWorker extends r implements e {

    /* renamed from: a, reason: collision with root package name */
    public final WorkerParameters f1514a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f1515b;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f1516c;

    /* renamed from: d, reason: collision with root package name */
    public final C0181k f1517d;

    /* renamed from: e, reason: collision with root package name */
    public r f1518e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstraintTrackingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        i.e(context, "appContext");
        i.e(workerParameters, "workerParameters");
        this.f1514a = workerParameters;
        this.f1515b = new Object();
        this.f1517d = new C0181k();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // c0.e
    public final void a(C0153p c0153p, AbstractC0097c abstractC0097c) {
        i.e(c0153p, "workSpec");
        i.e(abstractC0097c, "state");
        s.d().a(AbstractC0245a.f2593a, "Constraints changed for " + c0153p);
        if (abstractC0097c instanceof C0096b) {
            synchronized (this.f1515b) {
                this.f1516c = true;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.work.r
    public final void onStopped() {
        super.onStopped();
        r rVar = this.f1518e;
        if (rVar == null || rVar.isStopped()) {
            return;
        }
        rVar.stop(Build.VERSION.SDK_INT >= 31 ? getStopReason() : 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.work.r
    public final InterfaceFutureC0250a startWork() {
        getBackgroundExecutor().execute(new b(6, this));
        C0181k c0181k = this.f1517d;
        i.d(c0181k, "future");
        return c0181k;
    }
}
