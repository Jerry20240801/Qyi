package Y;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.BroadcastReceiver;
import android.content.Context;
import androidx.work.C;
import androidx.work.C0083a;
import androidx.work.impl.WorkDatabase;
import g.ExecutorC0137o;
import g0.C0145h;
import g0.C0147j;
import g0.C0151n;
import g0.C0154q;
import j0.InterfaceC0188a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class t extends C {

    /* renamed from: m, reason: collision with root package name */
    public static t f750m;

    /* renamed from: n, reason: collision with root package name */
    public static t f751n;

    /* renamed from: o, reason: collision with root package name */
    public static final Object f752o;

    /* renamed from: c, reason: collision with root package name */
    public final Context f753c;

    /* renamed from: d, reason: collision with root package name */
    public final C0083a f754d;

    /* renamed from: e, reason: collision with root package name */
    public final WorkDatabase f755e;

    /* renamed from: f, reason: collision with root package name */
    public final InterfaceC0188a f756f;

    /* renamed from: g, reason: collision with root package name */
    public final List f757g;
    public final h h;

    /* renamed from: i, reason: collision with root package name */
    public final h0.i f758i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f759j = false;

    /* renamed from: k, reason: collision with root package name */
    public BroadcastReceiver.PendingResult f760k;

    /* renamed from: l, reason: collision with root package name */
    public final C0151n f761l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        androidx.work.s.f("WorkManagerImpl");
        f750m = null;
        f751n = null;
        f752o = new Object();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public t(Context context, final C0083a c0083a, InterfaceC0188a interfaceC0188a, final WorkDatabase workDatabase, final List list, h hVar, C0151n c0151n) {
        Context applicationContext = context.getApplicationContext();
        if (s.a(applicationContext)) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        androidx.work.s sVar = new androidx.work.s(c0083a.f1454g);
        synchronized (androidx.work.s.f1523b) {
            androidx.work.s.f1524c = sVar;
        }
        this.f753c = applicationContext;
        this.f756f = interfaceC0188a;
        this.f755e = workDatabase;
        this.h = hVar;
        this.f761l = c0151n;
        this.f754d = c0083a;
        this.f757g = list;
        this.f758i = new h0.i(workDatabase, 1);
        final ExecutorC0137o executorC0137o = (ExecutorC0137o) ((C0151n) interfaceC0188a).f1898a;
        String str = m.f735a;
        hVar.a(new c() { // from class: Y.k
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // Y.c
            public final void c(final C0147j c0147j, boolean z2) {
                final C0083a c0083a2 = c0083a;
                final WorkDatabase workDatabase2 = workDatabase;
                final List list2 = list;
                executorC0137o.execute(new Runnable() { // from class: Y.l
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        List list3 = list2;
                        Iterator it = list3.iterator();
                        while (it.hasNext()) {
                            ((j) it.next()).b(c0147j.f1890a);
                        }
                        m.b(c0083a2, workDatabase2, list3);
                    }
                });
            }
        });
        interfaceC0188a.a(new h0.f(applicationContext, this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static t J(Context context) {
        t tVar;
        Object obj = f752o;
        synchronized (obj) {
            try {
                synchronized (obj) {
                    tVar = f750m;
                    if (tVar == null) {
                        tVar = f751n;
                    }
                }
                return tVar;
            } catch (Throwable th) {
                throw th;
            } finally {
            }
        }
        if (tVar != null) {
            return tVar;
        }
        context.getApplicationContext();
        throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void K() {
        synchronized (f752o) {
            try {
                this.f759j = true;
                BroadcastReceiver.PendingResult pendingResult = this.f760k;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.f760k = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void L() {
        ArrayList arrayListC;
        String str = b0.b.f1537f;
        Context context = this.f753c;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler != null && (arrayListC = b0.b.c(context, jobScheduler)) != null && !arrayListC.isEmpty()) {
            Iterator it = arrayListC.iterator();
            while (it.hasNext()) {
                b0.b.a(jobScheduler, ((JobInfo) it.next()).getId());
            }
        }
        WorkDatabase workDatabase = this.f755e;
        C0154q c0154qU = workDatabase.u();
        WorkDatabase workDatabase2 = c0154qU.f1927a;
        workDatabase2.b();
        C0145h c0145h = c0154qU.f1938m;
        S.i iVarA = c0145h.a();
        workDatabase2.c();
        try {
            iVarA.b();
            workDatabase2.p();
            workDatabase2.k();
            c0145h.p(iVarA);
            m.b(this.f754d, workDatabase, this.f757g);
        } catch (Throwable th) {
            workDatabase2.k();
            c0145h.p(iVarA);
            throw th;
        }
    }
}
