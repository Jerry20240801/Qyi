package androidx.work.impl.foreground;

import L0.i;
import Y.t;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.lifecycle.AbstractServiceC0082w;
import androidx.work.s;
import f0.C0116c;
import f0.InterfaceC0115b;
import h0.C0158b;
import java.util.UUID;

/* loaded from: classes.dex */
public class SystemForegroundService extends AbstractServiceC0082w implements InterfaceC0115b {

    /* renamed from: f, reason: collision with root package name */
    public static final String f1508f = s.f("SystemFgService");

    /* renamed from: b, reason: collision with root package name */
    public Handler f1509b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f1510c;

    /* renamed from: d, reason: collision with root package name */
    public C0116c f1511d;

    /* renamed from: e, reason: collision with root package name */
    public NotificationManager f1512e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        this.f1509b = new Handler(Looper.getMainLooper());
        this.f1512e = (NotificationManager) getApplicationContext().getSystemService("notification");
        C0116c c0116c = new C0116c(getApplicationContext());
        this.f1511d = c0116c;
        if (c0116c.f1666i != null) {
            s.d().b(C0116c.f1658j, "A callback already exists.");
        } else {
            c0116c.f1666i = this;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.lifecycle.AbstractServiceC0082w, android.app.Service
    public final void onCreate() {
        super.onCreate();
        a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.lifecycle.AbstractServiceC0082w, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.f1511d.f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i2, int i3) {
        super.onStartCommand(intent, i2, i3);
        boolean z2 = this.f1510c;
        String str = f1508f;
        if (z2) {
            s.d().e(str, "Re-initializing SystemForegroundService after a request to shut-down.");
            this.f1511d.f();
            a();
            this.f1510c = false;
        }
        if (intent == null) {
            return 3;
        }
        C0116c c0116c = this.f1511d;
        c0116c.getClass();
        String action = intent.getAction();
        boolean zEquals = "ACTION_START_FOREGROUND".equals(action);
        String str2 = C0116c.f1658j;
        if (zEquals) {
            s.d().e(str2, "Started foreground service " + intent);
            c0116c.f1660b.a(new i(c0116c, 5, intent.getStringExtra("KEY_WORKSPEC_ID")));
            c0116c.e(intent);
            return 3;
        }
        if ("ACTION_NOTIFY".equals(action)) {
            c0116c.e(intent);
            return 3;
        }
        if (!"ACTION_CANCEL_WORK".equals(action)) {
            if (!"ACTION_STOP_FOREGROUND".equals(action)) {
                return 3;
            }
            s.d().e(str2, "Stopping foreground service");
            InterfaceC0115b interfaceC0115b = c0116c.f1666i;
            if (interfaceC0115b == null) {
                return 3;
            }
            SystemForegroundService systemForegroundService = (SystemForegroundService) interfaceC0115b;
            systemForegroundService.f1510c = true;
            s.d().a(str, "All commands completed.");
            if (Build.VERSION.SDK_INT >= 26) {
                systemForegroundService.stopForeground(true);
            }
            systemForegroundService.stopSelf();
            return 3;
        }
        s.d().e(str2, "Stopping foreground work for " + intent);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return 3;
        }
        UUID uuidFromString = UUID.fromString(stringExtra);
        t tVar = c0116c.f1659a;
        tVar.getClass();
        tVar.f756f.a(new C0158b(tVar, uuidFromString));
        return 3;
    }
}
