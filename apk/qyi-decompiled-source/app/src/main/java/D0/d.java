package d0;

import I0.s;
import androidx.work.C;
import e0.AbstractC0111f;
import e0.AbstractC0112g;
import g0.AbstractC0143f;
import y0.p;

/* loaded from: classes.dex */
public final class d extends s0.f implements p {

    /* renamed from: f, reason: collision with root package name */
    public int f1609f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f1610g;
    public final /* synthetic */ e h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, q0.d dVar) {
        super(2, dVar);
        this.h = eVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // y0.p
    public final Object a(Object obj, Object obj2) {
        return ((d) b((s) obj, (q0.d) obj2)).e(m0.g.f2624a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // s0.b
    public final q0.d b(Object obj, q0.d dVar) {
        d dVar2 = new d(this.h, dVar);
        dVar2.f1610g = obj;
        return dVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // s0.b
    public final Object e(Object obj) {
        r0.a aVar = r0.a.f2796b;
        int i2 = this.f1609f;
        if (i2 == 0) {
            C.G(obj);
            s sVar = (s) this.f1610g;
            e eVar = this.h;
            c cVar = new c(eVar, sVar);
            AbstractC0111f abstractC0111f = eVar.f1611a;
            abstractC0111f.getClass();
            synchronized (abstractC0111f.f1624c) {
                try {
                    if (abstractC0111f.f1625d.add(cVar)) {
                        if (abstractC0111f.f1625d.size() == 1) {
                            abstractC0111f.f1626e = abstractC0111f.a();
                            androidx.work.s.d().a(AbstractC0112g.f1627a, abstractC0111f.getClass().getSimpleName() + ": initial state = " + abstractC0111f.f1626e);
                            abstractC0111f.c();
                        }
                        cVar.a(abstractC0111f.f1626e);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            C0104b c0104b = new C0104b(this.h, cVar);
            this.f1609f = 1;
            if (AbstractC0143f.c(sVar, c0104b, this) == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C.G(obj);
        }
        return m0.g.f2624a;
    }
}
