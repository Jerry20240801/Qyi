package f0;

import A.C0003d;
import G0.O;
import Y.h;
import Y.n;
import Y.t;
import a0.j;
import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.work.C;
import androidx.work.i;
import androidx.work.impl.foreground.SystemForegroundService;
import androidx.work.s;
import c0.AbstractC0097c;
import c0.C0096b;
import g0.C0147j;
import g0.C0153p;
import h0.o;
import j0.InterfaceC0188a;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: f0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0116c implements c0.e, Y.c {

    /* renamed from: j, reason: collision with root package name */
    public static final String f1658j = s.f("SystemFgDispatcher");

    /* renamed from: a, reason: collision with root package name */
    public final t f1659a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0188a f1660b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f1661c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public C0147j f1662d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f1663e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f1664f;

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f1665g;
    public final C0003d h;

    /* renamed from: i, reason: collision with root package name */
    public InterfaceC0115b f1666i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0116c(Context context) {
        t tVarJ = t.J(context);
        this.f1659a = tVarJ;
        this.f1660b = tVarJ.f756f;
        this.f1662d = null;
        this.f1663e = new LinkedHashMap();
        this.f1665g = new HashMap();
        this.f1664f = new HashMap();
        this.h = new C0003d(tVarJ.f761l);
        tVarJ.h.a(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Intent b(Context context, C0147j c0147j, i iVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", iVar.f1478a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", iVar.f1479b);
        intent.putExtra("KEY_NOTIFICATION", iVar.f1480c);
        intent.putExtra("KEY_WORKSPEC_ID", c0147j.f1890a);
        intent.putExtra("KEY_GENERATION", c0147j.f1891b);
        return intent;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Intent d(Context context, C0147j c0147j, i iVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", c0147j.f1890a);
        intent.putExtra("KEY_GENERATION", c0147j.f1891b);
        intent.putExtra("KEY_NOTIFICATION_ID", iVar.f1478a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", iVar.f1479b);
        intent.putExtra("KEY_NOTIFICATION", iVar.f1480c);
        return intent;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // c0.e
    public final void a(C0153p c0153p, AbstractC0097c abstractC0097c) {
        if (abstractC0097c instanceof C0096b) {
            String str = c0153p.f1905a;
            s.d().a(f1658j, "Constraints unmet for WorkSpec " + str);
            C0147j c0147jP = C.p(c0153p);
            t tVar = this.f1659a;
            tVar.getClass();
            n nVar = new n(c0147jP);
            h hVar = tVar.h;
            z0.i.e(hVar, "processor");
            tVar.f756f.a(new o(hVar, nVar, true, -512));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:18:0x0049 */
    @Override // Y.c
    public final void c(C0147j c0147j, boolean z2) {
        Map.Entry entry;
        synchronized (this.f1661c) {
            try {
                O o2 = ((C0153p) this.f1664f.remove(c0147j)) != null ? (O) this.f1665g.remove(c0147j) : null;
                if (o2 != null) {
                    o2.a(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        i iVar = (i) this.f1663e.remove(c0147j);
        if (c0147j.equals(this.f1662d)) {
            if (this.f1663e.size() > 0) {
                Iterator it = this.f1663e.entrySet().iterator();
                Object next = it.next();
                while (true) {
                    entry = (Map.Entry) next;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                }
                this.f1662d = (C0147j) entry.getKey();
                if (this.f1666i != null) {
                    i iVar2 = (i) entry.getValue();
                    SystemForegroundService systemForegroundService = (SystemForegroundService) this.f1666i;
                    systemForegroundService.f1509b.post(new RunnableC0117d(systemForegroundService, iVar2.f1478a, iVar2.f1480c, iVar2.f1479b));
                    SystemForegroundService systemForegroundService2 = (SystemForegroundService) this.f1666i;
                    systemForegroundService2.f1509b.post(new androidx.emoji2.text.i(systemForegroundService2, iVar2.f1478a));
                }
            } else {
                this.f1662d = null;
            }
        }
        InterfaceC0115b interfaceC0115b = this.f1666i;
        if (iVar == null || interfaceC0115b == null) {
            return;
        }
        s.d().a(f1658j, "Removing Notification (id: " + iVar.f1478a + ", workSpecId: " + c0147j + ", notificationType: " + iVar.f1479b);
        SystemForegroundService systemForegroundService3 = (SystemForegroundService) interfaceC0115b;
        systemForegroundService3.f1509b.post(new androidx.emoji2.text.i(systemForegroundService3, iVar.f1478a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(Intent intent) {
        int i2 = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        C0147j c0147j = new C0147j(stringExtra, intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        s.d().a(f1658j, "Notifying with (id:" + intExtra + ", workSpecId: " + stringExtra + ", notificationType :" + intExtra2 + ")");
        if (notification == null || this.f1666i == null) {
            return;
        }
        i iVar = new i(intExtra, notification, intExtra2);
        LinkedHashMap linkedHashMap = this.f1663e;
        linkedHashMap.put(c0147j, iVar);
        if (this.f1662d == null) {
            this.f1662d = c0147j;
            SystemForegroundService systemForegroundService = (SystemForegroundService) this.f1666i;
            systemForegroundService.f1509b.post(new RunnableC0117d(systemForegroundService, intExtra, notification, intExtra2));
            return;
        }
        SystemForegroundService systemForegroundService2 = (SystemForegroundService) this.f1666i;
        systemForegroundService2.f1509b.post(new j(systemForegroundService2, intExtra, notification, 3));
        if (intExtra2 == 0 || Build.VERSION.SDK_INT < 29) {
            return;
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            i2 |= ((i) ((Map.Entry) it.next()).getValue()).f1479b;
        }
        i iVar2 = (i) linkedHashMap.get(this.f1662d);
        if (iVar2 != null) {
            SystemForegroundService systemForegroundService3 = (SystemForegroundService) this.f1666i;
            systemForegroundService3.f1509b.post(new RunnableC0117d(systemForegroundService3, iVar2.f1478a, iVar2.f1480c, i2));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f() {
        this.f1666i = null;
        synchronized (this.f1661c) {
            try {
                Iterator it = this.f1665g.values().iterator();
                while (it.hasNext()) {
                    ((O) it.next()).a(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f1659a.h.f(this);
    }
}
