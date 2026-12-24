package Y;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.PowerManager;
import androidx.work.C;
import androidx.work.C0083a;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.SystemForegroundService;
import f0.C0116c;
import f0.InterfaceC0114a;
import g.ExecutorC0137o;
import g0.C0147j;
import g0.C0151n;
import g0.C0153p;
import g0.C0156s;
import i0.C0171a;
import i0.C0181k;
import j0.ExecutorC0189b;
import j0.InterfaceC0188a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;
import r.AbstractC0297c;

/* loaded from: classes.dex */
public final class h implements InterfaceC0114a {

    /* renamed from: l, reason: collision with root package name */
    public static final String f714l = androidx.work.s.f("Processor");

    /* renamed from: b, reason: collision with root package name */
    public final Context f716b;

    /* renamed from: c, reason: collision with root package name */
    public final C0083a f717c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC0188a f718d;

    /* renamed from: e, reason: collision with root package name */
    public final WorkDatabase f719e;

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f721g = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f720f = new HashMap();

    /* renamed from: i, reason: collision with root package name */
    public final HashSet f722i = new HashSet();

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f723j = new ArrayList();

    /* renamed from: a, reason: collision with root package name */
    public PowerManager.WakeLock f715a = null;

    /* renamed from: k, reason: collision with root package name */
    public final Object f724k = new Object();
    public final HashMap h = new HashMap();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public h(Context context, C0083a c0083a, InterfaceC0188a interfaceC0188a, WorkDatabase workDatabase) {
        this.f716b = context;
        this.f717c = c0083a;
        this.f718d = interfaceC0188a;
        this.f719e = workDatabase;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean d(String str, v vVar, int i2) {
        if (vVar == null) {
            androidx.work.s.d().a(f714l, "WorkerWrapper could not be found for " + str);
            return false;
        }
        vVar.f786s = i2;
        vVar.h();
        vVar.f785r.cancel(true);
        if (vVar.f774f == null || !(vVar.f785r.f2091a instanceof C0171a)) {
            androidx.work.s.d().a(v.f769t, "WorkSpec " + vVar.f773e + " is already done. Not interrupting.");
        } else {
            vVar.f774f.stop(i2);
        }
        androidx.work.s.d().a(f714l, "WorkerWrapper interrupted for " + str);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(c cVar) {
        synchronized (this.f724k) {
            this.f723j.add(cVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final v b(String str) {
        v vVar = (v) this.f720f.remove(str);
        boolean z2 = vVar != null;
        if (!z2) {
            vVar = (v) this.f721g.remove(str);
        }
        this.h.remove(str);
        if (z2) {
            synchronized (this.f724k) {
                try {
                    if (!(true ^ this.f720f.isEmpty())) {
                        Context context = this.f716b;
                        String str2 = C0116c.f1658j;
                        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
                        intent.setAction("ACTION_STOP_FOREGROUND");
                        try {
                            this.f716b.startService(intent);
                        } catch (Throwable th) {
                            androidx.work.s.d().c(f714l, "Unable to stop foreground service", th);
                        }
                        PowerManager.WakeLock wakeLock = this.f715a;
                        if (wakeLock != null) {
                            wakeLock.release();
                            this.f715a = null;
                        }
                    }
                } finally {
                }
            }
        }
        return vVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final v c(String str) {
        v vVar = (v) this.f720f.get(str);
        return vVar == null ? (v) this.f721g.get(str) : vVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean e(String str) {
        boolean z2;
        synchronized (this.f724k) {
            z2 = c(str) != null;
        }
        return z2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(c cVar) {
        synchronized (this.f724k) {
            this.f723j.remove(cVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(final C0147j c0147j) {
        ((ExecutorC0189b) ((C0151n) this.f718d).f1901d).execute(new Runnable() { // from class: Y.g

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ boolean f713d = false;

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                h hVar = this.f711b;
                C0147j c0147j2 = c0147j;
                boolean z2 = this.f713d;
                synchronized (hVar.f724k) {
                    try {
                        Iterator it = hVar.f723j.iterator();
                        while (it.hasNext()) {
                            ((c) it.next()).c(c0147j2, z2);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(String str, androidx.work.i iVar) {
        synchronized (this.f724k) {
            try {
                androidx.work.s.d().e(f714l, "Moving WorkSpec (" + str + ") to the foreground");
                v vVar = (v) this.f721g.remove(str);
                if (vVar != null) {
                    if (this.f715a == null) {
                        PowerManager.WakeLock wakeLockA = h0.p.a(this.f716b, "ProcessorForegroundLck");
                        this.f715a = wakeLockA;
                        wakeLockA.acquire();
                    }
                    this.f720f.put(str, vVar);
                    Intent intentD = C0116c.d(this.f716b, C.p(vVar.f773e), iVar);
                    Context context = this.f716b;
                    if (Build.VERSION.SDK_INT >= 26) {
                        AbstractC0297c.b(context, intentD);
                    } else {
                        context.startService(intentD);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean i(n nVar, E.h hVar) {
        C0147j c0147j = nVar.f736a;
        final String str = c0147j.f1890a;
        final ArrayList arrayList = new ArrayList();
        C0153p c0153p = (C0153p) this.f719e.o(new Callable() { // from class: Y.e
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                WorkDatabase workDatabase = this.f704a.f719e;
                C0156s c0156sV = workDatabase.v();
                String str2 = str;
                arrayList.addAll(c0156sV.a(str2));
                return workDatabase.u().i(str2);
            }
        });
        if (c0153p == null) {
            androidx.work.s.d().g(f714l, "Didn't find WorkSpec for id " + c0147j);
            g(c0147j);
            return false;
        }
        synchronized (this.f724k) {
            try {
                if (e(str)) {
                    Set set = (Set) this.h.get(str);
                    if (((n) set.iterator().next()).f736a.f1891b == c0147j.f1891b) {
                        set.add(nVar);
                        androidx.work.s.d().a(f714l, "Work " + c0147j + " is already enqueued for processing");
                    } else {
                        g(c0147j);
                    }
                    return false;
                }
                if (c0153p.f1923t != c0147j.f1891b) {
                    g(c0147j);
                    return false;
                }
                u uVar = new u(this.f716b, this.f717c, this.f718d, this, this.f719e, c0153p, arrayList);
                if (hVar != null) {
                    uVar.h = hVar;
                }
                v vVar = new v(uVar);
                C0181k c0181k = vVar.f784q;
                c0181k.a(new f(this, c0181k, vVar, 0), (ExecutorC0189b) ((C0151n) this.f718d).f1901d);
                this.f721g.put(str, vVar);
                HashSet hashSet = new HashSet();
                hashSet.add(nVar);
                this.h.put(str, hashSet);
                ((ExecutorC0137o) ((C0151n) this.f718d).f1898a).execute(vVar);
                androidx.work.s.d().a(f714l, h.class.getSimpleName() + ": processing " + c0147j);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
