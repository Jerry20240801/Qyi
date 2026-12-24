package a0;

import Y.t;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.work.C0083a;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.s;
import g0.C0147j;
import g0.C0149l;
import g0.C0151n;
import g0.C0156s;
import h0.p;
import h0.y;
import j0.ExecutorC0189b;
import j0.InterfaceC0188a;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class l implements Y.c {

    /* renamed from: k, reason: collision with root package name */
    public static final String f863k = s.f("SystemAlarmDispatcher");

    /* renamed from: a, reason: collision with root package name */
    public final Context f864a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0188a f865b;

    /* renamed from: c, reason: collision with root package name */
    public final y f866c;

    /* renamed from: d, reason: collision with root package name */
    public final Y.h f867d;

    /* renamed from: e, reason: collision with root package name */
    public final t f868e;

    /* renamed from: f, reason: collision with root package name */
    public final C0055c f869f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f870g;
    public Intent h;

    /* renamed from: i, reason: collision with root package name */
    public k f871i;

    /* renamed from: j, reason: collision with root package name */
    public final C0156s f872j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public l(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f864a = applicationContext;
        C0149l c0149l = new C0149l();
        t tVarJ = t.J(context);
        this.f868e = tVarJ;
        C0083a c0083a = tVarJ.f754d;
        this.f869f = new C0055c(applicationContext, c0083a.f1450c, c0149l);
        this.f866c = new y(c0083a.f1453f);
        Y.h hVar = tVarJ.h;
        this.f867d = hVar;
        InterfaceC0188a interfaceC0188a = tVarJ.f756f;
        this.f865b = interfaceC0188a;
        this.f872j = new C0156s(hVar, interfaceC0188a);
        hVar.a(this);
        this.f870g = new ArrayList();
        this.h = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void b() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Intent intent, int i2) {
        s sVarD = s.d();
        String str = f863k;
        sVarD.a(str, "Adding command " + intent + " (" + i2 + ")");
        b();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            s.d().g(str, "Unknown command. Ignoring");
            return;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            b();
            synchronized (this.f870g) {
                try {
                    Iterator it = this.f870g.iterator();
                    while (it.hasNext()) {
                        if ("ACTION_CONSTRAINTS_CHANGED".equals(((Intent) it.next()).getAction())) {
                            return;
                        }
                    }
                } finally {
                }
            }
        }
        intent.putExtra("KEY_START_ID", i2);
        synchronized (this.f870g) {
            try {
                boolean z2 = !this.f870g.isEmpty();
                this.f870g.add(intent);
                if (!z2) {
                    d();
                }
            } finally {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // Y.c
    public final void c(C0147j c0147j, boolean z2) {
        ExecutorC0189b executorC0189b = (ExecutorC0189b) ((C0151n) this.f865b).f1901d;
        String str = C0055c.f825f;
        Intent intent = new Intent(this.f864a, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z2);
        C0055c.d(intent, c0147j);
        executorC0189b.execute(new j(this, intent, 0, 0));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        b();
        PowerManager.WakeLock wakeLockA = p.a(this.f864a, "ProcessCommand");
        try {
            wakeLockA.acquire();
            this.f868e.f756f.a(new i(this, 0));
        } finally {
            wakeLockA.release();
        }
    }
}
