package androidx.activity;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes.dex */
public final class j implements i, ViewTreeObserver.OnDrawListener, Runnable {

    /* renamed from: c, reason: collision with root package name */
    public Runnable f891c;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f893e;

    /* renamed from: b, reason: collision with root package name */
    public final long f890b = SystemClock.uptimeMillis() + 10000;

    /* renamed from: d, reason: collision with root package name */
    public boolean f892d = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public j(androidx.fragment.app.i iVar) {
        this.f893e = iVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f891c = runnable;
        View decorView = this.f893e.getWindow().getDecorView();
        if (!this.f892d) {
            decorView.postOnAnimation(new b(1, this));
        } else if (Looper.myLooper() == Looper.getMainLooper()) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z2;
        Runnable runnable = this.f891c;
        if (runnable == null) {
            if (SystemClock.uptimeMillis() > this.f890b) {
                this.f892d = false;
                this.f893e.getWindow().getDecorView().post(this);
                return;
            }
            return;
        }
        runnable.run();
        this.f891c = null;
        l lVar = this.f893e.mFullyDrawnReporter;
        synchronized (lVar.f894a) {
            z2 = lVar.f895b;
        }
        if (z2) {
            this.f892d = false;
            this.f893e.getWindow().getDecorView().post(this);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.f893e.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
