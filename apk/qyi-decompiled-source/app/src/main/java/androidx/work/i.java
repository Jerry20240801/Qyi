package androidx.work;

import android.app.Notification;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final int f1478a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1479b;

    /* renamed from: c, reason: collision with root package name */
    public final Notification f1480c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public i(int i2, Notification notification, int i3) {
        this.f1478a = i2;
        this.f1480c = notification;
        this.f1479b = i3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f1478a == iVar.f1478a && this.f1479b == iVar.f1479b) {
            return this.f1480c.equals(iVar.f1480c);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.f1480c.hashCode() + (((this.f1478a * 31) + this.f1479b) * 31);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f1478a + ", mForegroundServiceType=" + this.f1479b + ", mNotification=" + this.f1480c + '}';
    }
}
