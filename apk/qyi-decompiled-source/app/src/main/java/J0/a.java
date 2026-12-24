package J0;

import I0.s;

/* loaded from: classes.dex */
public final class a extends s0.b {

    /* renamed from: e, reason: collision with root package name */
    public s f346e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f347f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b f348g;
    public int h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, q0.d dVar) {
        super(dVar);
        this.f348g = bVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // s0.b
    public final Object e(Object obj) {
        this.f347f = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f348g.b(null, this);
    }
}
