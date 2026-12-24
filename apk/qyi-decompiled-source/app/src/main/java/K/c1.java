package k;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class c1 extends G.c {
    public static final Parcelable.Creator<c1> CREATOR = new G.b(1);

    /* renamed from: c, reason: collision with root package name */
    public int f2402c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f2403d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public c1(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f2402c = parcel.readInt();
        this.f2403d = parcel.readInt() != 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G.c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        super.writeToParcel(parcel, i2);
        parcel.writeInt(this.f2402c);
        parcel.writeInt(this.f2403d ? 1 : 0);
    }
}
