package h0;

import g0.C0147j;

/* loaded from: classes.dex */
public final class x implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final y f1996b;

    /* renamed from: c, reason: collision with root package name */
    public final C0147j f1997c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public x(y yVar, C0147j c0147j) {
        this.f1996b = yVar;
        this.f1997c = c0147j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f1996b.f2002d) {
            try {
                if (((x) this.f1996b.f2000b.remove(this.f1997c)) != null) {
                    w wVar = (w) this.f1996b.f2001c.remove(this.f1997c);
                    if (wVar != null) {
                        C0147j c0147j = this.f1997c;
                        a0.h hVar = (a0.h) wVar;
                        androidx.work.s.d().a(a0.h.f843o, "Exceeded time limits on execution for " + c0147j);
                        hVar.h.execute(new a0.g(hVar, 0));
                    }
                } else {
                    androidx.work.s.d().a("WrkTimerRunnable", "Timer with " + this.f1997c + " is already marked as complete.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
