package Z;

import A.C0003d;
import M.g;
import Y.n;
import android.os.Handler;
import g0.C0156s;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import z0.i;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final C0003d f808a;

    /* renamed from: b, reason: collision with root package name */
    public final C0156s f809b;

    /* renamed from: c, reason: collision with root package name */
    public final long f810c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f811d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f812e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public d(C0003d c0003d, C0156s c0156s) {
        i.e(c0003d, "runnableScheduler");
        long millis = TimeUnit.MINUTES.toMillis(90L);
        this.f808a = c0003d;
        this.f809b = c0156s;
        this.f810c = millis;
        this.f811d = new Object();
        this.f812e = new LinkedHashMap();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(n nVar) {
        Runnable runnable;
        i.e(nVar, "token");
        synchronized (this.f811d) {
            runnable = (Runnable) this.f812e.remove(nVar);
        }
        if (runnable != null) {
            ((Handler) this.f808a.f35b).removeCallbacks(runnable);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(n nVar) {
        g gVar = new g(this, 2, nVar);
        synchronized (this.f811d) {
        }
        C0003d c0003d = this.f808a;
        ((Handler) c0003d.f35b).postDelayed(gVar, this.f810c);
    }
}
