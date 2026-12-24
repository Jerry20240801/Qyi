package androidx.work.impl.background.systemalarm;

import a0.k;
import a0.l;
import android.content.Intent;
import android.os.PowerManager;
import androidx.lifecycle.AbstractServiceC0082w;
import androidx.work.s;
import h0.p;
import h0.q;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class SystemAlarmService extends AbstractServiceC0082w implements k {

    /* renamed from: d, reason: collision with root package name */
    public static final String f1499d = s.f("SystemAlarmService");

    /* renamed from: b, reason: collision with root package name */
    public l f1500b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f1501c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        this.f1501c = true;
        s.d().a(f1499d, "All commands completed in dispatcher");
        String str = p.f1971a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        synchronized (q.f1972a) {
            linkedHashMap.putAll(q.f1973b);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) entry.getKey();
            String str2 = (String) entry.getValue();
            if (wakeLock != null && wakeLock.isHeld()) {
                s.d().g(p.f1971a, "WakeLock held for " + str2);
            }
        }
        stopSelf();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.lifecycle.AbstractServiceC0082w, android.app.Service
    public final void onCreate() {
        super.onCreate();
        l lVar = new l(this);
        this.f1500b = lVar;
        if (lVar.f871i != null) {
            s.d().b(l.f863k, "A completion listener for SystemAlarmDispatcher already exists.");
        } else {
            lVar.f871i = this;
        }
        this.f1501c = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.lifecycle.AbstractServiceC0082w, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.f1501c = true;
        l lVar = this.f1500b;
        lVar.getClass();
        s.d().a(l.f863k, "Destroying SystemAlarmDispatcher");
        lVar.f867d.f(lVar);
        lVar.f871i = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i2, int i3) {
        super.onStartCommand(intent, i2, i3);
        if (this.f1501c) {
            s.d().e(f1499d, "Re-initializing SystemAlarmDispatcher after a request to shut-down.");
            l lVar = this.f1500b;
            lVar.getClass();
            s sVarD = s.d();
            String str = l.f863k;
            sVarD.a(str, "Destroying SystemAlarmDispatcher");
            lVar.f867d.f(lVar);
            lVar.f871i = null;
            l lVar2 = new l(this);
            this.f1500b = lVar2;
            if (lVar2.f871i != null) {
                s.d().b(str, "A completion listener for SystemAlarmDispatcher already exists.");
            } else {
                lVar2.f871i = this;
            }
            this.f1501c = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f1500b.a(intent, i3);
        return 3;
    }
}
