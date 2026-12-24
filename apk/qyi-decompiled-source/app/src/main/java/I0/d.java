package I0;

/* loaded from: classes.dex */
public final class d extends s0.b {

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f297e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f298f;

    /* renamed from: g, reason: collision with root package name */
    public int f299g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, q0.d dVar) {
        super(dVar);
        this.f298f = eVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // s0.b
    public final Object e(Object obj) throws Throwable {
        this.f297e = obj;
        this.f299g |= Integer.MIN_VALUE;
        Object objB = this.f298f.B(null, 0, 0L, this);
        return objB == r0.a.f2796b ? objB : new l(objB);
    }
}
