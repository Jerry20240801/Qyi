package N;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.MultiInstanceInvalidationService;

/* loaded from: classes.dex */
public final class h extends Binder implements IInterface {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MultiInstanceInvalidationService f527b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public h(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.f527b = multiInstanceInvalidationService;
        attachInterface(this, "androidx.room.IMultiInstanceInvalidationService");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(int i2, String[] strArr) {
        z0.i.e(strArr, "tables");
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.f527b;
        synchronized (multiInstanceInvalidationService.f1424c) {
            String str = (String) multiInstanceInvalidationService.f1423b.get(Integer.valueOf(i2));
            if (str == null) {
                Log.w("ROOM", "Remote invalidation client ID not registered");
                return;
            }
            int iBeginBroadcast = multiInstanceInvalidationService.f1424c.beginBroadcast();
            for (int i3 = 0; i3 < iBeginBroadcast; i3++) {
                try {
                    Object broadcastCookie = multiInstanceInvalidationService.f1424c.getBroadcastCookie(i3);
                    z0.i.c(broadcastCookie, "null cannot be cast to non-null type kotlin.Int");
                    Integer num = (Integer) broadcastCookie;
                    int iIntValue = num.intValue();
                    String str2 = (String) multiInstanceInvalidationService.f1423b.get(num);
                    if (i2 != iIntValue && str.equals(str2)) {
                        try {
                            ((d) multiInstanceInvalidationService.f1424c.getBroadcastItem(i3)).a(strArr);
                        } catch (RemoteException e2) {
                            Log.w("ROOM", "Error invoking a remote callback", e2);
                        }
                    }
                } finally {
                    multiInstanceInvalidationService.f1424c.finishBroadcast();
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int b(d dVar, String str) {
        z0.i.e(dVar, "callback");
        int i2 = 0;
        if (str == null) {
            return 0;
        }
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.f527b;
        synchronized (multiInstanceInvalidationService.f1424c) {
            try {
                int i3 = multiInstanceInvalidationService.f1422a + 1;
                multiInstanceInvalidationService.f1422a = i3;
                if (multiInstanceInvalidationService.f1424c.register(dVar, Integer.valueOf(i3))) {
                    multiInstanceInvalidationService.f1423b.put(Integer.valueOf(i3), str);
                    i2 = i3;
                } else {
                    multiInstanceInvalidationService.f1422a--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Binder
    public final boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
        if (i2 >= 1 && i2 <= 16777215) {
            parcel.enforceInterface("androidx.room.IMultiInstanceInvalidationService");
        }
        if (i2 == 1598968902) {
            parcel2.writeString("androidx.room.IMultiInstanceInvalidationService");
            return true;
        }
        d dVar = null;
        if (i2 == 1) {
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("androidx.room.IMultiInstanceInvalidationCallback");
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof d)) {
                    dVar = new d();
                    dVar.f510b = strongBinder;
                } else {
                    dVar = (d) iInterfaceQueryLocalInterface;
                }
            }
            int iB = b(dVar, parcel.readString());
            parcel2.writeNoException();
            parcel2.writeInt(iB);
        } else if (i2 == 2) {
            IBinder strongBinder2 = parcel.readStrongBinder();
            if (strongBinder2 != null) {
                IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("androidx.room.IMultiInstanceInvalidationCallback");
                if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof d)) {
                    dVar = new d();
                    dVar.f510b = strongBinder2;
                } else {
                    dVar = (d) iInterfaceQueryLocalInterface2;
                }
            }
            int i4 = parcel.readInt();
            z0.i.e(dVar, "callback");
            MultiInstanceInvalidationService multiInstanceInvalidationService = this.f527b;
            synchronized (multiInstanceInvalidationService.f1424c) {
                multiInstanceInvalidationService.f1424c.unregister(dVar);
            }
            parcel2.writeNoException();
        } else {
            if (i2 != 3) {
                return super.onTransact(i2, parcel, parcel2, i3);
            }
            a(parcel.readInt(), parcel.createStringArray());
        }
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
