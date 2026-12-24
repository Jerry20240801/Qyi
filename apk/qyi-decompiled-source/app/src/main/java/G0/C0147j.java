package g0;

/* renamed from: g0.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0147j {

    /* renamed from: a, reason: collision with root package name */
    public final String f1890a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1891b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0147j(String str, int i2) {
        z0.i.e(str, "workSpecId");
        this.f1890a = str;
        this.f1891b = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0147j)) {
            return false;
        }
        C0147j c0147j = (C0147j) obj;
        return z0.i.a(this.f1890a, c0147j.f1890a) && this.f1891b == c0147j.f1891b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return Integer.hashCode(this.f1891b) + (this.f1890a.hashCode() * 31);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "WorkGenerationalId(workSpecId=" + this.f1890a + ", generation=" + this.f1891b + ')';
    }
}
