package b0;

import S.i;
import Y.j;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.fragment.app.B;
import androidx.work.C;
import androidx.work.C0083a;
import androidx.work.C0085c;
import androidx.work.C0086d;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import androidx.work.s;
import g0.C0141d;
import g0.C0144g;
import g0.C0145h;
import g0.C0146i;
import g0.C0147j;
import g0.C0153p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class b implements j {

    /* renamed from: f, reason: collision with root package name */
    public static final String f1537f = s.f("SystemJobScheduler");

    /* renamed from: a, reason: collision with root package name */
    public final Context f1538a;

    /* renamed from: b, reason: collision with root package name */
    public final JobScheduler f1539b;

    /* renamed from: c, reason: collision with root package name */
    public final C0093a f1540c;

    /* renamed from: d, reason: collision with root package name */
    public final WorkDatabase f1541d;

    /* renamed from: e, reason: collision with root package name */
    public final C0083a f1542e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public b(Context context, WorkDatabase workDatabase, C0083a c0083a) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        C0093a c0093a = new C0093a(context, c0083a.f1450c);
        this.f1538a = context;
        this.f1539b = jobScheduler;
        this.f1540c = c0093a;
        this.f1541d = workDatabase;
        this.f1542e = c0083a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(JobScheduler jobScheduler, int i2) {
        try {
            jobScheduler.cancel(i2);
        } catch (Throwable th) {
            s.d().c(f1537f, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i2)), th);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ArrayList c(Context context, JobScheduler jobScheduler) {
        List<JobInfo> allPendingJobs;
        try {
            allPendingJobs = jobScheduler.getAllPendingJobs();
        } catch (Throwable th) {
            s.d().c(f1537f, "getAllPendingJobs() is not reliable on this device.", th);
            allPendingJobs = null;
        }
        if (allPendingJobs == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(allPendingJobs.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : allPendingJobs) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static C0147j f(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new C0147j(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // Y.j
    public final void b(String str) {
        ArrayList arrayList;
        Context context = this.f1538a;
        JobScheduler jobScheduler = this.f1539b;
        ArrayList arrayListC = c(context, jobScheduler);
        if (arrayListC == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(2);
            Iterator it = arrayListC.iterator();
            while (it.hasNext()) {
                JobInfo jobInfo = (JobInfo) it.next();
                C0147j c0147jF = f(jobInfo);
                if (c0147jF != null && str.equals(c0147jF.f1890a)) {
                    arrayList2.add(Integer.valueOf(jobInfo.getId()));
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            a(jobScheduler, ((Integer) it2.next()).intValue());
        }
        C0146i c0146iQ = this.f1541d.q();
        WorkDatabase workDatabase = (WorkDatabase) c0146iQ.f1886a;
        workDatabase.b();
        C0145h c0145h = (C0145h) c0146iQ.f1889d;
        i iVarA = c0145h.a();
        if (str == null) {
            iVarA.d(1);
        } else {
            iVarA.e(str, 1);
        }
        workDatabase.c();
        try {
            iVarA.b();
            workDatabase.p();
        } finally {
            workDatabase.k();
            c0145h.p(iVarA);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // Y.j
    public final boolean d() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // Y.j
    public final void e(C0153p... c0153pArr) {
        int iIntValue;
        C0083a c0083a = this.f1542e;
        WorkDatabase workDatabase = this.f1541d;
        final h0.i iVar = new h0.i(workDatabase, 0);
        for (C0153p c0153p : c0153pArr) {
            workDatabase.c();
            try {
                C0153p c0153pI = workDatabase.u().i(c0153p.f1905a);
                String str = f1537f;
                String str2 = c0153p.f1905a;
                if (c0153pI == null) {
                    s.d().g(str, "Skipping scheduling " + str2 + " because it's no longer in the DB");
                    workDatabase.p();
                } else if (c0153pI.f1906b != 1) {
                    s.d().g(str, "Skipping scheduling " + str2 + " because it is no longer enqueued");
                    workDatabase.p();
                } else {
                    C0147j c0147jP = C.p(c0153p);
                    C0144g c0144gF = workDatabase.q().f(c0147jP);
                    if (c0144gF != null) {
                        iIntValue = c0144gF.f1884c;
                    } else {
                        c0083a.getClass();
                        final int i2 = c0083a.h;
                        Object objO = iVar.f1964a.o(new Callable() { // from class: h0.h

                            /* renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ int f1962b = 0;

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                i iVar2 = iVar;
                                z0.i.e(iVar2, "this$0");
                                WorkDatabase workDatabase2 = iVar2.f1964a;
                                Long lB = workDatabase2.m().b("next_job_scheduler_id");
                                int iLongValue = lB != null ? (int) lB.longValue() : 0;
                                workDatabase2.m().c(new C0141d("next_job_scheduler_id", Long.valueOf(iLongValue != Integer.MAX_VALUE ? iLongValue + 1 : 0)));
                                int i3 = this.f1962b;
                                if (i3 > iLongValue || iLongValue > i2) {
                                    workDatabase2.m().c(new C0141d("next_job_scheduler_id", Long.valueOf(i3 + 1)));
                                    iLongValue = i3;
                                }
                                return Integer.valueOf(iLongValue);
                            }
                        });
                        z0.i.d(objO, "workDatabase.runInTransa…            id\n        })");
                        iIntValue = ((Number) objO).intValue();
                    }
                    if (c0144gF == null) {
                        workDatabase.q().g(new C0144g(c0147jP.f1890a, c0147jP.f1891b, iIntValue));
                    }
                    g(c0153p, iIntValue);
                    workDatabase.p();
                }
            } finally {
                workDatabase.k();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(C0153p c0153p, int i2) {
        int i3;
        int i4;
        JobScheduler jobScheduler = this.f1539b;
        C0093a c0093a = this.f1540c;
        c0093a.getClass();
        C0086d c0086d = c0153p.f1913j;
        PersistableBundle persistableBundle = new PersistableBundle();
        String str = c0153p.f1905a;
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", str);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", c0153p.f1923t);
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", c0153p.c());
        JobInfo.Builder requiresCharging = new JobInfo.Builder(i2, c0093a.f1535a).setRequiresCharging(c0086d.f1463b);
        boolean z2 = c0086d.f1464c;
        JobInfo.Builder extras = requiresCharging.setRequiresDeviceIdle(z2).setExtras(persistableBundle);
        int i5 = Build.VERSION.SDK_INT;
        int i6 = c0086d.f1462a;
        if (i5 < 30 || i6 != 6) {
            int iA = B.a(i6);
            if (iA == 0) {
                i3 = 0;
            } else if (iA == 1) {
                i3 = 1;
            } else if (iA != 2) {
                i3 = 3;
                if (iA != 3) {
                    i3 = 4;
                    if (iA != 4 || i5 < 26) {
                        s.d().a(C0093a.f1534c, "API version too low. Cannot convert network type value ".concat(I0.a.e(i6)));
                        i3 = 1;
                    }
                }
            } else {
                i3 = 2;
            }
            extras.setRequiredNetworkType(i3);
        } else {
            extras.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        }
        if (!z2) {
            extras.setBackoffCriteria(c0153p.f1916m, c0153p.f1915l == 2 ? 0 : 1);
        }
        long jA = c0153p.a();
        c0093a.f1536b.getClass();
        long jMax = Math.max(jA - System.currentTimeMillis(), 0L);
        if (i5 <= 28 || jMax > 0) {
            extras.setMinimumLatency(jMax);
        } else if (!c0153p.f1920q) {
            extras.setImportantWhileForeground(true);
        }
        Set<C0085c> set = c0086d.h;
        if (!set.isEmpty()) {
            for (C0085c c0085c : set) {
                extras.addTriggerContentUri(new JobInfo.TriggerContentUri(c0085c.f1459a, c0085c.f1460b ? 1 : 0));
            }
            extras.setTriggerContentUpdateDelay(c0086d.f1467f);
            extras.setTriggerContentMaxDelay(c0086d.f1468g);
        }
        extras.setPersisted(false);
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 26) {
            extras.setRequiresBatteryNotLow(c0086d.f1465d);
            extras.setRequiresStorageNotLow(c0086d.f1466e);
        }
        boolean z3 = c0153p.f1914k > 0;
        boolean z4 = jMax > 0;
        if (i7 >= 31 && c0153p.f1920q && !z3 && !z4) {
            extras.setExpedited(true);
        }
        JobInfo jobInfoBuild = extras.build();
        String str2 = f1537f;
        s.d().a(str2, "Scheduling work ID " + str + "Job ID " + i2);
        try {
            try {
                if (jobScheduler.schedule(jobInfoBuild) == 0) {
                    s.d().g(str2, "Unable to schedule work ID " + str);
                    if (c0153p.f1920q) {
                        if (c0153p.f1921r == 1) {
                            i4 = 0;
                            try {
                                c0153p.f1920q = false;
                                s.d().a(str2, "Scheduling a non-expedited job (work ID " + str + ")");
                                g(c0153p, i2);
                            } catch (IllegalStateException e2) {
                                e = e2;
                                ArrayList arrayListC = c(this.f1538a, jobScheduler);
                                String str3 = String.format(Locale.getDefault(), "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", Integer.valueOf(arrayListC != null ? arrayListC.size() : i4), Integer.valueOf(this.f1541d.u().f().size()), Integer.valueOf(this.f1542e.f1456j));
                                s.d().b(str2, str3);
                                throw new IllegalStateException(str3, e);
                            }
                        }
                    }
                }
            } catch (IllegalStateException e3) {
                e = e3;
                i4 = 0;
            }
        } catch (Throwable th) {
            s.d().c(str2, "Unable to schedule " + c0153p, th);
        }
    }
}
