package G0;

/* loaded from: classes.dex */
public final class U extends T {

    /* renamed from: f, reason: collision with root package name */
    public final X f207f;

    /* renamed from: g, reason: collision with root package name */
    public final V f208g;
    public final C0033i h;

    /* renamed from: i, reason: collision with root package name */
    public final Object f209i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public U(X x2, V v2, C0033i c0033i, Object obj) {
        this.f207f = x2;
        this.f208g = v2;
        this.h = c0033i;
        this.f209i = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // y0.l
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        l((Throwable) obj);
        return m0.g.f2624a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.T
    public final void l(Throwable th) {
        X x2 = this.f207f;
        x2.getClass();
        C0033i c0033iN = X.N(this.h);
        V v2 = this.f208g;
        Object obj = this.f209i;
        if (c0033iN == null || !x2.U(v2, c0033iN, obj)) {
            x2.s(x2.B(v2, obj));
        }
    }
}
