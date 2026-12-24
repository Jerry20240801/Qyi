package G0;

/* loaded from: classes.dex */
public final class D implements K {

    /* renamed from: b, reason: collision with root package name */
    public final boolean f192b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public D(boolean z2) {
        this.f192b = z2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.K
    public final boolean b() {
        return this.f192b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.K
    public final Y c() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        StringBuilder sb = new StringBuilder("Empty{");
        sb.append(this.f192b ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
