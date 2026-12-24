package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class x implements Parcelable {
    public static final Parcelable.Creator<x> CREATOR = new F.l(8);

    /* renamed from: a, reason: collision with root package name */
    public final String f1309a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1310b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f1311c;

    /* renamed from: d, reason: collision with root package name */
    public final int f1312d;

    /* renamed from: e, reason: collision with root package name */
    public final int f1313e;

    /* renamed from: f, reason: collision with root package name */
    public final String f1314f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f1315g;
    public final boolean h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f1316i;

    /* renamed from: j, reason: collision with root package name */
    public final Bundle f1317j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f1318k;

    /* renamed from: l, reason: collision with root package name */
    public final int f1319l;

    /* renamed from: m, reason: collision with root package name */
    public final Bundle f1320m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public x(Parcel parcel) {
        this.f1309a = parcel.readString();
        this.f1310b = parcel.readString();
        this.f1311c = parcel.readInt() != 0;
        this.f1312d = parcel.readInt();
        this.f1313e = parcel.readInt();
        this.f1314f = parcel.readString();
        this.f1315g = parcel.readInt() != 0;
        this.h = parcel.readInt() != 0;
        this.f1316i = parcel.readInt() != 0;
        this.f1317j = parcel.readBundle();
        this.f1318k = parcel.readInt() != 0;
        this.f1320m = parcel.readBundle();
        this.f1319l = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f1309a);
        sb.append(" (");
        sb.append(this.f1310b);
        sb.append(")}:");
        if (this.f1311c) {
            sb.append(" fromLayout");
        }
        int i2 = this.f1313e;
        if (i2 != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(i2));
        }
        String str = this.f1314f;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(str);
        }
        if (this.f1315g) {
            sb.append(" retainInstance");
        }
        if (this.h) {
            sb.append(" removing");
        }
        if (this.f1316i) {
            sb.append(" detached");
        }
        if (this.f1318k) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f1309a);
        parcel.writeString(this.f1310b);
        parcel.writeInt(this.f1311c ? 1 : 0);
        parcel.writeInt(this.f1312d);
        parcel.writeInt(this.f1313e);
        parcel.writeString(this.f1314f);
        parcel.writeInt(this.f1315g ? 1 : 0);
        parcel.writeInt(this.h ? 1 : 0);
        parcel.writeInt(this.f1316i ? 1 : 0);
        parcel.writeBundle(this.f1317j);
        parcel.writeInt(this.f1318k ? 1 : 0);
        parcel.writeBundle(this.f1320m);
        parcel.writeInt(this.f1319l);
    }
}
