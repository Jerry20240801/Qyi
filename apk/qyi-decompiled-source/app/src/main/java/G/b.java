package G;

import android.os.Parcel;
import android.os.Parcelable;
import k.c1;

/* loaded from: classes.dex */
public final class b implements Parcelable.ClassLoaderCreator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f186a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [G.c.<clinit>():void] */
    public /* synthetic */ b(int i2) {
        this.f186a = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f186a) {
            case 0:
                if (parcel.readParcelable(classLoader) == null) {
                    return c.f187b;
                }
                throw new IllegalStateException("superState must be null");
            default:
                return new c1(parcel, classLoader);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        switch (this.f186a) {
            case 0:
                return new c[i2];
            default:
                return new c1[i2];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f186a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return c.f187b;
                }
                throw new IllegalStateException("superState must be null");
            default:
                return new c1(parcel, null);
        }
    }
}
