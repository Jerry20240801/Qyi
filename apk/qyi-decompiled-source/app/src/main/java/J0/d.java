package J0;

import y0.l;
import y0.p;
import z0.n;

/* loaded from: classes.dex */
public final class d implements e {

    /* renamed from: a, reason: collision with root package name */
    public final e f356a;

    /* renamed from: b, reason: collision with root package name */
    public final l f357b;

    /* renamed from: c, reason: collision with root package name */
    public final p f358c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public d(c0.h hVar) {
        i iVar = i.f365b;
        h hVar2 = h.f364b;
        this.f356a = hVar;
        this.f357b = iVar;
        this.f358c = hVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // J0.e
    public final Object a(f fVar, q0.d dVar) {
        n nVar = new n();
        nVar.f2930b = K0.h.f393a;
        Object objA = this.f356a.a(new E.h(this, nVar, fVar), dVar);
        return objA == r0.a.f2796b ? objA : m0.g.f2624a;
    }
}
