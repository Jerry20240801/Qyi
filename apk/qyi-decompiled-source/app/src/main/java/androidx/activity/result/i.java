package androidx.activity.result;

import F.l;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class i implements Parcelable {
    public static final Parcelable.Creator<i> CREATOR = new l(3);

    /* renamed from: a, reason: collision with root package name */
    public final IntentSender f931a;

    /* renamed from: b, reason: collision with root package name */
    public final Intent f932b;

    /* renamed from: c, reason: collision with root package name */
    public final int f933c;

    /* renamed from: d, reason: collision with root package name */
    public final int f934d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public i(IntentSender intentSender, Intent intent, int i2, int i3) {
        this.f931a = intentSender;
        this.f932b = intent;
        this.f933c = i2;
        this.f934d = i3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        z0.i.e(parcel, "dest");
        parcel.writeParcelable(this.f931a, i2);
        parcel.writeParcelable(this.f932b, i2);
        parcel.writeInt(this.f933c);
        parcel.writeInt(this.f934d);
    }
}
