package c0;

import A.C0003d;
import G0.InterfaceC0044u;
import androidx.work.C;
import g0.C0142e;
import g0.C0153p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import n0.AbstractC0274f;
import y0.p;

/* loaded from: classes.dex */
public final class i extends s0.f implements p {

    /* renamed from: f, reason: collision with root package name */
    public int f1555f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0003d f1556g;
    public final /* synthetic */ C0153p h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ e f1557i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(C0003d c0003d, C0153p c0153p, e eVar, q0.d dVar) {
        super(2, dVar);
        this.f1556g = c0003d;
        this.h = c0153p;
        this.f1557i = eVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // y0.p
    public final Object a(Object obj, Object obj2) {
        return ((i) b((InterfaceC0044u) obj, (q0.d) obj2)).e(m0.g.f2624a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // s0.b
    public final q0.d b(Object obj, q0.d dVar) {
        return new i(this.f1556g, this.h, this.f1557i, dVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // s0.b
    public final Object e(Object obj) {
        r0.a aVar = r0.a.f2796b;
        int i2 = this.f1555f;
        if (i2 == 0) {
            C.G(obj);
            C0003d c0003d = this.f1556g;
            c0003d.getClass();
            C0153p c0153p = this.h;
            z0.i.e(c0153p, "spec");
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : (List) c0003d.f35b) {
                if (((d0.e) obj2).b(c0153p)) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                d0.e eVar = (d0.e) it.next();
                eVar.getClass();
                arrayList2.add(new J0.b(new d0.d(eVar, null), q0.j.f2793b, -2, 1));
            }
            J0.d dVar = new J0.d(new h((J0.e[]) AbstractC0274f.O(arrayList2).toArray(new J0.e[0])));
            C0142e c0142e = new C0142e(this.f1557i, c0153p);
            this.f1555f = 1;
            if (dVar.a(c0142e, this) == aVar) {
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
