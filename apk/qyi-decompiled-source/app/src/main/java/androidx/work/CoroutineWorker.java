package androidx.work;

import G0.AbstractC0046w;
import G0.S;
import a.AbstractC0052a;
import android.content.Context;
import g.ExecutorC0137o;
import g0.C0151n;
import i0.C0181k;
import l0.InterfaceFutureC0250a;

/* loaded from: classes.dex */
public abstract class CoroutineWorker extends r {

    /* renamed from: a, reason: collision with root package name */
    public final S f1430a;

    /* renamed from: b, reason: collision with root package name */
    public final C0181k f1431b;

    /* renamed from: c, reason: collision with root package name */
    public final N0.d f1432c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        z0.i.e(context, "appContext");
        z0.i.e(workerParameters, "params");
        this.f1430a = AbstractC0046w.b();
        C0181k c0181k = new C0181k();
        this.f1431b = c0181k;
        c0181k.a(new androidx.activity.b(5, this), (ExecutorC0137o) ((C0151n) getTaskExecutor()).f1898a);
        this.f1432c = G0.B.f190a;
    }

    public abstract Object b();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.work.r
    public final InterfaceFutureC0250a getForegroundInfoAsync() {
        S sB = AbstractC0046w.b();
        N0.d dVar = this.f1432c;
        dVar.getClass();
        L0.e eVarA = AbstractC0046w.a(AbstractC0052a.v(dVar, sB));
        m mVar = new m(sB);
        AbstractC0046w.h(eVarA, new C0087e(mVar, this, null));
        return mVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.work.r
    public final void onStopped() {
        super.onStopped();
        this.f1431b.cancel(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.work.r
    public final InterfaceFutureC0250a startWork() {
        N0.d dVar = this.f1432c;
        dVar.getClass();
        AbstractC0046w.h(AbstractC0046w.a(C.x(dVar, this.f1430a)), new C0088f(this, null));
        return this.f1431b;
    }
}
