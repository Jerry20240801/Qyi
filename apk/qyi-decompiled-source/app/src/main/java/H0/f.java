package h0;

import A.o0;
import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.work.C0083a;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver;
import g0.AbstractC0143f;
import g0.C0141d;
import g0.C0145h;
import g0.C0146i;
import g0.C0147j;
import g0.C0151n;
import g0.C0153p;
import g0.C0154q;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class f implements Runnable {

    /* renamed from: f, reason: collision with root package name */
    public static final String f1954f = androidx.work.s.f("ForceStopRunnable");

    /* renamed from: g, reason: collision with root package name */
    public static final long f1955g = TimeUnit.DAYS.toMillis(3650);

    /* renamed from: b, reason: collision with root package name */
    public final Context f1956b;

    /* renamed from: c, reason: collision with root package name */
    public final Y.t f1957c;

    /* renamed from: d, reason: collision with root package name */
    public final i f1958d;

    /* renamed from: e, reason: collision with root package name */
    public int f1959e = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public f(Context context, Y.t tVar) {
        this.f1956b = context.getApplicationContext();
        this.f1957c = tVar;
        this.f1958d = tVar.f758i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void c(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        int i2 = Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728;
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable$BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i2);
        long jCurrentTimeMillis = System.currentTimeMillis() + f1955g;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis, broadcast);
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[GOTO]}, finally: {[GOTO, INVOKE] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Incorrect finally slice size: {[GOTO] complete}, expected: {[GOTO, INVOKE] complete} */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        boolean z2;
        int i2;
        PendingIntent broadcast;
        i iVar = this.f1958d;
        Y.t tVar = this.f1957c;
        WorkDatabase workDatabase = tVar.f755e;
        String str = b0.b.f1537f;
        Context context = this.f1956b;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        ArrayList arrayListC = b0.b.c(context, jobScheduler);
        C0146i c0146iQ = workDatabase.q();
        c0146iQ.getClass();
        N.m mVarA = N.m.a("SELECT DISTINCT work_spec_id FROM SystemIdInfo", 0);
        WorkDatabase workDatabase2 = (WorkDatabase) c0146iQ.f1886a;
        workDatabase2.b();
        Cursor cursorN = workDatabase2.n(mVarA, null);
        try {
            ArrayList arrayList = new ArrayList(cursorN.getCount());
            while (cursorN.moveToNext()) {
                arrayList.add(cursorN.isNull(0) ? null : cursorN.getString(0));
            }
            HashSet hashSet = new HashSet(arrayListC != null ? arrayListC.size() : 0);
            if (arrayListC != null && !arrayListC.isEmpty()) {
                Iterator it = arrayListC.iterator();
                while (it.hasNext()) {
                    JobInfo jobInfo = (JobInfo) it.next();
                    C0147j c0147jF = b0.b.f(jobInfo);
                    if (c0147jF != null) {
                        hashSet.add(c0147jF.f1890a);
                    } else {
                        b0.b.a(jobScheduler, jobInfo.getId());
                    }
                }
            }
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (!hashSet.contains((String) it2.next())) {
                        androidx.work.s.d().a(b0.b.f1537f, "Reconciling jobs");
                        z2 = true;
                        break;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
            if (z2) {
                workDatabase.c();
                try {
                    C0154q c0154qU = workDatabase.u();
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        c0154qU.k((String) it3.next(), -1L);
                    }
                    workDatabase.p();
                    workDatabase.k();
                } catch (Throwable th) {
                    throw th;
                }
            }
            workDatabase = tVar.f755e;
            C0154q c0154qU2 = workDatabase.u();
            C0151n c0151nT = workDatabase.t();
            workDatabase.c();
            try {
                ArrayList arrayListE = c0154qU2.e();
                boolean z3 = !arrayListE.isEmpty();
                if (z3) {
                    Iterator it4 = arrayListE.iterator();
                    while (it4.hasNext()) {
                        String str2 = ((C0153p) it4.next()).f1905a;
                        c0154qU2.o(str2, 1);
                        c0154qU2.p(str2, -512);
                        c0154qU2.k(str2, -1L);
                    }
                }
                WorkDatabase workDatabase3 = (WorkDatabase) c0151nT.f1898a;
                workDatabase3.b();
                C0145h c0145h = (C0145h) c0151nT.f1901d;
                S.i iVarA = c0145h.a();
                workDatabase3.c();
                try {
                    iVarA.b();
                    workDatabase3.p();
                    workDatabase3.k();
                    c0145h.p(iVarA);
                    workDatabase.p();
                    workDatabase.k();
                    boolean z4 = z3 || z2;
                    Long lB = tVar.f758i.f1964a.m().b("reschedule_needed");
                    String str3 = f1954f;
                    if (lB != null && lB.longValue() == 1) {
                        androidx.work.s.d().a(str3, "Rescheduling Workers.");
                        tVar.L();
                        i iVar2 = tVar.f758i;
                        iVar2.getClass();
                        iVar2.f1964a.m().c(new C0141d("reschedule_needed", 0L));
                        return;
                    }
                    try {
                        i2 = Build.VERSION.SDK_INT;
                        int i3 = i2 >= 31 ? 570425344 : 536870912;
                        Intent intent = new Intent();
                        intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable$BroadcastReceiver.class));
                        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
                        broadcast = PendingIntent.getBroadcast(context, -1, intent, i3);
                    } catch (IllegalArgumentException e2) {
                        e = e2;
                        if (androidx.work.s.d().f1525a <= 5) {
                            Log.w(str3, "Ignoring exception", e);
                        }
                        androidx.work.s.d().a(str3, "Application was force-stopped, rescheduling.");
                        tVar.L();
                        tVar.f754d.f1450c.getClass();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        iVar.getClass();
                        iVar.f1964a.m().c(new C0141d("last_force_stop_ms", Long.valueOf(jCurrentTimeMillis)));
                        return;
                    } catch (SecurityException e3) {
                        e = e3;
                        if (androidx.work.s.d().f1525a <= 5) {
                        }
                        androidx.work.s.d().a(str3, "Application was force-stopped, rescheduling.");
                        tVar.L();
                        tVar.f754d.f1450c.getClass();
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        iVar.getClass();
                        iVar.f1964a.m().c(new C0141d("last_force_stop_ms", Long.valueOf(jCurrentTimeMillis2)));
                        return;
                    }
                    if (i2 >= 30) {
                        if (broadcast != null) {
                            broadcast.cancel();
                        }
                        List historicalProcessExitReasons = ((ActivityManager) context.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                        if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                            Long lB2 = iVar.f1964a.m().b("last_force_stop_ms");
                            long jLongValue = lB2 != null ? lB2.longValue() : 0L;
                            for (int i4 = 0; i4 < historicalProcessExitReasons.size(); i4++) {
                                ApplicationExitInfo applicationExitInfoC = o0.c(historicalProcessExitReasons.get(i4));
                                if (applicationExitInfoC.getReason() == 10 && applicationExitInfoC.getTimestamp() >= jLongValue) {
                                    androidx.work.s.d().a(str3, "Application was force-stopped, rescheduling.");
                                    tVar.L();
                                    tVar.f754d.f1450c.getClass();
                                    long jCurrentTimeMillis22 = System.currentTimeMillis();
                                    iVar.getClass();
                                    iVar.f1964a.m().c(new C0141d("last_force_stop_ms", Long.valueOf(jCurrentTimeMillis22)));
                                    return;
                                }
                            }
                        }
                        if (z4) {
                            return;
                        }
                        androidx.work.s.d().a(str3, "Found unfinished work, scheduling it.");
                        Y.m.b(tVar.f754d, tVar.f755e, tVar.f757g);
                        return;
                    }
                    if (broadcast == null) {
                        c(context);
                        androidx.work.s.d().a(str3, "Application was force-stopped, rescheduling.");
                        tVar.L();
                        tVar.f754d.f1450c.getClass();
                        long jCurrentTimeMillis222 = System.currentTimeMillis();
                        iVar.getClass();
                        iVar.f1964a.m().c(new C0141d("last_force_stop_ms", Long.valueOf(jCurrentTimeMillis222)));
                        return;
                    }
                    if (z4) {
                    }
                } catch (Throwable th2) {
                    workDatabase3.k();
                    c0145h.p(iVarA);
                    throw th2;
                }
            } finally {
                workDatabase.k();
            }
        } finally {
            cursorN.close();
            mVarA.b();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean b() {
        C0083a c0083a = this.f1957c.f754d;
        c0083a.getClass();
        boolean zIsEmpty = TextUtils.isEmpty(null);
        String str = f1954f;
        if (zIsEmpty) {
            androidx.work.s.d().a(str, "The default process name was not specified.");
            return true;
        }
        boolean zA = n.a(this.f1956b, c0083a);
        androidx.work.s.d().a(str, "Is default app process = " + zA);
        return zA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f1956b;
        String str = f1954f;
        Y.t tVar = this.f1957c;
        try {
            if (!b()) {
                return;
            }
            while (true) {
                try {
                    AbstractC0143f.t(context);
                    androidx.work.s.d().a(str, "Performing cleanup operations.");
                    try {
                        a();
                        return;
                    } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteTableLockedException e2) {
                        int i2 = this.f1959e + 1;
                        this.f1959e = i2;
                        if (i2 >= 3) {
                            String str2 = w.i.a(context) ? "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store." : "WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot";
                            androidx.work.s.d().c(str, str2, e2);
                            IllegalStateException illegalStateException = new IllegalStateException(str2, e2);
                            tVar.f754d.getClass();
                            throw illegalStateException;
                        }
                        long j2 = i2 * 300;
                        String str3 = "Retrying after " + j2;
                        if (androidx.work.s.d().f1525a <= 3) {
                            Log.d(str, str3, e2);
                        }
                        try {
                            Thread.sleep(this.f1959e * 300);
                        } catch (InterruptedException unused) {
                        }
                    }
                } catch (SQLiteException e3) {
                    androidx.work.s.d().b(str, "Unexpected SQLite exception during migrations");
                    IllegalStateException illegalStateException2 = new IllegalStateException("Unexpected SQLite exception during migrations", e3);
                    tVar.f754d.getClass();
                    throw illegalStateException2;
                }
            }
        } finally {
            tVar.K();
        }
    }
}
