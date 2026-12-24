package androidx.work.impl.workers;

import N.m;
import Y.t;
import a.AbstractC0052a;
import android.content.Context;
import android.database.Cursor;
import androidx.work.C0086d;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.h;
import androidx.work.impl.WorkDatabase;
import androidx.work.p;
import androidx.work.q;
import androidx.work.s;
import g0.AbstractC0143f;
import g0.C0146i;
import g0.C0149l;
import g0.C0153p;
import g0.C0154q;
import g0.C0156s;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import k0.AbstractC0246b;
import z0.i;

/* loaded from: classes.dex */
public final class DiagnosticsWorker extends Worker {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        i.e(context, "context");
        i.e(workerParameters, "parameters");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.work.Worker
    public final q doWork() throws Throwable {
        m mVar;
        C0146i c0146i;
        C0149l c0149l;
        C0156s c0156s;
        int i2;
        boolean z2;
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        boolean z5;
        int i6;
        boolean z6;
        t tVarJ = t.J(getApplicationContext());
        WorkDatabase workDatabase = tVarJ.f755e;
        i.d(workDatabase, "workManager.workDatabase");
        C0154q c0154qU = workDatabase.u();
        C0149l c0149lS = workDatabase.s();
        C0156s c0156sV = workDatabase.v();
        C0146i c0146iQ = workDatabase.q();
        tVarJ.f754d.f1450c.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L);
        c0154qU.getClass();
        m mVarA = m.a("SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC", 1);
        mVarA.j(1, jCurrentTimeMillis);
        WorkDatabase workDatabase2 = c0154qU.f1927a;
        workDatabase2.b();
        Cursor cursorN = workDatabase2.n(mVarA, null);
        try {
            int iL = AbstractC0052a.l(cursorN, "id");
            int iL2 = AbstractC0052a.l(cursorN, "state");
            int iL3 = AbstractC0052a.l(cursorN, "worker_class_name");
            int iL4 = AbstractC0052a.l(cursorN, "input_merger_class_name");
            int iL5 = AbstractC0052a.l(cursorN, "input");
            int iL6 = AbstractC0052a.l(cursorN, "output");
            int iL7 = AbstractC0052a.l(cursorN, "initial_delay");
            int iL8 = AbstractC0052a.l(cursorN, "interval_duration");
            int iL9 = AbstractC0052a.l(cursorN, "flex_duration");
            int iL10 = AbstractC0052a.l(cursorN, "run_attempt_count");
            int iL11 = AbstractC0052a.l(cursorN, "backoff_policy");
            int iL12 = AbstractC0052a.l(cursorN, "backoff_delay_duration");
            int iL13 = AbstractC0052a.l(cursorN, "last_enqueue_time");
            int iL14 = AbstractC0052a.l(cursorN, "minimum_retention_duration");
            mVar = mVarA;
            try {
                int iL15 = AbstractC0052a.l(cursorN, "schedule_requested_at");
                int iL16 = AbstractC0052a.l(cursorN, "run_in_foreground");
                int iL17 = AbstractC0052a.l(cursorN, "out_of_quota_policy");
                int iL18 = AbstractC0052a.l(cursorN, "period_count");
                int iL19 = AbstractC0052a.l(cursorN, "generation");
                int iL20 = AbstractC0052a.l(cursorN, "next_schedule_time_override");
                int iL21 = AbstractC0052a.l(cursorN, "next_schedule_time_override_generation");
                int iL22 = AbstractC0052a.l(cursorN, "stop_reason");
                int iL23 = AbstractC0052a.l(cursorN, "required_network_type");
                int iL24 = AbstractC0052a.l(cursorN, "requires_charging");
                int iL25 = AbstractC0052a.l(cursorN, "requires_device_idle");
                int iL26 = AbstractC0052a.l(cursorN, "requires_battery_not_low");
                int iL27 = AbstractC0052a.l(cursorN, "requires_storage_not_low");
                int iL28 = AbstractC0052a.l(cursorN, "trigger_content_update_delay");
                int iL29 = AbstractC0052a.l(cursorN, "trigger_max_content_delay");
                int iL30 = AbstractC0052a.l(cursorN, "content_uri_triggers");
                int i7 = iL14;
                ArrayList arrayList = new ArrayList(cursorN.getCount());
                while (cursorN.moveToNext()) {
                    String string = cursorN.isNull(iL) ? null : cursorN.getString(iL);
                    int iS = AbstractC0143f.s(cursorN.getInt(iL2));
                    String string2 = cursorN.isNull(iL3) ? null : cursorN.getString(iL3);
                    String string3 = cursorN.isNull(iL4) ? null : cursorN.getString(iL4);
                    h hVarA = h.a(cursorN.isNull(iL5) ? null : cursorN.getBlob(iL5));
                    h hVarA2 = h.a(cursorN.isNull(iL6) ? null : cursorN.getBlob(iL6));
                    long j2 = cursorN.getLong(iL7);
                    long j3 = cursorN.getLong(iL8);
                    long j4 = cursorN.getLong(iL9);
                    int i8 = cursorN.getInt(iL10);
                    int iP = AbstractC0143f.p(cursorN.getInt(iL11));
                    long j5 = cursorN.getLong(iL12);
                    long j6 = cursorN.getLong(iL13);
                    int i9 = i7;
                    long j7 = cursorN.getLong(i9);
                    int i10 = iL;
                    int i11 = iL15;
                    long j8 = cursorN.getLong(i11);
                    iL15 = i11;
                    int i12 = iL16;
                    if (cursorN.getInt(i12) != 0) {
                        iL16 = i12;
                        i2 = iL17;
                        z2 = true;
                    } else {
                        iL16 = i12;
                        i2 = iL17;
                        z2 = false;
                    }
                    int iR = AbstractC0143f.r(cursorN.getInt(i2));
                    iL17 = i2;
                    int i13 = iL18;
                    int i14 = cursorN.getInt(i13);
                    iL18 = i13;
                    int i15 = iL19;
                    int i16 = cursorN.getInt(i15);
                    iL19 = i15;
                    int i17 = iL20;
                    long j9 = cursorN.getLong(i17);
                    iL20 = i17;
                    int i18 = iL21;
                    int i19 = cursorN.getInt(i18);
                    iL21 = i18;
                    int i20 = iL22;
                    int i21 = cursorN.getInt(i20);
                    iL22 = i20;
                    int i22 = iL23;
                    int iQ = AbstractC0143f.q(cursorN.getInt(i22));
                    iL23 = i22;
                    int i23 = iL24;
                    if (cursorN.getInt(i23) != 0) {
                        iL24 = i23;
                        i3 = iL25;
                        z3 = true;
                    } else {
                        iL24 = i23;
                        i3 = iL25;
                        z3 = false;
                    }
                    if (cursorN.getInt(i3) != 0) {
                        iL25 = i3;
                        i4 = iL26;
                        z4 = true;
                    } else {
                        iL25 = i3;
                        i4 = iL26;
                        z4 = false;
                    }
                    if (cursorN.getInt(i4) != 0) {
                        iL26 = i4;
                        i5 = iL27;
                        z5 = true;
                    } else {
                        iL26 = i4;
                        i5 = iL27;
                        z5 = false;
                    }
                    if (cursorN.getInt(i5) != 0) {
                        iL27 = i5;
                        i6 = iL28;
                        z6 = true;
                    } else {
                        iL27 = i5;
                        i6 = iL28;
                        z6 = false;
                    }
                    long j10 = cursorN.getLong(i6);
                    iL28 = i6;
                    int i24 = iL29;
                    long j11 = cursorN.getLong(i24);
                    iL29 = i24;
                    int i25 = iL30;
                    iL30 = i25;
                    arrayList.add(new C0153p(string, iS, string2, string3, hVarA, hVarA2, j2, j3, j4, new C0086d(iQ, z3, z4, z5, z6, j10, j11, AbstractC0143f.d(cursorN.isNull(i25) ? null : cursorN.getBlob(i25))), i8, iP, j5, j6, j7, j8, z2, iR, i14, i16, j9, i19, i21));
                    iL = i10;
                    i7 = i9;
                }
                cursorN.close();
                mVar.b();
                ArrayList arrayListE = c0154qU.e();
                ArrayList arrayListB = c0154qU.b();
                if (!arrayList.isEmpty()) {
                    s sVarD = s.d();
                    String str = AbstractC0246b.f2594a;
                    sVarD.e(str, "Recently completed work:\n\n");
                    c0146i = c0146iQ;
                    c0149l = c0149lS;
                    c0156s = c0156sV;
                    s.d().e(str, AbstractC0246b.a(c0149l, c0156s, c0146i, arrayList));
                } else {
                    c0146i = c0146iQ;
                    c0149l = c0149lS;
                    c0156s = c0156sV;
                }
                if (!arrayListE.isEmpty()) {
                    s sVarD2 = s.d();
                    String str2 = AbstractC0246b.f2594a;
                    sVarD2.e(str2, "Running work:\n\n");
                    s.d().e(str2, AbstractC0246b.a(c0149l, c0156s, c0146i, arrayListE));
                }
                if (!arrayListB.isEmpty()) {
                    s sVarD3 = s.d();
                    String str3 = AbstractC0246b.f2594a;
                    sVarD3.e(str3, "Enqueued work:\n\n");
                    s.d().e(str3, AbstractC0246b.a(c0149l, c0156s, c0146i, arrayListB));
                }
                return new p(h.f1476c);
            } catch (Throwable th) {
                th = th;
                cursorN.close();
                mVar.b();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            mVar = mVarA;
        }
    }
}
