package androidx.activity;

/* loaded from: classes.dex */
public final class n extends z0.j implements y0.a {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f897b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f898c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(r rVar, int i2) {
        super(0);
        this.f897b = i2;
        this.f898c = rVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // y0.a
    public final Object invoke() {
        switch (this.f897b) {
            case 0:
                this.f898c.c();
                break;
            default:
                this.f898c.b();
                break;
        }
        return m0.g.f2624a;
    }
}
