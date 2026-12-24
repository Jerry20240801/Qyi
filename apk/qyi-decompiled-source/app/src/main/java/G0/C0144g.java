package g0;

/* renamed from: g0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0144g {

    /* renamed from: a, reason: collision with root package name */
    public final String f1882a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1883b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1884c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0144g(String str, int i2, int i3) {
        z0.i.e(str, "workSpecId");
        this.f1882a = str;
        this.f1883b = i2;
        this.f1884c = i3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0144g)) {
            return false;
        }
        C0144g c0144g = (C0144g) obj;
        return z0.i.a(this.f1882a, c0144g.f1882a) && this.f1883b == c0144g.f1883b && this.f1884c == c0144g.f1884c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return Integer.hashCode(this.f1884c) + ((Integer.hashCode(this.f1883b) + (this.f1882a.hashCode() * 31)) * 31);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "SystemIdInfo(workSpecId=" + this.f1882a + ", generation=" + this.f1883b + ", systemId=" + this.f1884c + ')';
    }
}
