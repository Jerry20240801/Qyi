package I0;

/* loaded from: classes.dex */
public final class c extends s0.b {

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f294e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f295f;

    /* renamed from: g, reason: collision with root package name */
    public int f296g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar, q0.d dVar) {
        super(dVar);
        this.f295f = eVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // s0.b
    public final Object e(Object obj) throws Throwable {
        this.f294e = obj;
        this.f296g |= Integer.MIN_VALUE;
        Object objA = e.A(this.f295f, this);
        return objA == r0.a.f2796b ? objA : new l(objA);
    }
}
