package f0;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.Service;
import android.util.Log;
import androidx.work.impl.foreground.SystemForegroundService;
import androidx.work.s;

/* renamed from: f0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0119f {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(Service service, int i2, Notification notification, int i3) {
        try {
            service.startForeground(i2, notification, i3);
        } catch (ForegroundServiceStartNotAllowedException e2) {
            s sVarD = s.d();
            String str = SystemForegroundService.f1508f;
            if (sVarD.f1525a <= 5) {
                Log.w(str, "Unable to start foreground service", e2);
            }
        }
    }
}
