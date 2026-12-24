package q;

import android.app.NotificationManager;

/* loaded from: classes.dex */
public abstract class s {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean a(NotificationManager notificationManager) {
        return notificationManager.areNotificationsEnabled();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int b(NotificationManager notificationManager) {
        return notificationManager.getImportance();
    }
}
