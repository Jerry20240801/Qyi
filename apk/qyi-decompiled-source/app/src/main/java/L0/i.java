package L0;

import A.C0003d;
import G0.AbstractC0042s;
import G0.AbstractC0046w;
import G0.I;
import android.app.Application;
import android.content.Context;
import android.graphics.Typeface;
import android.util.Log;
import androidx.work.C;
import androidx.work.Worker;
import com.qyi.app.BuildConfig;
import f0.C0116c;
import g.ExecutorC0137o;
import g0.C0151n;
import g0.C0153p;
import i0.C0171a;
import i0.C0181k;
import java.lang.reflect.Method;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import k.V;
import l0.InterfaceFutureC0250a;
import q.AbstractC0292e;
import q.C0291d;
import z.InterfaceC0319a;

/* loaded from: classes.dex */
public final class i implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f418b;

    /* renamed from: c, reason: collision with root package name */
    public Object f419c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f420d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ i(Object obj, int i2, Object obj2) {
        this.f418b = i2;
        this.f420d = obj;
        this.f419c = obj2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // java.lang.Runnable
    public final void run() {
        C0153p c0153p;
        switch (this.f418b) {
            case 0:
                int i2 = 0;
                while (true) {
                    try {
                        ((Runnable) this.f419c).run();
                    } catch (Throwable th) {
                        AbstractC0046w.e(q0.j.f2793b, th);
                    }
                    j jVar = (j) this.f420d;
                    Runnable runnableP = jVar.p();
                    if (runnableP == null) {
                        return;
                    }
                    this.f419c = runnableP;
                    i2++;
                    if (i2 >= 16) {
                        AbstractC0042s abstractC0042s = jVar.f421d;
                        if (abstractC0042s.o()) {
                            abstractC0042s.l(jVar, this);
                            return;
                        }
                    }
                }
            case 1:
                if (((Y.v) this.f420d).f785r.f2091a instanceof C0171a) {
                    return;
                }
                try {
                    ((InterfaceFutureC0250a) this.f419c).get();
                    androidx.work.s.d().a(Y.v.f769t, "Starting work for " + ((Y.v) this.f420d).f773e.f1907c);
                    Y.v vVar = (Y.v) this.f420d;
                    vVar.f785r.l(vVar.f774f.startWork());
                    return;
                } catch (Throwable th2) {
                    ((Y.v) this.f420d).f785r.k(th2);
                    return;
                }
            case 2:
                String str = (String) this.f419c;
                Y.v vVar2 = (Y.v) this.f420d;
                try {
                    try {
                        androidx.work.q qVar = (androidx.work.q) vVar2.f785r.get();
                        if (qVar == null) {
                            androidx.work.s.d().b(Y.v.f769t, vVar2.f773e.f1907c + " returned a null result. Treating it as a failure.");
                        } else {
                            androidx.work.s.d().a(Y.v.f769t, vVar2.f773e.f1907c + " returned a " + qVar + ".");
                            vVar2.h = qVar;
                        }
                    } catch (Throwable th3) {
                        vVar2.b();
                        throw th3;
                    }
                } catch (InterruptedException e2) {
                    e = e2;
                    androidx.work.s.d().c(Y.v.f769t, str + " failed because it threw an exception/error", e);
                } catch (CancellationException e3) {
                    androidx.work.s sVarD = androidx.work.s.d();
                    String str2 = Y.v.f769t;
                    String str3 = str + " was cancelled";
                    if (sVarD.f1525a <= 4) {
                        Log.i(str2, str3, e3);
                    }
                } catch (ExecutionException e4) {
                    e = e4;
                    androidx.work.s.d().c(Y.v.f769t, str + " failed because it threw an exception/error", e);
                }
                vVar2.b();
                return;
            case 3:
                androidx.work.s sVarD2 = androidx.work.s.d();
                String str4 = Z.a.f787e;
                StringBuilder sb = new StringBuilder("Scheduling work ");
                C0153p c0153p2 = (C0153p) this.f419c;
                sb.append(c0153p2.f1905a);
                sVarD2.a(str4, sb.toString());
                ((Z.a) this.f420d).f788a.e(c0153p2);
                return;
            case 4:
                C0181k c0181k = (C0181k) this.f419c;
                try {
                    c0181k.j(((Worker) this.f420d).getForegroundInfo());
                    return;
                } catch (Throwable th4) {
                    c0181k.k(th4);
                    return;
                }
            case 5:
                Y.h hVar = ((C0116c) this.f420d).f1659a.h;
                String str5 = (String) this.f419c;
                synchronized (hVar.f724k) {
                    try {
                        Y.v vVarC = hVar.c(str5);
                        c0153p = vVarC != null ? vVarC.f773e : null;
                    } finally {
                    }
                }
                if (c0153p == null || !c0153p.b()) {
                    return;
                }
                synchronized (((C0116c) this.f420d).f1661c) {
                    ((C0116c) this.f420d).f1664f.put(C.p(c0153p), c0153p);
                    C0116c c0116c = (C0116c) this.f420d;
                    ((C0116c) this.f420d).f1665g.put(C.p(c0153p), c0.j.a(c0116c.h, c0153p, (I) ((C0151n) c0116c.f1660b).f1899b, c0116c));
                }
                return;
            case 6:
                try {
                    ((Runnable) this.f419c).run();
                    synchronized (((ExecutorC0137o) this.f420d).f1846f) {
                        ((ExecutorC0137o) this.f420d).a();
                    }
                    return;
                } catch (Throwable th5) {
                    synchronized (((ExecutorC0137o) this.f420d).f1846f) {
                        ((ExecutorC0137o) this.f420d).a();
                        throw th5;
                    }
                }
            case 7:
                if (((h0.r) this.f420d).f1974b.f2091a instanceof C0171a) {
                    return;
                }
                try {
                    androidx.work.i iVar = (androidx.work.i) ((C0181k) this.f419c).get();
                    if (iVar == null) {
                        throw new IllegalStateException("Worker was marked important (" + ((h0.r) this.f420d).f1976d.f1907c + ") but did not provide ForegroundInfo");
                    }
                    androidx.work.s.d().a(h0.r.h, "Updating notification for " + ((h0.r) this.f420d).f1976d.f1907c);
                    h0.r rVar = (h0.r) this.f420d;
                    C0181k c0181k2 = rVar.f1974b;
                    androidx.work.j jVar2 = rVar.f1978f;
                    Context context = rVar.f1975c;
                    UUID id = rVar.f1977e.getId();
                    h0.t tVar = (h0.t) jVar2;
                    tVar.getClass();
                    C0181k c0181k3 = new C0181k();
                    tVar.f1985a.a(new h0.s(tVar, c0181k3, id, iVar, context));
                    c0181k2.l(c0181k3);
                    return;
                } catch (Throwable th6) {
                    ((h0.r) this.f420d).f1974b.k(th6);
                    return;
                }
            case 8:
                ((C0291d) this.f419c).f2743a = this.f420d;
                return;
            case 9:
                ((Application) this.f419c).unregisterActivityLifecycleCallbacks((C0291d) this.f420d);
                return;
            case 10:
                try {
                    Method method = AbstractC0292e.f2752d;
                    Object obj = this.f420d;
                    Object obj2 = this.f419c;
                    if (method != null) {
                        method.invoke(obj2, obj, Boolean.FALSE, "AppCompat recreation");
                    } else {
                        AbstractC0292e.f2753e.invoke(obj2, obj, Boolean.FALSE);
                    }
                    return;
                } catch (RuntimeException e5) {
                    if (e5.getClass() == RuntimeException.class && e5.getMessage() != null && e5.getMessage().startsWith("Unable to stop")) {
                        throw e5;
                    }
                    return;
                } catch (Throwable th7) {
                    Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th7);
                    return;
                }
            case BuildConfig.VERSION_CODE /* 11 */:
                V v2 = (V) ((C0003d) this.f419c).f35b;
                if (v2 != null) {
                    v2.b((Typeface) this.f420d);
                    return;
                }
                return;
            default:
                ((InterfaceC0319a) this.f419c).a(this.f420d);
                return;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ i(Object obj, Object obj2, int i2, boolean z2) {
        this.f418b = i2;
        this.f419c = obj;
        this.f420d = obj2;
    }
}
