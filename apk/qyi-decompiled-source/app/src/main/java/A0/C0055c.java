package a0;

import Y.n;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.C;
import androidx.work.C0086d;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.s;
import androidx.work.t;
import g0.C0144g;
import g0.C0145h;
import g0.C0146i;
import g0.C0147j;
import g0.C0149l;
import g0.C0151n;
import g0.C0153p;
import g0.C0156s;
import j0.ExecutorC0189b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: a0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0055c implements Y.c {

    /* renamed from: f, reason: collision with root package name */
    public static final String f825f = s.f("CommandHandler");

    /* renamed from: a, reason: collision with root package name */
    public final Context f826a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f827b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final Object f828c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public final t f829d;

    /* renamed from: e, reason: collision with root package name */
    public final C0149l f830e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0055c(Context context, t tVar, C0149l c0149l) {
        this.f826a = context;
        this.f829d = tVar;
        this.f830e = c0149l;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static C0147j b(Intent intent) {
        return new C0147j(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void d(Intent intent, C0147j c0147j) {
        intent.putExtra("KEY_WORKSPEC_ID", c0147j.f1890a);
        intent.putExtra("KEY_WORKSPEC_GENERATION", c0147j.f1891b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Intent intent, int i2, l lVar) {
        List<n> listG;
        String action = intent.getAction();
        int i3 = 0;
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            s.d().a(f825f, "Handling constraints changed " + intent);
            f fVar = new f(this.f826a, this.f829d, i2, lVar);
            ArrayList arrayListF = lVar.f868e.f755e.u().f();
            String str = AbstractC0056d.f831a;
            Iterator it = arrayListF.iterator();
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = false;
            boolean z5 = false;
            while (it.hasNext()) {
                C0086d c0086d = ((C0153p) it.next()).f1913j;
                z2 |= c0086d.f1465d;
                z3 |= c0086d.f1463b;
                z4 |= c0086d.f1466e;
                z5 |= c0086d.f1462a != 1;
                if (z2 && z3 && z4 && z5) {
                    break;
                }
            }
            String str2 = ConstraintProxyUpdateReceiver.f1497a;
            Intent intent2 = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
            Context context = fVar.f837a;
            intent2.setComponent(new ComponentName(context, (Class<?>) ConstraintProxyUpdateReceiver.class));
            intent2.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z2).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z3).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z4).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", z5);
            context.sendBroadcast(intent2);
            ArrayList arrayList = new ArrayList(arrayListF.size());
            fVar.f838b.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator it2 = arrayListF.iterator();
            while (it2.hasNext()) {
                C0153p c0153p = (C0153p) it2.next();
                if (jCurrentTimeMillis >= c0153p.a() && (!c0153p.b() || fVar.f840d.x(c0153p))) {
                    arrayList.add(c0153p);
                }
            }
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                C0153p c0153p2 = (C0153p) it3.next();
                String str3 = c0153p2.f1905a;
                C0147j c0147jP = C.p(c0153p2);
                Intent intent3 = new Intent(context, (Class<?>) SystemAlarmService.class);
                intent3.setAction("ACTION_DELAY_MET");
                d(intent3, c0147jP);
                s.d().a(f.f836e, "Creating a delay_met command for workSpec with id (" + str3 + ")");
                ((ExecutorC0189b) ((C0151n) lVar.f865b).f1901d).execute(new j(lVar, intent3, fVar.f839c, i3));
            }
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            s.d().a(f825f, "Handling reschedule " + intent + ", " + i2);
            lVar.f868e.L();
            return;
        }
        Bundle extras = intent.getExtras();
        String[] strArr = {"KEY_WORKSPEC_ID"};
        if (extras == null || extras.isEmpty() || extras.get(strArr[0]) == null) {
            s.d().b(f825f, "Invalid request for " + action + " , requires KEY_WORKSPEC_ID .");
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            C0147j c0147jB = b(intent);
            String str4 = f825f;
            s.d().a(str4, "Handling schedule work for " + c0147jB);
            WorkDatabase workDatabase = lVar.f868e.f755e;
            workDatabase.c();
            try {
                C0153p c0153pI = workDatabase.u().i(c0147jB.f1890a);
                if (c0153pI == null) {
                    s.d().g(str4, "Skipping scheduling " + c0147jB + " because it's no longer in the DB");
                } else if (I0.a.a(c0153pI.f1906b)) {
                    s.d().g(str4, "Skipping scheduling " + c0147jB + "because it is finished.");
                } else {
                    long jA = c0153pI.a();
                    boolean zB = c0153pI.b();
                    Context context2 = this.f826a;
                    if (zB) {
                        s.d().a(str4, "Opportunistically setting an alarm for " + c0147jB + "at " + jA);
                        AbstractC0054b.b(context2, workDatabase, c0147jB, jA);
                        Intent intent4 = new Intent(context2, (Class<?>) SystemAlarmService.class);
                        intent4.setAction("ACTION_CONSTRAINTS_CHANGED");
                        ((ExecutorC0189b) ((C0151n) lVar.f865b).f1901d).execute(new j(lVar, intent4, i2, i3));
                    } else {
                        s.d().a(str4, "Setting up Alarms for " + c0147jB + "at " + jA);
                        AbstractC0054b.b(context2, workDatabase, c0147jB, jA);
                    }
                    workDatabase.p();
                }
                return;
            } finally {
                workDatabase.k();
            }
        }
        if ("ACTION_DELAY_MET".equals(action)) {
            synchronized (this.f828c) {
                try {
                    C0147j c0147jB2 = b(intent);
                    s sVarD = s.d();
                    String str5 = f825f;
                    sVarD.a(str5, "Handing delay met for " + c0147jB2);
                    if (this.f827b.containsKey(c0147jB2)) {
                        s.d().a(str5, "WorkSpec " + c0147jB2 + " is is already being handled for ACTION_DELAY_MET");
                    } else {
                        h hVar = new h(this.f826a, i2, lVar, this.f830e.h(c0147jB2));
                        this.f827b.put(c0147jB2, hVar);
                        hVar.e();
                    }
                } finally {
                }
            }
            return;
        }
        if (!"ACTION_STOP_WORK".equals(action)) {
            if (!"ACTION_EXECUTION_COMPLETED".equals(action)) {
                s.d().g(f825f, "Ignoring intent " + intent);
                return;
            }
            C0147j c0147jB3 = b(intent);
            boolean z6 = intent.getExtras().getBoolean("KEY_NEEDS_RESCHEDULE");
            s.d().a(f825f, "Handling onExecutionCompleted " + intent + ", " + i2);
            c(c0147jB3, z6);
            return;
        }
        Bundle extras2 = intent.getExtras();
        String string = extras2.getString("KEY_WORKSPEC_ID");
        boolean zContainsKey = extras2.containsKey("KEY_WORKSPEC_GENERATION");
        C0149l c0149l = this.f830e;
        if (zContainsKey) {
            int i4 = extras2.getInt("KEY_WORKSPEC_GENERATION");
            ArrayList arrayList2 = new ArrayList(1);
            n nVarF = c0149l.f(new C0147j(string, i4));
            listG = arrayList2;
            if (nVarF != null) {
                arrayList2.add(nVarF);
                listG = arrayList2;
            }
        } else {
            listG = c0149l.g(string);
        }
        for (n nVar : listG) {
            s.d().a(f825f, "Handing stopWork work for " + string);
            C0156s c0156s = lVar.f872j;
            c0156s.getClass();
            z0.i.e(nVar, "workSpecId");
            c0156s.c(nVar, -512);
            WorkDatabase workDatabase2 = lVar.f868e.f755e;
            String str6 = AbstractC0054b.f824a;
            C0146i c0146iQ = workDatabase2.q();
            C0147j c0147j = nVar.f736a;
            C0144g c0144gF = c0146iQ.f(c0147j);
            if (c0144gF != null) {
                AbstractC0054b.a(this.f826a, c0147j, c0144gF.f1884c);
                s.d().a(AbstractC0054b.f824a, "Removing SystemIdInfo for workSpecId (" + c0147j + ")");
                WorkDatabase workDatabase3 = (WorkDatabase) c0146iQ.f1886a;
                workDatabase3.b();
                C0145h c0145h = (C0145h) c0146iQ.f1888c;
                S.i iVarA = c0145h.a();
                String str7 = c0147j.f1890a;
                if (str7 == null) {
                    iVarA.d(1);
                } else {
                    iVarA.e(str7, 1);
                }
                iVarA.j(2, c0147j.f1891b);
                workDatabase3.c();
                try {
                    iVarA.b();
                    workDatabase3.p();
                } finally {
                    workDatabase3.k();
                    c0145h.p(iVarA);
                }
            }
            lVar.c(c0147j, false);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // Y.c
    public final void c(C0147j c0147j, boolean z2) {
        synchronized (this.f828c) {
            try {
                h hVar = (h) this.f827b.remove(c0147j);
                this.f830e.f(c0147j);
                if (hVar != null) {
                    hVar.f(z2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
