package X;

import android.os.Parcel;
import android.util.SparseIntArray;
import n.C0258b;

/* loaded from: classes.dex */
public final class b extends a {

    /* renamed from: d, reason: collision with root package name */
    public final SparseIntArray f685d;

    /* renamed from: e, reason: collision with root package name */
    public final Parcel f686e;

    /* renamed from: f, reason: collision with root package name */
    public final int f687f;

    /* renamed from: g, reason: collision with root package name */
    public final int f688g;
    public final String h;

    /* renamed from: i, reason: collision with root package name */
    public int f689i;

    /* renamed from: j, reason: collision with root package name */
    public int f690j;

    /* renamed from: k, reason: collision with root package name */
    public int f691k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new C0258b(), new C0258b(), new C0258b());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // X.a
    public final b a() {
        Parcel parcel = this.f686e;
        int iDataPosition = parcel.dataPosition();
        int i2 = this.f690j;
        if (i2 == this.f687f) {
            i2 = this.f688g;
        }
        return new b(parcel, iDataPosition, i2, this.h + "  ", this.f682a, this.f683b, this.f684c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // X.a
    public final boolean e(int i2) {
        while (this.f690j < this.f688g) {
            int i3 = this.f691k;
            if (i3 == i2) {
                return true;
            }
            if (String.valueOf(i3).compareTo(String.valueOf(i2)) > 0) {
                return false;
            }
            int i4 = this.f690j;
            Parcel parcel = this.f686e;
            parcel.setDataPosition(i4);
            int i5 = parcel.readInt();
            this.f691k = parcel.readInt();
            this.f690j += i5;
        }
        return this.f691k == i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // X.a
    public final void h(int i2) {
        int i3 = this.f689i;
        SparseIntArray sparseIntArray = this.f685d;
        Parcel parcel = this.f686e;
        if (i3 >= 0) {
            int i4 = sparseIntArray.get(i3);
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i4);
            parcel.writeInt(iDataPosition - i4);
            parcel.setDataPosition(iDataPosition);
        }
        this.f689i = i2;
        sparseIntArray.put(i2, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i2);
    }

    public b(Parcel parcel, int i2, int i3, String str, C0258b c0258b, C0258b c0258b2, C0258b c0258b3) {
        super(c0258b, c0258b2, c0258b3);
        this.f685d = new SparseIntArray();
        this.f689i = -1;
        this.f691k = -1;
        this.f686e = parcel;
        this.f687f = i2;
        this.f688g = i3;
        this.f690j = i2;
        this.h = str;
    }
}
