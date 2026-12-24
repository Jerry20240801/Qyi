package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* renamed from: androidx.fragment.app.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0059b implements Parcelable {
    public static final Parcelable.Creator<C0059b> CREATOR = new F.l(4);

    /* renamed from: a, reason: collision with root package name */
    public final int[] f1226a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f1227b;

    /* renamed from: c, reason: collision with root package name */
    public final int[] f1228c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f1229d;

    /* renamed from: e, reason: collision with root package name */
    public final int f1230e;

    /* renamed from: f, reason: collision with root package name */
    public final String f1231f;

    /* renamed from: g, reason: collision with root package name */
    public final int f1232g;
    public final int h;

    /* renamed from: i, reason: collision with root package name */
    public final CharSequence f1233i;

    /* renamed from: j, reason: collision with root package name */
    public final int f1234j;

    /* renamed from: k, reason: collision with root package name */
    public final CharSequence f1235k;

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f1236l;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f1237m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f1238n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0059b(C0058a c0058a) {
        int size = c0058a.f1210a.size();
        this.f1226a = new int[size * 6];
        if (!c0058a.f1216g) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f1227b = new ArrayList(size);
        this.f1228c = new int[size];
        this.f1229d = new int[size];
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            z zVar = (z) c0058a.f1210a.get(i3);
            this.f1226a[i2] = zVar.f1325a;
            this.f1227b.add(null);
            int[] iArr = this.f1226a;
            iArr[i2 + 1] = zVar.f1326b ? 1 : 0;
            iArr[i2 + 2] = zVar.f1327c;
            iArr[i2 + 3] = zVar.f1328d;
            int i4 = i2 + 5;
            iArr[i2 + 4] = zVar.f1329e;
            i2 += 6;
            iArr[i4] = zVar.f1330f;
            this.f1228c[i3] = zVar.f1331g.ordinal();
            this.f1229d[i3] = zVar.h.ordinal();
        }
        this.f1230e = c0058a.f1215f;
        this.f1231f = c0058a.h;
        this.f1232g = c0058a.f1225q;
        this.h = c0058a.f1217i;
        this.f1233i = c0058a.f1218j;
        this.f1234j = c0058a.f1219k;
        this.f1235k = c0058a.f1220l;
        this.f1236l = c0058a.f1221m;
        this.f1237m = c0058a.f1222n;
        this.f1238n = c0058a.f1223o;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeIntArray(this.f1226a);
        parcel.writeStringList(this.f1227b);
        parcel.writeIntArray(this.f1228c);
        parcel.writeIntArray(this.f1229d);
        parcel.writeInt(this.f1230e);
        parcel.writeString(this.f1231f);
        parcel.writeInt(this.f1232g);
        parcel.writeInt(this.h);
        TextUtils.writeToParcel(this.f1233i, parcel, 0);
        parcel.writeInt(this.f1234j);
        TextUtils.writeToParcel(this.f1235k, parcel, 0);
        parcel.writeStringList(this.f1236l);
        parcel.writeStringList(this.f1237m);
        parcel.writeInt(this.f1238n ? 1 : 0);
    }

    public C0059b(Parcel parcel) {
        this.f1226a = parcel.createIntArray();
        this.f1227b = parcel.createStringArrayList();
        this.f1228c = parcel.createIntArray();
        this.f1229d = parcel.createIntArray();
        this.f1230e = parcel.readInt();
        this.f1231f = parcel.readString();
        this.f1232g = parcel.readInt();
        this.h = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f1233i = (CharSequence) creator.createFromParcel(parcel);
        this.f1234j = parcel.readInt();
        this.f1235k = (CharSequence) creator.createFromParcel(parcel);
        this.f1236l = parcel.createStringArrayList();
        this.f1237m = parcel.createStringArrayList();
        this.f1238n = parcel.readInt() != 0;
    }
}
