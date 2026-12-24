package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class v implements Parcelable {
    public static final Parcelable.Creator<v> CREATOR = new F.l(7);

    /* renamed from: a, reason: collision with root package name */
    public ArrayList f1298a;

    /* renamed from: b, reason: collision with root package name */
    public ArrayList f1299b;

    /* renamed from: c, reason: collision with root package name */
    public C0059b[] f1300c;

    /* renamed from: d, reason: collision with root package name */
    public int f1301d;

    /* renamed from: e, reason: collision with root package name */
    public String f1302e;

    /* renamed from: f, reason: collision with root package name */
    public ArrayList f1303f;

    /* renamed from: g, reason: collision with root package name */
    public ArrayList f1304g;
    public ArrayList h;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeStringList(this.f1298a);
        parcel.writeStringList(this.f1299b);
        parcel.writeTypedArray(this.f1300c, i2);
        parcel.writeInt(this.f1301d);
        parcel.writeString(this.f1302e);
        parcel.writeStringList(this.f1303f);
        parcel.writeTypedList(this.f1304g);
        parcel.writeTypedList(this.h);
    }
}
