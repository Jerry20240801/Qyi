package Y;

import android.content.Context;
import android.database.Cursor;
import androidx.work.C0083a;
import androidx.work.F;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import f0.InterfaceC0114a;
import g.ExecutorC0137o;
import g0.C0140c;
import g0.C0145h;
import g0.C0151n;
import g0.C0153p;
import g0.C0154q;
import i0.C0181k;
import j0.ExecutorC0189b;
import j0.InterfaceC0188a;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class v implements Runnable {

    /* renamed from: t, reason: collision with root package name */
    public static final String f769t = androidx.work.s.f("WorkerWrapper");

    /* renamed from: b, reason: collision with root package name */
    public final Context f770b;

    /* renamed from: c, reason: collision with root package name */
    public final String f771c;

    /* renamed from: d, reason: collision with root package name */
    public final E.h f772d;

    /* renamed from: e, reason: collision with root package name */
    public final C0153p f773e;

    /* renamed from: f, reason: collision with root package name */
    public androidx.work.r f774f;

    /* renamed from: g, reason: collision with root package name */
    public final InterfaceC0188a f775g;

    /* renamed from: i, reason: collision with root package name */
    public final C0083a f776i;

    /* renamed from: j, reason: collision with root package name */
    public final androidx.work.t f777j;

    /* renamed from: k, reason: collision with root package name */
    public final InterfaceC0114a f778k;

    /* renamed from: l, reason: collision with root package name */
    public final WorkDatabase f779l;

    /* renamed from: m, reason: collision with root package name */
    public final C0154q f780m;

    /* renamed from: n, reason: collision with root package name */
    public final C0140c f781n;

    /* renamed from: o, reason: collision with root package name */
    public final List f782o;

    /* renamed from: p, reason: collision with root package name */
    public String f783p;
    public androidx.work.q h = new androidx.work.n();

    /* renamed from: q, reason: collision with root package name */
    public final C0181k f784q = new C0181k();

    /* renamed from: r, reason: collision with root package name */
    public final C0181k f785r = new C0181k();

    /* renamed from: s, reason: collision with root package name */
    public volatile int f786s = -256;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public v(u uVar) {
        this.f770b = uVar.f762a;
        this.f775g = uVar.f764c;
        this.f778k = uVar.f763b;
        C0153p c0153p = uVar.f767f;
        this.f773e = c0153p;
        this.f771c = c0153p.f1905a;
        this.f772d = uVar.h;
        this.f774f = null;
        C0083a c0083a = uVar.f765d;
        this.f776i = c0083a;
        this.f777j = c0083a.f1450c;
        WorkDatabase workDatabase = uVar.f766e;
        this.f779l = workDatabase;
        this.f780m = workDatabase.u();
        this.f781n = workDatabase.f();
        this.f782o = uVar.f768g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(androidx.work.q qVar) {
        boolean z2 = qVar instanceof androidx.work.p;
        C0153p c0153p = this.f773e;
        String str = f769t;
        if (!z2) {
            if (qVar instanceof androidx.work.o) {
                androidx.work.s.d().e(str, "Worker result RETRY for " + this.f783p);
                c();
                return;
            }
            androidx.work.s.d().e(str, "Worker result FAILURE for " + this.f783p);
            if (c0153p.c()) {
                d();
                return;
            } else {
                g();
                return;
            }
        }
        androidx.work.s.d().e(str, "Worker result SUCCESS for " + this.f783p);
        if (c0153p.c()) {
            d();
            return;
        }
        C0140c c0140c = this.f781n;
        String str2 = this.f771c;
        C0154q c0154q = this.f780m;
        WorkDatabase workDatabase = this.f779l;
        workDatabase.c();
        try {
            c0154q.o(str2, 3);
            c0154q.n(str2, ((androidx.work.p) this.h).f1522a);
            this.f777j.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator it = c0140c.c(str2).iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                if (c0154q.g(str3) == 5 && c0140c.d(str3)) {
                    androidx.work.s.d().e(str, "Setting status to enqueued for " + str3);
                    c0154q.o(str3, 1);
                    c0154q.m(str3, jCurrentTimeMillis);
                }
            }
            workDatabase.p();
            workDatabase.k();
            e(false);
        } catch (Throwable th) {
            workDatabase.k();
            e(false);
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        if (h()) {
            return;
        }
        this.f779l.c();
        try {
            int iG = this.f780m.g(this.f771c);
            this.f779l.t().b(this.f771c);
            if (iG == 0) {
                e(false);
            } else if (iG == 2) {
                a(this.h);
            } else if (!I0.a.a(iG)) {
                this.f786s = -512;
                c();
            }
            this.f779l.p();
            this.f779l.k();
        } catch (Throwable th) {
            this.f779l.k();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        String str = this.f771c;
        C0154q c0154q = this.f780m;
        WorkDatabase workDatabase = this.f779l;
        workDatabase.c();
        try {
            c0154q.o(str, 1);
            this.f777j.getClass();
            c0154q.m(str, System.currentTimeMillis());
            c0154q.l(str, this.f773e.f1925v);
            c0154q.k(str, -1L);
            workDatabase.p();
        } finally {
            workDatabase.k();
            e(true);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        String str = this.f771c;
        C0154q c0154q = this.f780m;
        WorkDatabase workDatabase = this.f779l;
        workDatabase.c();
        try {
            this.f777j.getClass();
            c0154q.m(str, System.currentTimeMillis());
            WorkDatabase workDatabase2 = c0154q.f1927a;
            c0154q.o(str, 1);
            workDatabase2.b();
            C0145h c0145h = c0154q.f1935j;
            S.i iVarA = c0145h.a();
            if (str == null) {
                iVarA.d(1);
            } else {
                iVarA.e(str, 1);
            }
            workDatabase2.c();
            try {
                iVarA.b();
                workDatabase2.p();
                workDatabase2.k();
                c0145h.p(iVarA);
                c0154q.l(str, this.f773e.f1925v);
                workDatabase2.b();
                C0145h c0145h2 = c0154q.f1932f;
                S.i iVarA2 = c0145h2.a();
                if (str == null) {
                    iVarA2.d(1);
                } else {
                    iVarA2.e(str, 1);
                }
                workDatabase2.c();
                try {
                    iVarA2.b();
                    workDatabase2.p();
                    workDatabase2.k();
                    c0145h2.p(iVarA2);
                    c0154q.k(str, -1L);
                    workDatabase.p();
                } catch (Throwable th) {
                    workDatabase2.k();
                    c0145h2.p(iVarA2);
                    throw th;
                }
            } catch (Throwable th2) {
                workDatabase2.k();
                c0145h.p(iVarA);
                throw th2;
            }
        } finally {
            workDatabase.k();
            e(false);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(boolean z2) {
        boolean z3;
        this.f779l.c();
        try {
            C0154q c0154qU = this.f779l.u();
            c0154qU.getClass();
            N.m mVarA = N.m.a("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1", 0);
            WorkDatabase workDatabase = c0154qU.f1927a;
            workDatabase.b();
            Cursor cursorN = workDatabase.n(mVarA, null);
            try {
                if (cursorN.moveToFirst()) {
                    z3 = cursorN.getInt(0) != 0;
                }
                if (!z3) {
                    h0.m.a(this.f770b, RescheduleReceiver.class, false);
                }
                if (z2) {
                    this.f780m.o(this.f771c, 1);
                    this.f780m.p(this.f771c, this.f786s);
                    this.f780m.k(this.f771c, -1L);
                }
                this.f779l.p();
                this.f779l.k();
                this.f784q.j(Boolean.valueOf(z2));
            } finally {
                cursorN.close();
                mVarA.b();
            }
        } catch (Throwable th) {
            this.f779l.k();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f() {
        C0154q c0154q = this.f780m;
        String str = this.f771c;
        int iG = c0154q.g(str);
        String str2 = f769t;
        if (iG == 2) {
            androidx.work.s.d().a(str2, "Status for " + str + " is RUNNING; not doing any work and rescheduling for later execution");
            e(true);
            return;
        }
        androidx.work.s.d().a(str2, "Status for " + str + " is " + I0.a.f(iG) + " ; not doing any work");
        e(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g() {
        String str = this.f771c;
        WorkDatabase workDatabase = this.f779l;
        workDatabase.c();
        try {
            LinkedList linkedList = new LinkedList();
            linkedList.add(str);
            while (true) {
                boolean zIsEmpty = linkedList.isEmpty();
                C0154q c0154q = this.f780m;
                if (zIsEmpty) {
                    androidx.work.h hVar = ((androidx.work.n) this.h).f1521a;
                    c0154q.l(str, this.f773e.f1925v);
                    c0154q.n(str, hVar);
                    workDatabase.p();
                    return;
                }
                String str2 = (String) linkedList.remove();
                if (c0154q.g(str2) != 6) {
                    c0154q.o(str2, 4);
                }
                linkedList.addAll(this.f781n.c(str2));
            }
        } finally {
            workDatabase.k();
            e(false);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean h() {
        if (this.f786s == -256) {
            return false;
        }
        androidx.work.s.d().a(f769t, "Work interrupted for " + this.f783p);
        if (this.f780m.g(this.f771c) == 0) {
            e(false);
        } else {
            e(!I0.a.a(r0));
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01da  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        boolean zC;
        androidx.work.r rVar;
        boolean z2;
        androidx.work.k kVar;
        StringBuilder sb = new StringBuilder("Work [ id=");
        String str = this.f771c;
        sb.append(str);
        sb.append(", tags={ ");
        List<String> list = this.f782o;
        boolean z3 = true;
        for (String str2 : list) {
            if (z3) {
                z3 = false;
            } else {
                sb.append(", ");
            }
            sb.append(str2);
        }
        sb.append(" } ]");
        this.f783p = sb.toString();
        C0153p c0153p = this.f773e;
        if (h()) {
            return;
        }
        WorkDatabase workDatabase = this.f779l;
        workDatabase.c();
        try {
            int i2 = c0153p.f1906b;
            String str3 = c0153p.f1907c;
            String str4 = f769t;
            if (i2 != 1) {
                f();
                workDatabase.p();
                androidx.work.s.d().a(str4, str3 + " is not in ENQUEUED state. Nothing more to do");
            } else {
                if (!c0153p.c()) {
                    if (c0153p.f1906b == 1 && c0153p.f1914k > 0) {
                    }
                    workDatabase.p();
                    workDatabase.k();
                    zC = c0153p.c();
                    androidx.work.h hVarA = c0153p.f1909e;
                    C0154q c0154q = this.f780m;
                    C0083a c0083a = this.f776i;
                    if (!zC) {
                        c0083a.f1452e.getClass();
                        String str5 = c0153p.f1908d;
                        z0.i.e(str5, "className");
                        String str6 = androidx.work.l.f1519a;
                        try {
                            Object objNewInstance = Class.forName(str5).getDeclaredConstructor(null).newInstance(null);
                            z0.i.c(objNewInstance, "null cannot be cast to non-null type androidx.work.InputMerger");
                            kVar = (androidx.work.k) objNewInstance;
                        } catch (Exception e2) {
                            androidx.work.s.d().c(androidx.work.l.f1519a, "Trouble instantiating ".concat(str5), e2);
                            kVar = null;
                        }
                        if (kVar == null) {
                            androidx.work.s.d().b(str4, "Could not create Input Merger ".concat(str5));
                            g();
                            return;
                        }
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(hVarA);
                        c0154q.getClass();
                        N.m mVarA = N.m.a("SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)", 1);
                        if (str == null) {
                            mVarA.d(1);
                        } else {
                            mVarA.e(str, 1);
                        }
                        WorkDatabase workDatabase2 = c0154q.f1927a;
                        workDatabase2.b();
                        Cursor cursorN = workDatabase2.n(mVarA, null);
                        try {
                            ArrayList arrayList2 = new ArrayList(cursorN.getCount());
                            while (cursorN.moveToNext()) {
                                arrayList2.add(androidx.work.h.a(cursorN.isNull(0) ? null : cursorN.getBlob(0)));
                            }
                            cursorN.close();
                            mVarA.b();
                            arrayList.addAll(arrayList2);
                            hVarA = kVar.a(arrayList);
                        } catch (Throwable th) {
                            cursorN.close();
                            mVarA.b();
                            throw th;
                        }
                    }
                    UUID uuidFromString = UUID.fromString(str);
                    ExecutorService executorService = c0083a.f1448a;
                    InterfaceC0188a interfaceC0188a = this.f775g;
                    h0.v vVar = new h0.v(workDatabase, interfaceC0188a);
                    h0.t tVar = new h0.t(workDatabase, this.f778k, interfaceC0188a);
                    WorkerParameters workerParameters = new WorkerParameters();
                    workerParameters.f1439a = uuidFromString;
                    workerParameters.f1440b = hVarA;
                    workerParameters.f1441c = new HashSet(list);
                    workerParameters.f1442d = this.f772d;
                    workerParameters.f1443e = c0153p.f1914k;
                    workerParameters.f1444f = executorService;
                    workerParameters.f1445g = interfaceC0188a;
                    F f2 = c0083a.f1451d;
                    workerParameters.h = f2;
                    workerParameters.f1446i = vVar;
                    workerParameters.f1447j = tVar;
                    if (this.f774f == null) {
                        this.f774f = f2.a(this.f770b, str3, workerParameters);
                    }
                    rVar = this.f774f;
                    if (rVar != null) {
                        androidx.work.s.d().b(str4, "Could not create Worker " + str3);
                        g();
                        return;
                    }
                    if (rVar.isUsed()) {
                        androidx.work.s.d().b(str4, "Received an already-used Worker " + str3 + "; Worker Factory should return new instances");
                        g();
                        return;
                    }
                    this.f774f.setUsed();
                    workDatabase.c();
                    try {
                        if (c0154q.g(str) == 1) {
                            c0154q.o(str, 2);
                            WorkDatabase workDatabase3 = c0154q.f1927a;
                            workDatabase3.b();
                            C0145h c0145h = c0154q.f1934i;
                            S.i iVarA = c0145h.a();
                            if (str == null) {
                                iVarA.d(1);
                            } else {
                                iVarA.e(str, 1);
                            }
                            workDatabase3.c();
                            try {
                                iVarA.b();
                                workDatabase3.p();
                                workDatabase3.k();
                                c0145h.p(iVarA);
                                c0154q.p(str, -256);
                                z2 = true;
                            } catch (Throwable th2) {
                                workDatabase3.k();
                                c0145h.p(iVarA);
                                throw th2;
                            }
                        } else {
                            z2 = false;
                        }
                        workDatabase.p();
                        if (!z2) {
                            f();
                            return;
                        }
                        if (h()) {
                            return;
                        }
                        h0.r rVar2 = new h0.r(this.f770b, this.f773e, this.f774f, tVar, this.f775g);
                        C0151n c0151n = (C0151n) interfaceC0188a;
                        ((ExecutorC0189b) c0151n.f1901d).execute(rVar2);
                        C0181k c0181k = rVar2.f1974b;
                        M.g gVar = new M.g(this, 1, c0181k);
                        g.p pVar = new g.p(1);
                        C0181k c0181k2 = this.f785r;
                        c0181k2.a(gVar, pVar);
                        c0181k.a(new L0.i(this, 1, c0181k), (ExecutorC0189b) c0151n.f1901d);
                        c0181k2.a(new L0.i(this, 2, this.f783p), (ExecutorC0137o) c0151n.f1898a);
                        return;
                    } finally {
                    }
                }
                this.f777j.getClass();
                if (System.currentTimeMillis() < c0153p.a()) {
                    androidx.work.s.d().a(str4, "Delaying execution for " + str3 + " because it is being executed before schedule.");
                    e(true);
                    workDatabase.p();
                }
                workDatabase.p();
                workDatabase.k();
                zC = c0153p.c();
                androidx.work.h hVarA2 = c0153p.f1909e;
                C0154q c0154q2 = this.f780m;
                C0083a c0083a2 = this.f776i;
                if (!zC) {
                }
                UUID uuidFromString2 = UUID.fromString(str);
                ExecutorService executorService2 = c0083a2.f1448a;
                InterfaceC0188a interfaceC0188a2 = this.f775g;
                h0.v vVar2 = new h0.v(workDatabase, interfaceC0188a2);
                h0.t tVar2 = new h0.t(workDatabase, this.f778k, interfaceC0188a2);
                WorkerParameters workerParameters2 = new WorkerParameters();
                workerParameters2.f1439a = uuidFromString2;
                workerParameters2.f1440b = hVarA2;
                workerParameters2.f1441c = new HashSet(list);
                workerParameters2.f1442d = this.f772d;
                workerParameters2.f1443e = c0153p.f1914k;
                workerParameters2.f1444f = executorService2;
                workerParameters2.f1445g = interfaceC0188a2;
                F f22 = c0083a2.f1451d;
                workerParameters2.h = f22;
                workerParameters2.f1446i = vVar2;
                workerParameters2.f1447j = tVar2;
                if (this.f774f == null) {
                }
                rVar = this.f774f;
                if (rVar != null) {
                }
            }
        } finally {
            workDatabase.k();
        }
    }
}
