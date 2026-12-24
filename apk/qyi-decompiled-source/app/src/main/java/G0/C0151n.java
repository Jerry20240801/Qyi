package g0;

import G0.I;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.work.impl.WorkDatabase;
import e0.C0106a;
import g.ExecutorC0137o;
import j0.ExecutorC0189b;
import j0.InterfaceC0188a;
import java.util.concurrent.ExecutorService;

/* renamed from: g0.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0151n implements InterfaceC0188a {

    /* renamed from: a, reason: collision with root package name */
    public final Object f1898a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f1899b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f1900c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f1901d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0151n(WorkDatabase workDatabase) {
        this.f1898a = workDatabase;
        this.f1899b = new C0139b(workDatabase, 4);
        this.f1900c = new C0145h(workDatabase, 2);
        this.f1901d = new C0145h(workDatabase, 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void b(String str) {
        WorkDatabase workDatabase = (WorkDatabase) this.f1898a;
        workDatabase.b();
        C0145h c0145h = (C0145h) this.f1900c;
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

    public C0151n(Context context, InterfaceC0188a interfaceC0188a) {
        Context applicationContext = context.getApplicationContext();
        z0.i.d(applicationContext, "context.applicationContext");
        z0.i.e(interfaceC0188a, "taskExecutor");
        C0106a c0106a = new C0106a(applicationContext, interfaceC0188a, 0);
        Context applicationContext2 = context.getApplicationContext();
        z0.i.d(applicationContext2, "context.applicationContext");
        z0.i.e(interfaceC0188a, "taskExecutor");
        C0106a c0106a2 = new C0106a(applicationContext2, interfaceC0188a, 1);
        Context applicationContext3 = context.getApplicationContext();
        z0.i.d(applicationContext3, "context.applicationContext");
        String str = e0.j.f1631a;
        z0.i.e(interfaceC0188a, "taskExecutor");
        e0.i iVar = new e0.i(applicationContext3, interfaceC0188a);
        Context applicationContext4 = context.getApplicationContext();
        z0.i.d(applicationContext4, "context.applicationContext");
        z0.i.e(interfaceC0188a, "taskExecutor");
        C0106a c0106a3 = new C0106a(applicationContext4, interfaceC0188a, 2);
        z0.i.e(interfaceC0188a, "taskExecutor");
        this.f1898a = c0106a;
        this.f1899b = c0106a2;
        this.f1900c = iVar;
        this.f1901d = c0106a3;
    }

    public C0151n(ExecutorService executorService) {
        this.f1900c = new Handler(Looper.getMainLooper());
        this.f1901d = new ExecutorC0189b(this);
        ExecutorC0137o executorC0137o = new ExecutorC0137o(executorService);
        this.f1898a = executorC0137o;
        this.f1899b = new I(executorC0137o);
    }
}
