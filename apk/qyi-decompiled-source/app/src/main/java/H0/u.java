package h0;

import A.C0003d;
import android.view.MenuItem;
import androidx.work.impl.WorkDatabase;
import g0.C0139b;
import g0.C0150m;
import g0.C0151n;
import g0.C0153p;
import i0.C0181k;
import java.util.UUID;

/* loaded from: classes.dex */
public final class u implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1988b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1989c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1990d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f1991e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f1992f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ u(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.f1988b = i2;
        this.f1992f = obj;
        this.f1989c = obj2;
        this.f1990d = obj3;
        this.f1991e = obj4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        C0153p c0153pI;
        switch (this.f1988b) {
            case 0:
                C0181k c0181k = (C0181k) this.f1991e;
                UUID uuid = (UUID) this.f1989c;
                String string = uuid.toString();
                androidx.work.s sVarD = androidx.work.s.d();
                String str = v.f1993c;
                StringBuilder sb = new StringBuilder("Updating progress for ");
                sb.append(uuid);
                sb.append(" (");
                androidx.work.h hVar = (androidx.work.h) this.f1990d;
                sb.append(hVar);
                sb.append(")");
                sVarD.a(str, sb.toString());
                v vVar = (v) this.f1992f;
                WorkDatabase workDatabase = vVar.f1994a;
                WorkDatabase workDatabase2 = vVar.f1994a;
                workDatabase.c();
                try {
                    c0153pI = workDatabase2.u().i(string);
                } finally {
                    try {
                        return;
                    } finally {
                    }
                }
                if (c0153pI == null) {
                    throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                }
                if (c0153pI.f1906b == 2) {
                    C0150m c0150m = new C0150m(string, hVar);
                    C0151n c0151nT = workDatabase2.t();
                    WorkDatabase workDatabase3 = (WorkDatabase) c0151nT.f1898a;
                    workDatabase3.b();
                    workDatabase3.c();
                    try {
                        ((C0139b) c0151nT.f1899b).s(c0150m);
                        workDatabase3.p();
                        workDatabase3.k();
                    } catch (Throwable th) {
                        workDatabase3.k();
                        throw th;
                    }
                } else {
                    androidx.work.s.d().g(str, "Ignoring setProgressAsync(...). WorkSpec (" + string + ") is not in a RUNNING state.");
                }
                c0181k.j(null);
                workDatabase2.p();
                return;
            default:
                j.f fVar = (j.f) this.f1989c;
                if (fVar != null) {
                    C0003d c0003d = (C0003d) this.f1992f;
                    ((j.g) c0003d.f35b).f2142A = true;
                    fVar.f2140b.c(false);
                    ((j.g) c0003d.f35b).f2142A = false;
                }
                MenuItem menuItem = (MenuItem) this.f1990d;
                if (menuItem.isEnabled() && menuItem.hasSubMenu()) {
                    ((j.m) this.f1991e).q(menuItem, null, 4);
                    return;
                }
                return;
        }
    }
}
