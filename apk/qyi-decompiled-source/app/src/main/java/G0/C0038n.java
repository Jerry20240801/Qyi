package G0;

/* renamed from: G0.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0038n {

    /* renamed from: a, reason: collision with root package name */
    public final Object f242a;

    /* renamed from: b, reason: collision with root package name */
    public final y0.l f243b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0038n(Object obj, y0.l lVar) {
        this.f242a = obj;
        this.f243b = lVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0038n)) {
            return false;
        }
        C0038n c0038n = (C0038n) obj;
        return z0.i.a(this.f242a, c0038n.f242a) && z0.i.a(this.f243b, c0038n.f243b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        Object obj = this.f242a;
        return this.f243b.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "CompletedWithCancellation(result=" + this.f242a + ", onCancellation=" + this.f243b + ')';
    }
}
