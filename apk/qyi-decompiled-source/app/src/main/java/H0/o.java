package h0;

import java.util.Set;

/* loaded from: classes.dex */
public final class o implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final Y.h f1967b;

    /* renamed from: c, reason: collision with root package name */
    public final Y.n f1968c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f1969d;

    /* renamed from: e, reason: collision with root package name */
    public final int f1970e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public o(Y.h hVar, Y.n nVar, boolean z2, int i2) {
        z0.i.e(hVar, "processor");
        z0.i.e(nVar, "token");
        this.f1967b = hVar;
        this.f1968c = nVar;
        this.f1969d = z2;
        this.f1970e = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        boolean zD;
        Y.v vVarB;
        if (this.f1969d) {
            Y.h hVar = this.f1967b;
            Y.n nVar = this.f1968c;
            int i2 = this.f1970e;
            hVar.getClass();
            String str = nVar.f736a.f1890a;
            synchronized (hVar.f724k) {
                vVarB = hVar.b(str);
            }
            zD = Y.h.d(str, vVarB, i2);
        } else {
            Y.h hVar2 = this.f1967b;
            Y.n nVar2 = this.f1968c;
            int i3 = this.f1970e;
            hVar2.getClass();
            String str2 = nVar2.f736a.f1890a;
            synchronized (hVar2.f724k) {
                try {
                    if (hVar2.f720f.get(str2) != null) {
                        androidx.work.s.d().a(Y.h.f714l, "Ignored stopWork. WorkerWrapper " + str2 + " is in foreground");
                    } else {
                        Set set = (Set) hVar2.h.get(str2);
                        if (set != null && set.contains(nVar2)) {
                            zD = Y.h.d(str2, hVar2.b(str2), i3);
                        }
                    }
                    zD = false;
                } finally {
                }
            }
        }
        androidx.work.s.d().a(androidx.work.s.f("StopWorkRunnable"), "StopWorkRunnable for " + this.f1968c.f736a.f1890a + "; Processor.stopWork = " + zD);
    }
}
