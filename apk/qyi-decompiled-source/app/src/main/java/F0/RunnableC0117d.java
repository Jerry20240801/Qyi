package f0;

import android.app.Notification;
import android.os.Build;
import androidx.work.impl.foreground.SystemForegroundService;

/* renamed from: f0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0117d implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1667b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Notification f1668c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1669d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SystemForegroundService f1670e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public RunnableC0117d(SystemForegroundService systemForegroundService, int i2, Notification notification, int i3) {
        this.f1670e = systemForegroundService;
        this.f1667b = i2;
        this.f1668c = notification;
        this.f1669d = i3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        int i2 = Build.VERSION.SDK_INT;
        int i3 = this.f1669d;
        Notification notification = this.f1668c;
        int i4 = this.f1667b;
        SystemForegroundService systemForegroundService = this.f1670e;
        if (i2 >= 31) {
            AbstractC0119f.a(systemForegroundService, i4, notification, i3);
        } else if (i2 >= 29) {
            AbstractC0118e.a(systemForegroundService, i4, notification, i3);
        } else {
            systemForegroundService.startForeground(i4, notification);
        }
    }
}
