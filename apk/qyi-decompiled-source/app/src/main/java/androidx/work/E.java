package androidx.work;

/* loaded from: classes.dex */
public final class E implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Worker f1436b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public E(Worker worker) {
        this.f1436b = worker;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        Worker worker = this.f1436b;
        try {
            worker.mFuture.j(worker.doWork());
        } catch (Throwable th) {
            worker.mFuture.k(th);
        }
    }
}
