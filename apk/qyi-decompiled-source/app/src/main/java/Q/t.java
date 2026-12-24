package q;

import android.app.Notification;
import android.os.Parcel;
import b.C0090a;
import b.InterfaceC0092c;

/* loaded from: classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final String f2765a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2766b;

    /* renamed from: c, reason: collision with root package name */
    public final String f2767c = null;

    /* renamed from: d, reason: collision with root package name */
    public final Notification f2768d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public t(String str, int i2, Notification notification) {
        this.f2765a = str;
        this.f2766b = i2;
        this.f2768d = notification;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(InterfaceC0092c interfaceC0092c) {
        String str = this.f2765a;
        int i2 = this.f2766b;
        String str2 = this.f2767c;
        C0090a c0090a = (C0090a) interfaceC0092c;
        c0090a.getClass();
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(InterfaceC0092c.f1533a);
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i2);
            parcelObtain.writeString(str2);
            Notification notification = this.f2768d;
            if (notification != null) {
                parcelObtain.writeInt(1);
                notification.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            c0090a.f1531b.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "NotifyTask[packageName:" + this.f2765a + ", id:" + this.f2766b + ", tag:" + this.f2767c + "]";
    }
}
