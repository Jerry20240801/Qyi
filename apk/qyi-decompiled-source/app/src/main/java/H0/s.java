package h0;

import android.content.Context;
import androidx.work.C;
import f0.C0116c;
import g0.C0153p;
import i0.C0171a;
import i0.C0181k;
import java.util.UUID;

/* loaded from: classes.dex */
public final class s implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0181k f1980b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ UUID f1981c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.work.i f1982d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f1983e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t f1984f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public s(t tVar, C0181k c0181k, UUID uuid, androidx.work.i iVar, Context context) {
        this.f1984f = tVar;
        this.f1980b = c0181k;
        this.f1981c = uuid;
        this.f1982d = iVar;
        this.f1983e = context;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (!(this.f1980b.f2091a instanceof C0171a)) {
                String string = this.f1981c.toString();
                C0153p c0153pI = this.f1984f.f1987c.i(string);
                if (c0153pI == null || I0.a.a(c0153pI.f1906b)) {
                    throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                }
                ((Y.h) this.f1984f.f1986b).h(string, this.f1982d);
                this.f1983e.startService(C0116c.b(this.f1983e, C.p(c0153pI), this.f1982d));
            }
            this.f1980b.j(null);
        } catch (Throwable th) {
            this.f1980b.k(th);
        }
    }
}
