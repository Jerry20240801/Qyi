package androidx.work.impl.background.systemalarm;

import Y.t;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.s;

/* loaded from: classes.dex */
public class RescheduleReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public static final String f1498a = s.f("RescheduleReceiver");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        s.d().a(f1498a, "Received intent " + intent);
        try {
            t tVarJ = t.J(context);
            BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
            synchronized (t.f752o) {
                try {
                    BroadcastReceiver.PendingResult pendingResult = tVarJ.f760k;
                    if (pendingResult != null) {
                        pendingResult.finish();
                    }
                    tVarJ.f760k = pendingResultGoAsync;
                    if (tVarJ.f759j) {
                        pendingResultGoAsync.finish();
                        tVarJ.f760k = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (IllegalStateException e2) {
            s.d().c(f1498a, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e2);
        }
    }
}
