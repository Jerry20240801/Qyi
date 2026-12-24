package M;

import Y.v;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.profileinstaller.ProfileInstallerInitializer;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import e0.AbstractC0111f;
import g.ExecutorC0137o;
import h0.r;
import i0.C0171a;
import i0.C0181k;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import k.V;
import k0.AbstractC0245a;
import l0.InterfaceFutureC0250a;

/* loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f481b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f482c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f483d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ g(Object obj, int i2, Object obj2) {
        this.f481b = i2;
        this.f482c = obj;
        this.f483d = obj2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f481b) {
            case 0:
                ((ProfileInstallerInitializer) this.f482c).getClass();
                (Build.VERSION.SDK_INT >= 28 ? k.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new h((Context) this.f483d, 0), new Random().nextInt(Math.max(1000, 1)) + 5000);
                return;
            case 1:
                v vVar = (v) this.f482c;
                InterfaceFutureC0250a interfaceFutureC0250a = (InterfaceFutureC0250a) this.f483d;
                if (vVar.f785r.f2091a instanceof C0171a) {
                    interfaceFutureC0250a.cancel(true);
                    return;
                }
                return;
            case 2:
                Z.d dVar = (Z.d) this.f482c;
                z0.i.e(dVar, "this$0");
                Y.n nVar = (Y.n) this.f483d;
                z0.i.e(nVar, "$token");
                dVar.f809b.c(nVar, 3);
                return;
            case 3:
                List list = (List) this.f482c;
                z0.i.e(list, "$listenersList");
                AbstractC0111f abstractC0111f = (AbstractC0111f) this.f483d;
                z0.i.e(abstractC0111f, "this$0");
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((d0.c) it.next()).a(abstractC0111f.f1626e);
                }
                return;
            case 4:
                Runnable runnable = (Runnable) this.f483d;
                ExecutorC0137o executorC0137o = (ExecutorC0137o) this.f482c;
                executorC0137o.getClass();
                try {
                    runnable.run();
                    return;
                } finally {
                    executorC0137o.a();
                }
            case 5:
                r rVar = (r) this.f482c;
                C0181k c0181k = (C0181k) this.f483d;
                if (rVar.f1974b.f2091a instanceof C0171a) {
                    c0181k.cancel(true);
                    return;
                } else {
                    c0181k.l(rVar.f1977e.getForegroundInfoAsync());
                    return;
                }
            case 6:
                ConstraintTrackingWorker constraintTrackingWorker = (ConstraintTrackingWorker) this.f482c;
                InterfaceFutureC0250a interfaceFutureC0250a2 = (InterfaceFutureC0250a) this.f483d;
                z0.i.e(constraintTrackingWorker, "this$0");
                z0.i.e(interfaceFutureC0250a2, "$innerFuture");
                synchronized (constraintTrackingWorker.f1515b) {
                    try {
                        if (constraintTrackingWorker.f1516c) {
                            C0181k c0181k2 = constraintTrackingWorker.f1517d;
                            z0.i.d(c0181k2, "future");
                            String str = AbstractC0245a.f2593a;
                            c0181k2.j(new androidx.work.o());
                        } else {
                            constraintTrackingWorker.f1517d.l(interfaceFutureC0250a2);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            default:
                ((V) this.f482c).b((Typeface) this.f483d);
                return;
        }
    }
}
