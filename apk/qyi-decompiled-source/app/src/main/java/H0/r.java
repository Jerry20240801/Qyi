package h0;

import android.content.Context;
import android.os.Build;
import g0.C0151n;
import g0.C0153p;
import i0.C0181k;
import j0.ExecutorC0189b;
import j0.InterfaceC0188a;

/* loaded from: classes.dex */
public final class r implements Runnable {
    public static final String h = androidx.work.s.f("WorkForegroundRunnable");

    /* renamed from: b, reason: collision with root package name */
    public final C0181k f1974b = new C0181k();

    /* renamed from: c, reason: collision with root package name */
    public final Context f1975c;

    /* renamed from: d, reason: collision with root package name */
    public final C0153p f1976d;

    /* renamed from: e, reason: collision with root package name */
    public final androidx.work.r f1977e;

    /* renamed from: f, reason: collision with root package name */
    public final androidx.work.j f1978f;

    /* renamed from: g, reason: collision with root package name */
    public final InterfaceC0188a f1979g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public r(Context context, C0153p c0153p, androidx.work.r rVar, t tVar, InterfaceC0188a interfaceC0188a) {
        this.f1975c = context;
        this.f1976d = c0153p;
        this.f1977e = rVar;
        this.f1978f = tVar;
        this.f1979g = interfaceC0188a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        if (!this.f1976d.f1920q || Build.VERSION.SDK_INT >= 31) {
            this.f1974b.j(null);
            return;
        }
        C0181k c0181k = new C0181k();
        C0151n c0151n = (C0151n) this.f1979g;
        ((ExecutorC0189b) c0151n.f1901d).execute(new M.g(this, 5, c0181k));
        c0181k.a(new L0.i(this, 7, c0181k), (ExecutorC0189b) c0151n.f1901d);
    }
}
