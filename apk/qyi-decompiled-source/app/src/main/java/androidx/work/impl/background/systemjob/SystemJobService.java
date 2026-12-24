package androidx.work.impl.background.systemjob;

import Y.c;
import Y.h;
import Y.n;
import Y.t;
import a0.RunnableC0057e;
import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.s;
import b0.d;
import b0.e;
import g0.C0147j;
import g0.C0149l;
import g0.C0156s;
import j0.InterfaceC0188a;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes.dex */
public class SystemJobService extends JobService implements c {

    /* renamed from: e, reason: collision with root package name */
    public static final String f1502e = s.f("SystemJobService");

    /* renamed from: a, reason: collision with root package name */
    public t f1503a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f1504b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final C0149l f1505c = new C0149l();

    /* renamed from: d, reason: collision with root package name */
    public C0156s f1506d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static C0147j a(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new C0147j(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // Y.c
    public final void c(C0147j c0147j, boolean z2) {
        JobParameters jobParameters;
        s.d().a(f1502e, c0147j.f1890a + " executed on JobScheduler");
        synchronized (this.f1504b) {
            jobParameters = (JobParameters) this.f1504b.remove(c0147j);
        }
        this.f1505c.f(c0147j);
        if (jobParameters != null) {
            jobFinished(jobParameters, z2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        try {
            t tVarJ = t.J(getApplicationContext());
            this.f1503a = tVarJ;
            h hVar = tVarJ.h;
            this.f1506d = new C0156s(hVar, tVarJ.f756f);
            hVar.a(this);
        } catch (IllegalStateException e2) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e2);
            }
            s.d().g(f1502e, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        t tVar = this.f1503a;
        if (tVar != null) {
            tVar.h.f(this);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        if (this.f1503a == null) {
            s.d().a(f1502e, "WorkManager is not initialized; requesting retry.");
            jobFinished(jobParameters, true);
            return false;
        }
        C0147j c0147jA = a(jobParameters);
        if (c0147jA == null) {
            s.d().b(f1502e, "WorkSpec id not found!");
            return false;
        }
        synchronized (this.f1504b) {
            try {
                if (this.f1504b.containsKey(c0147jA)) {
                    s.d().a(f1502e, "Job is already being executed by SystemJobService: " + c0147jA);
                    return false;
                }
                s.d().a(f1502e, "onStartJob for " + c0147jA);
                this.f1504b.put(c0147jA, jobParameters);
                int i2 = Build.VERSION.SDK_INT;
                E.h hVar = new E.h();
                if (b0.c.b(jobParameters) != null) {
                    hVar.f128d = Arrays.asList(b0.c.b(jobParameters));
                }
                if (b0.c.a(jobParameters) != null) {
                    hVar.f127c = Arrays.asList(b0.c.a(jobParameters));
                }
                if (i2 >= 28) {
                    hVar.f129e = d.a(jobParameters);
                }
                C0156s c0156s = this.f1506d;
                ((InterfaceC0188a) c0156s.f1943b).a(new RunnableC0057e((h) c0156s.f1942a, this.f1505c.h(c0147jA), hVar));
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        boolean zContains;
        if (this.f1503a == null) {
            s.d().a(f1502e, "WorkManager is not initialized; requesting retry.");
            return true;
        }
        C0147j c0147jA = a(jobParameters);
        if (c0147jA == null) {
            s.d().b(f1502e, "WorkSpec id not found!");
            return false;
        }
        s.d().a(f1502e, "onStopJob for " + c0147jA);
        synchronized (this.f1504b) {
            this.f1504b.remove(c0147jA);
        }
        n nVarF = this.f1505c.f(c0147jA);
        if (nVarF != null) {
            int iA = Build.VERSION.SDK_INT >= 31 ? e.a(jobParameters) : -512;
            C0156s c0156s = this.f1506d;
            c0156s.getClass();
            c0156s.c(nVarF, iA);
        }
        h hVar = this.f1503a.h;
        String str = c0147jA.f1890a;
        synchronized (hVar.f724k) {
            zContains = hVar.f722i.contains(str);
        }
        return !zContains;
    }
}
