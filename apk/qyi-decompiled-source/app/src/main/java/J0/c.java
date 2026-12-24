package J0;

/* loaded from: classes.dex */
public final class c extends s0.b {

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f353e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ E.h f354f;

    /* renamed from: g, reason: collision with root package name */
    public int f355g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(E.h hVar, q0.d dVar) {
        super(dVar);
        this.f354f = hVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // s0.b
    public final Object e(Object obj) {
        this.f353e = obj;
        this.f355g |= Integer.MIN_VALUE;
        return this.f354f.a(null, this);
    }
}
