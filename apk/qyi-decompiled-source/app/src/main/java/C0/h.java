package c0;

import N.o;
import androidx.work.C;

/* loaded from: classes.dex */
public final class h implements J0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J0.e[] f1554a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public h(J0.e[] eVarArr) {
        this.f1554a = eVarArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // J0.e
    public final Object a(J0.f fVar, q0.d dVar) throws Throwable {
        J0.e[] eVarArr = this.f1554a;
        K0.f fVar2 = new K0.f(eVarArr, new o(3, eVarArr), new g(3, null), fVar, null);
        K0.g gVar = new K0.g(dVar, dVar.n());
        Object objF = C.F(gVar, gVar, fVar2);
        r0.a aVar = r0.a.f2796b;
        m0.g gVar2 = m0.g.f2624a;
        if (objF != aVar) {
            objF = gVar2;
        }
        return objF == aVar ? objF : gVar2;
    }
}
