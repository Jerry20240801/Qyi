package K0;

import G0.InterfaceC0044u;
import I0.i;
import androidx.work.C;
import java.util.concurrent.atomic.AtomicInteger;
import y0.p;

/* loaded from: classes.dex */
public final class e extends s0.f implements p {

    /* renamed from: f, reason: collision with root package name */
    public int f380f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ J0.e[] f381g;
    public final /* synthetic */ int h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f382i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ i f383j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(J0.e[] eVarArr, int i2, AtomicInteger atomicInteger, i iVar, q0.d dVar) {
        super(2, dVar);
        this.f381g = eVarArr;
        this.h = i2;
        this.f382i = atomicInteger;
        this.f383j = iVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // y0.p
    public final Object a(Object obj, Object obj2) {
        return ((e) b((InterfaceC0044u) obj, (q0.d) obj2)).e(m0.g.f2624a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // s0.b
    public final q0.d b(Object obj, q0.d dVar) {
        return new e(this.f381g, this.h, this.f382i, this.f383j, dVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // s0.b
    public final Object e(Object obj) {
        r0.a aVar = r0.a.f2796b;
        int i2 = this.f380f;
        AtomicInteger atomicInteger = this.f382i;
        i iVar = this.f383j;
        try {
            if (i2 == 0) {
                C.G(obj);
                J0.e[] eVarArr = this.f381g;
                int i3 = this.h;
                J0.e eVar = eVarArr[i3];
                d dVar = new d(iVar, i3);
                this.f380f = 1;
                if (eVar.a(dVar, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C.G(obj);
            }
            if (atomicInteger.decrementAndGet() == 0) {
                iVar.o(null);
            }
            return m0.g.f2624a;
        } finally {
            if (atomicInteger.decrementAndGet() == 0) {
                iVar.o(null);
            }
        }
    }
}
