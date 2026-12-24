package f0;

import android.app.Notification;
import android.app.Service;

/* renamed from: f0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0118e {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(Service service, int i2, Notification notification, int i3) {
        service.startForeground(i2, notification, i3);
    }
}
