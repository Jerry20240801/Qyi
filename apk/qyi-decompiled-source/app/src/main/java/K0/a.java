package K0;

import G0.AbstractC0046w;
import G0.InterfaceC0044u;
import I0.r;
import a.AbstractC0052a;
import androidx.work.C;
import y0.p;

/* loaded from: classes.dex */
public final class a extends s0.f implements p {

    /* renamed from: f, reason: collision with root package name */
    public int f370f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f371g;
    public final /* synthetic */ J0.f h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ J0.b f372i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(J0.f fVar, J0.b bVar, q0.d dVar) {
        super(2, dVar);
        this.h = fVar;
        this.f372i = bVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // y0.p
    public final Object a(Object obj, Object obj2) {
        return ((a) b((InterfaceC0044u) obj, (q0.d) obj2)).e(m0.g.f2624a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // s0.b
    public final q0.d b(Object obj, q0.d dVar) {
        a aVar = new a(this.h, this.f372i, dVar);
        aVar.f371g = obj;
        return aVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // s0.b
    public final Object e(Object obj) {
        r0.a aVar = r0.a.f2796b;
        int i2 = this.f370f;
        m0.g gVar = m0.g.f2624a;
        if (i2 == 0) {
            C.G(obj);
            InterfaceC0044u interfaceC0044u = (InterfaceC0044u) this.f371g;
            J0.b bVar = this.f372i;
            int i3 = bVar.f350b;
            if (i3 == -3) {
                i3 = -2;
            }
            p bVar2 = new b(bVar, null);
            r rVar = new r(AbstractC0046w.i(interfaceC0044u, bVar.f349a), C.d(i3, bVar.f351c, 4));
            rVar.X(3, rVar, bVar2);
            this.f370f = 1;
            Object objJ = AbstractC0052a.j(this.h, rVar, true, this);
            if (objJ != aVar) {
                objJ = gVar;
            }
            if (objJ == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C.G(obj);
        }
        return gVar;
    }
}
