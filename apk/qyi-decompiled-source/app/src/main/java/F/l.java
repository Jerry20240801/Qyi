package F;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.C0059b;
import androidx.fragment.app.C0060c;
import androidx.fragment.app.v;
import androidx.fragment.app.x;
import androidx.versionedparcelable.ParcelImpl;
import java.util.ArrayList;
import k.Q;

/* loaded from: classes.dex */
public final class l implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f163a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f163a) {
            case 0:
                m mVar = new m(parcel);
                mVar.f164a = parcel.readInt();
                return mVar;
            case 1:
                return new ParcelImpl(parcel);
            case 2:
                return new androidx.activity.result.a(parcel);
            case 3:
                z0.i.e(parcel, "inParcel");
                Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                z0.i.b(parcelable);
                return new androidx.activity.result.i((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 4:
                return new C0059b(parcel);
            case 5:
                return new C0060c(parcel);
            case 6:
                androidx.fragment.app.s sVar = new androidx.fragment.app.s();
                sVar.f1265a = parcel.readString();
                sVar.f1266b = parcel.readInt();
                return sVar;
            case 7:
                v vVar = new v();
                vVar.f1302e = null;
                vVar.f1303f = new ArrayList();
                vVar.f1304g = new ArrayList();
                vVar.f1298a = parcel.createStringArrayList();
                vVar.f1299b = parcel.createStringArrayList();
                vVar.f1300c = (C0059b[]) parcel.createTypedArray(C0059b.CREATOR);
                vVar.f1301d = parcel.readInt();
                vVar.f1302e = parcel.readString();
                vVar.f1303f = parcel.createStringArrayList();
                vVar.f1304g = parcel.createTypedArrayList(C0060c.CREATOR);
                vVar.h = parcel.createTypedArrayList(androidx.fragment.app.s.CREATOR);
                return vVar;
            case 8:
                return new x(parcel);
            default:
                Q q2 = new Q(parcel);
                q2.f2349a = parcel.readByte() != 0;
                return q2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        switch (this.f163a) {
            case 0:
                return new m[i2];
            case 1:
                return new ParcelImpl[i2];
            case 2:
                return new androidx.activity.result.a[i2];
            case 3:
                return new androidx.activity.result.i[i2];
            case 4:
                return new C0059b[i2];
            case 5:
                return new C0060c[i2];
            case 6:
                return new androidx.fragment.app.s[i2];
            case 7:
                return new v[i2];
            case 8:
                return new x[i2];
            default:
                return new Q[i2];
        }
    }
}
