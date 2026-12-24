package androidx.activity;

import A.C0003d;
import G0.I;
import G0.O;
import Y.t;
import a.AbstractC0052a;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Trace;
import android.util.Log;
import androidx.lifecycle.C0081v;
import androidx.lifecycle.E;
import androidx.lifecycle.EnumC0073m;
import androidx.work.C;
import androidx.work.CoroutineWorker;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import androidx.work.s;
import g.DialogC0131i;
import g0.AbstractC0143f;
import g0.C0146i;
import g0.C0151n;
import g0.C0153p;
import g0.C0154q;
import i0.C0171a;
import i0.C0181k;
import java.lang.reflect.Method;
import java.nio.MappedByteBuffer;
import k.V;
import k0.AbstractC0245a;
import l0.InterfaceFutureC0250a;
import q.AbstractC0292e;
import q.C0291d;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f881b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f882c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ b(int i2, Object obj) {
        this.f881b = i2;
        this.f882c = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void a() {
        ConstraintTrackingWorker constraintTrackingWorker = (ConstraintTrackingWorker) this.f882c;
        z0.i.e(constraintTrackingWorker, "this$0");
        if (constraintTrackingWorker.f1517d.f2091a instanceof C0171a) {
            return;
        }
        Object obj = constraintTrackingWorker.getInputData().f1477a.get("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
        String str = obj instanceof String ? (String) obj : null;
        s sVarD = s.d();
        z0.i.d(sVarD, "get()");
        if (str == null || str.length() == 0) {
            sVarD.b(AbstractC0245a.f2593a, "No worker to delegate to.");
            C0181k c0181k = constraintTrackingWorker.f1517d;
            z0.i.d(c0181k, "future");
            c0181k.j(new androidx.work.n());
            return;
        }
        androidx.work.r rVarA = constraintTrackingWorker.getWorkerFactory().a(constraintTrackingWorker.getApplicationContext(), str, constraintTrackingWorker.f1514a);
        constraintTrackingWorker.f1518e = rVarA;
        if (rVarA == null) {
            sVarD.a(AbstractC0245a.f2593a, "No worker to delegate to.");
            C0181k c0181k2 = constraintTrackingWorker.f1517d;
            z0.i.d(c0181k2, "future");
            c0181k2.j(new androidx.work.n());
            return;
        }
        t tVarJ = t.J(constraintTrackingWorker.getApplicationContext());
        C0154q c0154qU = tVarJ.f755e.u();
        String string = constraintTrackingWorker.getId().toString();
        z0.i.d(string, "id.toString()");
        C0153p c0153pI = c0154qU.i(string);
        if (c0153pI == null) {
            C0181k c0181k3 = constraintTrackingWorker.f1517d;
            z0.i.d(c0181k3, "future");
            String str2 = AbstractC0245a.f2593a;
            c0181k3.j(new androidx.work.n());
            return;
        }
        C0151n c0151n = tVarJ.f761l;
        z0.i.d(c0151n, "workManagerImpl.trackers");
        C0003d c0003d = new C0003d(c0151n);
        I i2 = (I) ((C0151n) tVarJ.f756f).f1899b;
        z0.i.d(i2, "workManagerImpl.workTask…r.taskCoroutineDispatcher");
        constraintTrackingWorker.f1517d.a(new b(7, c0.j.a(c0003d, c0153pI, i2, constraintTrackingWorker)), new g.p(1));
        if (!c0003d.x(c0153pI)) {
            sVarD.a(AbstractC0245a.f2593a, "Constraints not met for delegate " + str + ". Requesting retry.");
            C0181k c0181k4 = constraintTrackingWorker.f1517d;
            z0.i.d(c0181k4, "future");
            c0181k4.j(new androidx.work.o());
            return;
        }
        sVarD.a(AbstractC0245a.f2593a, "Constraints met for delegate ".concat(str));
        try {
            androidx.work.r rVar = constraintTrackingWorker.f1518e;
            z0.i.b(rVar);
            InterfaceFutureC0250a interfaceFutureC0250aStartWork = rVar.startWork();
            z0.i.d(interfaceFutureC0250aStartWork, "delegate!!.startWork()");
            interfaceFutureC0250aStartWork.a(new M.g(constraintTrackingWorker, 6, interfaceFutureC0250aStartWork), constraintTrackingWorker.getBackgroundExecutor());
        } catch (Throwable th) {
            String str3 = AbstractC0245a.f2593a;
            String str4 = "Delegated worker " + str + " threw exception in startWork.";
            if (sVarD.f1525a <= 3) {
                Log.d(str3, str4, th);
            }
            synchronized (constraintTrackingWorker.f1515b) {
                try {
                    if (!constraintTrackingWorker.f1516c) {
                        C0181k c0181k5 = constraintTrackingWorker.f1517d;
                        z0.i.d(c0181k5, "future");
                        c0181k5.j(new androidx.work.n());
                    } else {
                        sVarD.a(str3, "Constraints were unmet, Retrying.");
                        C0181k c0181k6 = constraintTrackingWorker.f1517d;
                        z0.i.d(c0181k6, "future");
                        c0181k6.j(new androidx.work.o());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:155:0x007d */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:43:0x009c */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10, types: [android.os.Handler] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [android.os.Handler] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Application application;
        int i2 = 9;
        boolean z2 = true;
        boolean z3 = false;
        switch (this.f881b) {
            case 0:
                ((k) this.f882c).invalidateMenu();
                return;
            case 1:
                j jVar = (j) this.f882c;
                Runnable runnable = jVar.f891c;
                if (runnable != null) {
                    runnable.run();
                    jVar.f891c = null;
                    return;
                }
                return;
            case 2:
                DialogC0131i.a((DialogC0131i) this.f882c);
                return;
            case 3:
                androidx.emoji2.text.q qVar = (androidx.emoji2.text.q) this.f882c;
                synchronized (qVar.f1183d) {
                    try {
                        if (qVar.h == null) {
                            return;
                        }
                        try {
                            x.h hVarC = qVar.c();
                            int i3 = hVarC.f2905e;
                            if (i3 == 2) {
                                synchronized (qVar.f1183d) {
                                }
                            }
                            if (i3 != 0) {
                                throw new RuntimeException("fetchFonts result is not OK. (" + i3 + ")");
                            }
                            try {
                                int i4 = w.h.f2881a;
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                H.c cVar = qVar.f1182c;
                                Context context = qVar.f1180a;
                                cVar.getClass();
                                Typeface typefaceK = t.f.f2855a.k(context, new x.h[]{hVarC}, 0);
                                MappedByteBuffer mappedByteBufferS = AbstractC0052a.s(qVar.f1180a, hVarC.f2901a);
                                if (mappedByteBufferS == null || typefaceK == null) {
                                    throw new RuntimeException("Unable to open file.");
                                }
                                try {
                                    Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                    C0146i c0146i = new C0146i(typefaceK, C.A(mappedByteBufferS));
                                    Trace.endSection();
                                    Trace.endSection();
                                    synchronized (qVar.f1183d) {
                                        try {
                                            AbstractC0143f abstractC0143f = qVar.h;
                                            if (abstractC0143f != null) {
                                                abstractC0143f.v(c0146i);
                                            }
                                        } finally {
                                        }
                                    }
                                    qVar.a();
                                    return;
                                } finally {
                                    int i5 = w.h.f2881a;
                                    Trace.endSection();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        } catch (Throwable th2) {
                            synchronized (qVar.f1183d) {
                                try {
                                    AbstractC0143f abstractC0143f2 = qVar.h;
                                    if (abstractC0143f2 != null) {
                                        abstractC0143f2.u(th2);
                                    }
                                    qVar.a();
                                    return;
                                } finally {
                                }
                            }
                        }
                    } finally {
                    }
                }
            case 4:
                E e2 = (E) this.f882c;
                z0.i.e(e2, "this$0");
                int i6 = e2.f1337b;
                C0081v c0081v = e2.f1341f;
                if (i6 == 0) {
                    e2.f1338c = true;
                    c0081v.e(EnumC0073m.ON_PAUSE);
                }
                if (e2.f1336a == 0 && e2.f1338c) {
                    c0081v.e(EnumC0073m.ON_STOP);
                    e2.f1339d = true;
                    return;
                }
                return;
            case 5:
                CoroutineWorker coroutineWorker = (CoroutineWorker) this.f882c;
                z0.i.e(coroutineWorker, "this$0");
                if (coroutineWorker.f1431b.f2091a instanceof C0171a) {
                    coroutineWorker.f1430a.a(null);
                    return;
                }
                return;
            case 6:
                a();
                return;
            case 7:
                O o2 = (O) this.f882c;
                z0.i.e(o2, "$job");
                o2.a(null);
                return;
            case 8:
                Activity activity = (Activity) this.f882c;
                if (activity.isFinishing()) {
                    return;
                }
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 28) {
                    Class cls = AbstractC0292e.f2749a;
                    activity.recreate();
                    return;
                }
                Class cls2 = AbstractC0292e.f2749a;
                ?? r6 = 27;
                ?? r7 = 26;
                boolean z4 = i7 == 26 || i7 == 27;
                Method method = AbstractC0292e.f2754f;
                if ((!z4 || method != null) && (AbstractC0292e.f2753e != null || AbstractC0292e.f2752d != null)) {
                    try {
                        Object obj2 = AbstractC0292e.f2751c.get(activity);
                        if (obj2 != null && (obj = AbstractC0292e.f2750b.get(activity)) != null) {
                            Application application2 = activity.getApplication();
                            C0291d c0291d = new C0291d(activity);
                            application2.registerActivityLifecycleCallbacks(c0291d);
                            Handler handler = AbstractC0292e.f2755g;
                            handler.post(new L0.i(c0291d, obj2, 8, z3));
                            if (i7 != 26 && i7 != 27) {
                                z2 = false;
                            }
                            try {
                                if (z2) {
                                    try {
                                        Boolean bool = Boolean.FALSE;
                                        r6 = handler;
                                        r7 = c0291d;
                                        application = application2;
                                        method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                                    } catch (Throwable th3) {
                                        th = th3;
                                        r6 = handler;
                                        r7 = c0291d;
                                        application = application2;
                                        r6.post(new L0.i(application, r7, i2, z3));
                                        throw th;
                                    }
                                } else {
                                    r6 = handler;
                                    r7 = c0291d;
                                    application = application2;
                                    activity.recreate();
                                }
                                r6.post(new L0.i(application, r7, i2, z3));
                                return;
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
                activity.recreate();
                return;
            default:
                ((V) this.f882c).getClass();
                return;
        }
    }
}
