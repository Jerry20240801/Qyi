package K0;

import I0.s;
import androidx.work.C;
import y0.p;

/* loaded from: classes.dex */
public final class b extends s0.f implements p {

    /* renamed from: f, reason: collision with root package name */
    public int f373f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f374g;
    public final /* synthetic */ J0.b h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(J0.b bVar, q0.d dVar) {
        super(2, dVar);
        this.h = bVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // y0.p
    public final Object a(Object obj, Object obj2) {
        return ((b) b((s) obj, (q0.d) obj2)).e(m0.g.f2624a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // s0.b
    public final q0.d b(Object obj, q0.d dVar) {
        b bVar = new b(this.h, dVar);
        bVar.f374g = obj;
        return bVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // s0.b
    public final Object e(Object obj) {
        r0.a aVar = r0.a.f2796b;
        int i2 = this.f373f;
        if (i2 == 0) {
            C.G(obj);
            s sVar = (s) this.f374g;
            this.f373f = 1;
            if (this.h.b(sVar, this) == aVar) {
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
