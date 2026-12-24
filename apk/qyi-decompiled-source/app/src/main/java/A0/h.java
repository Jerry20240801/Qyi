package a0;

import A.C0003d;
import G0.I;
import G0.InterfaceC0035k;
import G0.X;
import Y.n;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.s;
import c0.AbstractC0097c;
import c0.C0095a;
import g.ExecutorC0137o;
import g0.C0147j;
import g0.C0151n;
import g0.C0153p;
import h0.p;
import h0.w;
import h0.x;
import h0.y;
import j0.ExecutorC0189b;

/* loaded from: classes.dex */
public final class h implements c0.e, w {

    /* renamed from: o, reason: collision with root package name */
    public static final String f843o = s.f("DelayMetCommandHandler");

    /* renamed from: a, reason: collision with root package name */
    public final Context f844a;

    /* renamed from: b, reason: collision with root package name */
    public final int f845b;

    /* renamed from: c, reason: collision with root package name */
    public final C0147j f846c;

    /* renamed from: d, reason: collision with root package name */
    public final l f847d;

    /* renamed from: e, reason: collision with root package name */
    public final C0003d f848e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f849f;

    /* renamed from: g, reason: collision with root package name */
    public int f850g;
    public final ExecutorC0137o h;

    /* renamed from: i, reason: collision with root package name */
    public final ExecutorC0189b f851i;

    /* renamed from: j, reason: collision with root package name */
    public PowerManager.WakeLock f852j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f853k;

    /* renamed from: l, reason: collision with root package name */
    public final n f854l;

    /* renamed from: m, reason: collision with root package name */
    public final I f855m;

    /* renamed from: n, reason: collision with root package name */
    public volatile InterfaceC0035k f856n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public h(Context context, int i2, l lVar, n nVar) {
        this.f844a = context;
        this.f845b = i2;
        this.f847d = lVar;
        this.f846c = nVar.f736a;
        this.f854l = nVar;
        C0151n c0151n = lVar.f868e.f761l;
        C0151n c0151n2 = (C0151n) lVar.f865b;
        this.h = (ExecutorC0137o) c0151n2.f1898a;
        this.f851i = (ExecutorC0189b) c0151n2.f1901d;
        this.f855m = (I) c0151n2.f1899b;
        this.f848e = new C0003d(c0151n);
        this.f853k = false;
        this.f850g = 0;
        this.f849f = new Object();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void b(h hVar) {
        C0147j c0147j = hVar.f846c;
        String str = c0147j.f1890a;
        int i2 = hVar.f850g;
        String str2 = f843o;
        if (i2 >= 2) {
            s.d().a(str2, "Already stopped work for " + str);
            return;
        }
        hVar.f850g = 2;
        s.d().a(str2, "Stopping work for WorkSpec " + str);
        Context context = hVar.f844a;
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        C0055c.d(intent, c0147j);
        l lVar = hVar.f847d;
        int i3 = hVar.f845b;
        j jVar = new j(lVar, intent, i3, 0);
        ExecutorC0189b executorC0189b = hVar.f851i;
        executorC0189b.execute(jVar);
        if (!lVar.f867d.e(c0147j.f1890a)) {
            s.d().a(str2, "Processor does not have WorkSpec " + str + ". No need to reschedule");
            return;
        }
        s.d().a(str2, "WorkSpec " + str + " needs to be rescheduled");
        Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent2.setAction("ACTION_SCHEDULE_WORK");
        C0055c.d(intent2, c0147j);
        executorC0189b.execute(new j(lVar, intent2, i3, 0));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void c(h hVar) {
        if (hVar.f850g != 0) {
            s.d().a(f843o, "Already started work for " + hVar.f846c);
            return;
        }
        hVar.f850g = 1;
        s.d().a(f843o, "onAllConstraintsMet for " + hVar.f846c);
        if (!hVar.f847d.f867d.i(hVar.f854l, null)) {
            hVar.d();
            return;
        }
        y yVar = hVar.f847d.f866c;
        C0147j c0147j = hVar.f846c;
        synchronized (yVar.f2002d) {
            s.d().a(y.f1998e, "Starting timer for " + c0147j);
            yVar.a(c0147j);
            x xVar = new x(yVar, c0147j);
            yVar.f2000b.put(c0147j, xVar);
            yVar.f2001c.put(c0147j, hVar);
            ((Handler) yVar.f1999a.f35b).postDelayed(xVar, 600000L);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // c0.e
    public final void a(C0153p c0153p, AbstractC0097c abstractC0097c) {
        boolean z2 = abstractC0097c instanceof C0095a;
        ExecutorC0137o executorC0137o = this.h;
        if (z2) {
            executorC0137o.execute(new g(this, 1));
        } else {
            executorC0137o.execute(new g(this, 0));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        synchronized (this.f849f) {
            try {
                if (this.f856n != null) {
                    ((X) this.f856n).a(null);
                }
                this.f847d.f866c.a(this.f846c);
                PowerManager.WakeLock wakeLock = this.f852j;
                if (wakeLock != null && wakeLock.isHeld()) {
                    s.d().a(f843o, "Releasing wakelock " + this.f852j + "for WorkSpec " + this.f846c);
                    this.f852j.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e() {
        String str = this.f846c.f1890a;
        this.f852j = p.a(this.f844a, str + " (" + this.f845b + ")");
        s sVarD = s.d();
        String str2 = f843o;
        sVarD.a(str2, "Acquiring wakelock " + this.f852j + "for WorkSpec " + str);
        this.f852j.acquire();
        C0153p c0153pI = this.f847d.f868e.f755e.u().i(str);
        if (c0153pI == null) {
            this.h.execute(new g(this, 0));
            return;
        }
        boolean zB = c0153pI.b();
        this.f853k = zB;
        if (zB) {
            this.f856n = c0.j.a(this.f848e, c0153pI, this.f855m, this);
            return;
        }
        s.d().a(str2, "No constraints for " + str);
        this.h.execute(new g(this, 1));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(boolean z2) {
        s sVarD = s.d();
        StringBuilder sb = new StringBuilder("onExecuted ");
        C0147j c0147j = this.f846c;
        sb.append(c0147j);
        sb.append(", ");
        sb.append(z2);
        sVarD.a(f843o, sb.toString());
        d();
        int i2 = this.f845b;
        l lVar = this.f847d;
        ExecutorC0189b executorC0189b = this.f851i;
        Context context = this.f844a;
        if (z2) {
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_SCHEDULE_WORK");
            C0055c.d(intent, c0147j);
            executorC0189b.execute(new j(lVar, intent, i2, 0));
        }
        if (this.f853k) {
            Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent2.setAction("ACTION_CONSTRAINTS_CHANGED");
            executorC0189b.execute(new j(lVar, intent2, i2, 0));
        }
    }
}
