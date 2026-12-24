package K0;

/* loaded from: classes.dex */
public final class c extends s0.b {

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f375e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f376f;

    /* renamed from: g, reason: collision with root package name */
    public int f377g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, q0.d dVar2) {
        super(dVar2);
        this.f376f = dVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // s0.b
    public final Object e(Object obj) {
        this.f375e = obj;
        this.f377g |= Integer.MIN_VALUE;
        return this.f376f.a(null, this);
    }
}
