package Y;

import A.C0003d;
import android.content.Context;
import androidx.work.C;
import g0.AbstractC0143f;
import g0.C0147j;
import java.util.Iterator;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import l0.InterfaceFutureC0250a;

/* loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f707b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f708c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f709d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f710e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ f(Object obj, Object obj2, Object obj3, int i2) {
        this.f707b = i2;
        this.f708c = obj;
        this.f709d = obj2;
        this.f710e = obj3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        boolean zBooleanValue;
        switch (this.f707b) {
            case 0:
                h hVar = (h) this.f708c;
                InterfaceFutureC0250a interfaceFutureC0250a = (InterfaceFutureC0250a) this.f709d;
                v vVar = (v) this.f710e;
                hVar.getClass();
                try {
                    zBooleanValue = ((Boolean) interfaceFutureC0250a.get()).booleanValue();
                } catch (InterruptedException | ExecutionException unused) {
                    zBooleanValue = true;
                }
                synchronized (hVar.f724k) {
                    try {
                        C0147j c0147jP = C.p(vVar.f773e);
                        String str = c0147jP.f1890a;
                        if (hVar.c(str) == vVar) {
                            hVar.b(str);
                        }
                        androidx.work.s.d().a(h.f714l, h.class.getSimpleName() + " " + str + " executed; reschedule = " + zBooleanValue);
                        Iterator it = hVar.f723j.iterator();
                        while (it.hasNext()) {
                            ((c) it.next()).c(c0147jP, zBooleanValue);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            default:
                C0003d c0003d = (C0003d) this.f708c;
                AbstractC0143f abstractC0143f = (AbstractC0143f) this.f709d;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.f710e;
                c0003d.getClass();
                try {
                    androidx.emoji2.text.r rVarL = C.l((Context) c0003d.f35b);
                    if (rVarL == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    androidx.emoji2.text.q qVar = (androidx.emoji2.text.q) rVarL.f1188a;
                    synchronized (qVar.f1183d) {
                        qVar.f1185f = threadPoolExecutor;
                    }
                    rVarL.f1188a.t(new androidx.emoji2.text.l(abstractC0143f, threadPoolExecutor));
                    return;
                } catch (Throwable th2) {
                    abstractC0143f.u(th2);
                    threadPoolExecutor.shutdown();
                    return;
                }
        }
    }
}
