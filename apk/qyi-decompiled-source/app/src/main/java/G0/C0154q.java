package g0;

import a.AbstractC0052a;
import android.database.Cursor;
import androidx.work.C0086d;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;

/* renamed from: g0.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0154q {

    /* renamed from: a, reason: collision with root package name */
    public final WorkDatabase f1927a;

    /* renamed from: b, reason: collision with root package name */
    public final C0139b f1928b;

    /* renamed from: c, reason: collision with root package name */
    public final C0145h f1929c;

    /* renamed from: d, reason: collision with root package name */
    public final C0145h f1930d;

    /* renamed from: e, reason: collision with root package name */
    public final C0145h f1931e;

    /* renamed from: f, reason: collision with root package name */
    public final C0145h f1932f;

    /* renamed from: g, reason: collision with root package name */
    public final C0145h f1933g;
    public final C0145h h;

    /* renamed from: i, reason: collision with root package name */
    public final C0145h f1934i;

    /* renamed from: j, reason: collision with root package name */
    public final C0145h f1935j;

    /* renamed from: k, reason: collision with root package name */
    public final C0145h f1936k;

    /* renamed from: l, reason: collision with root package name */
    public final C0145h f1937l;

    /* renamed from: m, reason: collision with root package name */
    public final C0145h f1938m;

    /* renamed from: n, reason: collision with root package name */
    public final C0145h f1939n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0154q(WorkDatabase workDatabase) {
        this.f1927a = workDatabase;
        this.f1928b = new C0139b(workDatabase, 5);
        new C0145h(workDatabase, 12);
        this.f1929c = new C0145h(workDatabase, 13);
        this.f1930d = new C0145h(workDatabase, 14);
        this.f1931e = new C0145h(workDatabase, 15);
        this.f1932f = new C0145h(workDatabase, 16);
        this.f1933g = new C0145h(workDatabase, 17);
        this.h = new C0145h(workDatabase, 18);
        this.f1934i = new C0145h(workDatabase, 19);
        this.f1935j = new C0145h(workDatabase, 4);
        new C0145h(workDatabase, 5);
        this.f1936k = new C0145h(workDatabase, 6);
        this.f1937l = new C0145h(workDatabase, 7);
        this.f1938m = new C0145h(workDatabase, 8);
        new C0145h(workDatabase, 9);
        new C0145h(workDatabase, 10);
        this.f1939n = new C0145h(workDatabase, 11);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(String str) {
        WorkDatabase workDatabase = this.f1927a;
        workDatabase.b();
        C0145h c0145h = this.f1929c;
        S.i iVarA = c0145h.a();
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
    public final ArrayList b() throws Throwable {
        N.m mVar;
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
        N.m mVarA = N.m.a("SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?", 1);
        mVarA.j(1, 200);
        WorkDatabase workDatabase = this.f1927a;
        workDatabase.b();
        Cursor cursorN = workDatabase.n(mVarA, null);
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
                    androidx.work.h hVarA = androidx.work.h.a(cursorN.isNull(iL5) ? null : cursorN.getBlob(iL5));
                    androidx.work.h hVarA2 = androidx.work.h.a(cursorN.isNull(iL6) ? null : cursorN.getBlob(iL6));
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
                return arrayList;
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

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ArrayList c(int i2) throws Throwable {
        N.m mVar;
        int i3;
        boolean z2;
        int i4;
        boolean z3;
        int i5;
        boolean z4;
        int i6;
        boolean z5;
        int i7;
        boolean z6;
        N.m mVarA = N.m.a("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))", 1);
        mVarA.j(1, i2);
        WorkDatabase workDatabase = this.f1927a;
        workDatabase.b();
        Cursor cursorN = workDatabase.n(mVarA, null);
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
                int i8 = iL14;
                ArrayList arrayList = new ArrayList(cursorN.getCount());
                while (cursorN.moveToNext()) {
                    String string = cursorN.isNull(iL) ? null : cursorN.getString(iL);
                    int iS = AbstractC0143f.s(cursorN.getInt(iL2));
                    String string2 = cursorN.isNull(iL3) ? null : cursorN.getString(iL3);
                    String string3 = cursorN.isNull(iL4) ? null : cursorN.getString(iL4);
                    androidx.work.h hVarA = androidx.work.h.a(cursorN.isNull(iL5) ? null : cursorN.getBlob(iL5));
                    androidx.work.h hVarA2 = androidx.work.h.a(cursorN.isNull(iL6) ? null : cursorN.getBlob(iL6));
                    long j2 = cursorN.getLong(iL7);
                    long j3 = cursorN.getLong(iL8);
                    long j4 = cursorN.getLong(iL9);
                    int i9 = cursorN.getInt(iL10);
                    int iP = AbstractC0143f.p(cursorN.getInt(iL11));
                    long j5 = cursorN.getLong(iL12);
                    long j6 = cursorN.getLong(iL13);
                    int i10 = i8;
                    long j7 = cursorN.getLong(i10);
                    int i11 = iL;
                    int i12 = iL15;
                    long j8 = cursorN.getLong(i12);
                    iL15 = i12;
                    int i13 = iL16;
                    if (cursorN.getInt(i13) != 0) {
                        iL16 = i13;
                        i3 = iL17;
                        z2 = true;
                    } else {
                        iL16 = i13;
                        i3 = iL17;
                        z2 = false;
                    }
                    int iR = AbstractC0143f.r(cursorN.getInt(i3));
                    iL17 = i3;
                    int i14 = iL18;
                    int i15 = cursorN.getInt(i14);
                    iL18 = i14;
                    int i16 = iL19;
                    int i17 = cursorN.getInt(i16);
                    iL19 = i16;
                    int i18 = iL20;
                    long j9 = cursorN.getLong(i18);
                    iL20 = i18;
                    int i19 = iL21;
                    int i20 = cursorN.getInt(i19);
                    iL21 = i19;
                    int i21 = iL22;
                    int i22 = cursorN.getInt(i21);
                    iL22 = i21;
                    int i23 = iL23;
                    int iQ = AbstractC0143f.q(cursorN.getInt(i23));
                    iL23 = i23;
                    int i24 = iL24;
                    if (cursorN.getInt(i24) != 0) {
                        iL24 = i24;
                        i4 = iL25;
                        z3 = true;
                    } else {
                        iL24 = i24;
                        i4 = iL25;
                        z3 = false;
                    }
                    if (cursorN.getInt(i4) != 0) {
                        iL25 = i4;
                        i5 = iL26;
                        z4 = true;
                    } else {
                        iL25 = i4;
                        i5 = iL26;
                        z4 = false;
                    }
                    if (cursorN.getInt(i5) != 0) {
                        iL26 = i5;
                        i6 = iL27;
                        z5 = true;
                    } else {
                        iL26 = i5;
                        i6 = iL27;
                        z5 = false;
                    }
                    if (cursorN.getInt(i6) != 0) {
                        iL27 = i6;
                        i7 = iL28;
                        z6 = true;
                    } else {
                        iL27 = i6;
                        i7 = iL28;
                        z6 = false;
                    }
                    long j10 = cursorN.getLong(i7);
                    iL28 = i7;
                    int i25 = iL29;
                    long j11 = cursorN.getLong(i25);
                    iL29 = i25;
                    int i26 = iL30;
                    iL30 = i26;
                    arrayList.add(new C0153p(string, iS, string2, string3, hVarA, hVarA2, j2, j3, j4, new C0086d(iQ, z3, z4, z5, z6, j10, j11, AbstractC0143f.d(cursorN.isNull(i26) ? null : cursorN.getBlob(i26))), i9, iP, j5, j6, j7, j8, z2, iR, i15, i17, j9, i20, i22));
                    iL = i11;
                    i8 = i10;
                }
                cursorN.close();
                mVar.b();
                return arrayList;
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

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ArrayList d() throws Throwable {
        N.m mVar;
        int iL;
        int iL2;
        int iL3;
        int iL4;
        int iL5;
        int iL6;
        int iL7;
        int iL8;
        int iL9;
        int iL10;
        int iL11;
        int iL12;
        int iL13;
        int iL14;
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
        N.m mVarA = N.m.a("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time", 0);
        WorkDatabase workDatabase = this.f1927a;
        workDatabase.b();
        Cursor cursorN = workDatabase.n(mVarA, null);
        try {
            iL = AbstractC0052a.l(cursorN, "id");
            iL2 = AbstractC0052a.l(cursorN, "state");
            iL3 = AbstractC0052a.l(cursorN, "worker_class_name");
            iL4 = AbstractC0052a.l(cursorN, "input_merger_class_name");
            iL5 = AbstractC0052a.l(cursorN, "input");
            iL6 = AbstractC0052a.l(cursorN, "output");
            iL7 = AbstractC0052a.l(cursorN, "initial_delay");
            iL8 = AbstractC0052a.l(cursorN, "interval_duration");
            iL9 = AbstractC0052a.l(cursorN, "flex_duration");
            iL10 = AbstractC0052a.l(cursorN, "run_attempt_count");
            iL11 = AbstractC0052a.l(cursorN, "backoff_policy");
            iL12 = AbstractC0052a.l(cursorN, "backoff_delay_duration");
            iL13 = AbstractC0052a.l(cursorN, "last_enqueue_time");
            iL14 = AbstractC0052a.l(cursorN, "minimum_retention_duration");
            mVar = mVarA;
        } catch (Throwable th) {
            th = th;
            mVar = mVarA;
        }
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
                androidx.work.h hVarA = androidx.work.h.a(cursorN.isNull(iL5) ? null : cursorN.getBlob(iL5));
                androidx.work.h hVarA2 = androidx.work.h.a(cursorN.isNull(iL6) ? null : cursorN.getBlob(iL6));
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
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursorN.close();
            mVar.b();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ArrayList e() throws Throwable {
        N.m mVar;
        int iL;
        int iL2;
        int iL3;
        int iL4;
        int iL5;
        int iL6;
        int iL7;
        int iL8;
        int iL9;
        int iL10;
        int iL11;
        int iL12;
        int iL13;
        int iL14;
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
        N.m mVarA = N.m.a("SELECT * FROM workspec WHERE state=1", 0);
        WorkDatabase workDatabase = this.f1927a;
        workDatabase.b();
        Cursor cursorN = workDatabase.n(mVarA, null);
        try {
            iL = AbstractC0052a.l(cursorN, "id");
            iL2 = AbstractC0052a.l(cursorN, "state");
            iL3 = AbstractC0052a.l(cursorN, "worker_class_name");
            iL4 = AbstractC0052a.l(cursorN, "input_merger_class_name");
            iL5 = AbstractC0052a.l(cursorN, "input");
            iL6 = AbstractC0052a.l(cursorN, "output");
            iL7 = AbstractC0052a.l(cursorN, "initial_delay");
            iL8 = AbstractC0052a.l(cursorN, "interval_duration");
            iL9 = AbstractC0052a.l(cursorN, "flex_duration");
            iL10 = AbstractC0052a.l(cursorN, "run_attempt_count");
            iL11 = AbstractC0052a.l(cursorN, "backoff_policy");
            iL12 = AbstractC0052a.l(cursorN, "backoff_delay_duration");
            iL13 = AbstractC0052a.l(cursorN, "last_enqueue_time");
            iL14 = AbstractC0052a.l(cursorN, "minimum_retention_duration");
            mVar = mVarA;
        } catch (Throwable th) {
            th = th;
            mVar = mVarA;
        }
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
                androidx.work.h hVarA = androidx.work.h.a(cursorN.isNull(iL5) ? null : cursorN.getBlob(iL5));
                androidx.work.h hVarA2 = androidx.work.h.a(cursorN.isNull(iL6) ? null : cursorN.getBlob(iL6));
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
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursorN.close();
            mVar.b();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ArrayList f() {
        N.m mVar;
        int iL;
        int iL2;
        int iL3;
        int iL4;
        int iL5;
        int iL6;
        int iL7;
        int iL8;
        int iL9;
        int iL10;
        int iL11;
        int iL12;
        int iL13;
        int iL14;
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
        N.m mVarA = N.m.a("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1", 0);
        WorkDatabase workDatabase = this.f1927a;
        workDatabase.b();
        Cursor cursorN = workDatabase.n(mVarA, null);
        try {
            iL = AbstractC0052a.l(cursorN, "id");
            iL2 = AbstractC0052a.l(cursorN, "state");
            iL3 = AbstractC0052a.l(cursorN, "worker_class_name");
            iL4 = AbstractC0052a.l(cursorN, "input_merger_class_name");
            iL5 = AbstractC0052a.l(cursorN, "input");
            iL6 = AbstractC0052a.l(cursorN, "output");
            iL7 = AbstractC0052a.l(cursorN, "initial_delay");
            iL8 = AbstractC0052a.l(cursorN, "interval_duration");
            iL9 = AbstractC0052a.l(cursorN, "flex_duration");
            iL10 = AbstractC0052a.l(cursorN, "run_attempt_count");
            iL11 = AbstractC0052a.l(cursorN, "backoff_policy");
            iL12 = AbstractC0052a.l(cursorN, "backoff_delay_duration");
            iL13 = AbstractC0052a.l(cursorN, "last_enqueue_time");
            iL14 = AbstractC0052a.l(cursorN, "minimum_retention_duration");
            mVar = mVarA;
        } catch (Throwable th) {
            th = th;
            mVar = mVarA;
        }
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
                androidx.work.h hVarA = androidx.work.h.a(cursorN.isNull(iL5) ? null : cursorN.getBlob(iL5));
                androidx.work.h hVarA2 = androidx.work.h.a(cursorN.isNull(iL6) ? null : cursorN.getBlob(iL6));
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
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursorN.close();
            mVar.b();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int g(String str) {
        N.m mVarA = N.m.a("SELECT state FROM workspec WHERE id=?", 1);
        if (str == null) {
            mVarA.d(1);
        } else {
            mVarA.e(str, 1);
        }
        WorkDatabase workDatabase = this.f1927a;
        workDatabase.b();
        Integer numValueOf = null;
        Cursor cursorN = workDatabase.n(mVarA, null);
        try {
            int iS = 0;
            if (cursorN.moveToFirst()) {
                if (!cursorN.isNull(0)) {
                    numValueOf = Integer.valueOf(cursorN.getInt(0));
                }
                if (numValueOf != null) {
                    iS = AbstractC0143f.s(numValueOf.intValue());
                }
            }
            return iS;
        } finally {
            cursorN.close();
            mVarA.b();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ArrayList h(String str) {
        N.m mVarA = N.m.a("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            mVarA.d(1);
        } else {
            mVarA.e(str, 1);
        }
        WorkDatabase workDatabase = this.f1927a;
        workDatabase.b();
        Cursor cursorN = workDatabase.n(mVarA, null);
        try {
            ArrayList arrayList = new ArrayList(cursorN.getCount());
            while (cursorN.moveToNext()) {
                arrayList.add(cursorN.isNull(0) ? null : cursorN.getString(0));
            }
            return arrayList;
        } finally {
            cursorN.close();
            mVarA.b();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final C0153p i(String str) {
        N.m mVar;
        C0153p c0153p;
        boolean z2;
        int i2;
        boolean z3;
        int i3;
        boolean z4;
        int i4;
        boolean z5;
        int i5;
        boolean z6;
        int i6;
        N.m mVarA = N.m.a("SELECT * FROM workspec WHERE id=?", 1);
        if (str == null) {
            mVarA.d(1);
        } else {
            mVarA.e(str, 1);
        }
        WorkDatabase workDatabase = this.f1927a;
        workDatabase.b();
        Cursor cursorN = workDatabase.n(mVarA, null);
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
                if (cursorN.moveToFirst()) {
                    String string = cursorN.isNull(iL) ? null : cursorN.getString(iL);
                    int iS = AbstractC0143f.s(cursorN.getInt(iL2));
                    String string2 = cursorN.isNull(iL3) ? null : cursorN.getString(iL3);
                    String string3 = cursorN.isNull(iL4) ? null : cursorN.getString(iL4);
                    androidx.work.h hVarA = androidx.work.h.a(cursorN.isNull(iL5) ? null : cursorN.getBlob(iL5));
                    androidx.work.h hVarA2 = androidx.work.h.a(cursorN.isNull(iL6) ? null : cursorN.getBlob(iL6));
                    long j2 = cursorN.getLong(iL7);
                    long j3 = cursorN.getLong(iL8);
                    long j4 = cursorN.getLong(iL9);
                    int i7 = cursorN.getInt(iL10);
                    int iP = AbstractC0143f.p(cursorN.getInt(iL11));
                    long j5 = cursorN.getLong(iL12);
                    long j6 = cursorN.getLong(iL13);
                    long j7 = cursorN.getLong(iL14);
                    long j8 = cursorN.getLong(iL15);
                    if (cursorN.getInt(iL16) != 0) {
                        i2 = iL17;
                        z2 = true;
                    } else {
                        z2 = false;
                        i2 = iL17;
                    }
                    int iR = AbstractC0143f.r(cursorN.getInt(i2));
                    int i8 = cursorN.getInt(iL18);
                    int i9 = cursorN.getInt(iL19);
                    long j9 = cursorN.getLong(iL20);
                    int i10 = cursorN.getInt(iL21);
                    int i11 = cursorN.getInt(iL22);
                    int iQ = AbstractC0143f.q(cursorN.getInt(iL23));
                    if (cursorN.getInt(iL24) != 0) {
                        i3 = iL25;
                        z3 = true;
                    } else {
                        z3 = false;
                        i3 = iL25;
                    }
                    if (cursorN.getInt(i3) != 0) {
                        i4 = iL26;
                        z4 = true;
                    } else {
                        z4 = false;
                        i4 = iL26;
                    }
                    if (cursorN.getInt(i4) != 0) {
                        i5 = iL27;
                        z5 = true;
                    } else {
                        z5 = false;
                        i5 = iL27;
                    }
                    if (cursorN.getInt(i5) != 0) {
                        i6 = iL28;
                        z6 = true;
                    } else {
                        z6 = false;
                        i6 = iL28;
                    }
                    c0153p = new C0153p(string, iS, string2, string3, hVarA, hVarA2, j2, j3, j4, new C0086d(iQ, z3, z4, z5, z6, cursorN.getLong(i6), cursorN.getLong(iL29), AbstractC0143f.d(cursorN.isNull(iL30) ? null : cursorN.getBlob(iL30))), i7, iP, j5, j6, j7, j8, z2, iR, i8, i9, j9, i10, i11);
                } else {
                    c0153p = null;
                }
                cursorN.close();
                mVar.b();
                return c0153p;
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

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ArrayList j(String str) {
        N.m mVarA = N.m.a("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            mVarA.d(1);
        } else {
            mVarA.e(str, 1);
        }
        WorkDatabase workDatabase = this.f1927a;
        workDatabase.b();
        Cursor cursorN = workDatabase.n(mVarA, null);
        try {
            ArrayList arrayList = new ArrayList(cursorN.getCount());
            while (cursorN.moveToNext()) {
                String string = cursorN.isNull(0) ? null : cursorN.getString(0);
                int iS = AbstractC0143f.s(cursorN.getInt(1));
                z0.i.e(string, "id");
                C0152o c0152o = new C0152o();
                c0152o.f1902a = string;
                c0152o.f1903b = iS;
                arrayList.add(c0152o);
            }
            return arrayList;
        } finally {
            cursorN.close();
            mVarA.b();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(String str, long j2) {
        WorkDatabase workDatabase = this.f1927a;
        workDatabase.b();
        C0145h c0145h = this.f1937l;
        S.i iVarA = c0145h.a();
        iVarA.j(1, j2);
        if (str == null) {
            iVarA.d(2);
        } else {
            iVarA.e(str, 2);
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
    public final void l(String str, int i2) {
        WorkDatabase workDatabase = this.f1927a;
        workDatabase.b();
        C0145h c0145h = this.f1936k;
        S.i iVarA = c0145h.a();
        if (str == null) {
            iVarA.d(1);
        } else {
            iVarA.e(str, 1);
        }
        iVarA.j(2, i2);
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
    public final void m(String str, long j2) {
        WorkDatabase workDatabase = this.f1927a;
        workDatabase.b();
        C0145h c0145h = this.h;
        S.i iVarA = c0145h.a();
        iVarA.j(1, j2);
        if (str == null) {
            iVarA.d(2);
        } else {
            iVarA.e(str, 2);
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
    public final void n(String str, androidx.work.h hVar) throws Throwable {
        WorkDatabase workDatabase = this.f1927a;
        workDatabase.b();
        C0145h c0145h = this.f1933g;
        S.i iVarA = c0145h.a();
        byte[] bArrB = androidx.work.h.b(hVar);
        if (bArrB == null) {
            iVarA.d(1);
        } else {
            iVarA.c(1, bArrB);
        }
        if (str == null) {
            iVarA.d(2);
        } else {
            iVarA.e(str, 2);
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
    public final void o(String str, int i2) {
        WorkDatabase workDatabase = this.f1927a;
        workDatabase.b();
        C0145h c0145h = this.f1930d;
        S.i iVarA = c0145h.a();
        iVarA.j(1, AbstractC0143f.B(i2));
        if (str == null) {
            iVarA.d(2);
        } else {
            iVarA.e(str, 2);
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
    public final void p(String str, int i2) {
        WorkDatabase workDatabase = this.f1927a;
        workDatabase.b();
        C0145h c0145h = this.f1939n;
        S.i iVarA = c0145h.a();
        iVarA.j(1, i2);
        if (str == null) {
            iVarA.d(2);
        } else {
            iVarA.e(str, 2);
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
}
