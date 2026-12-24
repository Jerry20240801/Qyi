package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* renamed from: androidx.fragment.app.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0060c implements Parcelable {
    public static final Parcelable.Creator<C0060c> CREATOR = new F.l(5);

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f1239a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f1240b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0060c(Parcel parcel) {
        this.f1239a = parcel.createStringArrayList();
        this.f1240b = parcel.createTypedArrayList(C0059b.CREATOR);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeStringList(this.f1239a);
        parcel.writeTypedList(this.f1240b);
    }
}
