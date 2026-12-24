package h0;

import android.content.Context;
import android.os.PowerManager;

/* loaded from: classes.dex */
public abstract class p {

    /* renamed from: a, reason: collision with root package name */
    public static final String f1971a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        String strF = androidx.work.s.f("WakeLocks");
        z0.i.d(strF, "tagWithPrefix(\"WakeLocks\")");
        f1971a = strF;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final PowerManager.WakeLock a(Context context, String str) {
        z0.i.e(context, "context");
        z0.i.e(str, "tag");
        Object systemService = context.getApplicationContext().getSystemService("power");
        z0.i.c(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        String strConcat = "WorkManager: ".concat(str);
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) systemService).newWakeLock(1, strConcat);
        synchronized (q.f1972a) {
        }
        z0.i.d(wakeLockNewWakeLock, "wakeLock");
        return wakeLockNewWakeLock;
    }
}
