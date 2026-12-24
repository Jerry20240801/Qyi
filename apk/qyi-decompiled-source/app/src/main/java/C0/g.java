package c0;

import androidx.work.C;

/* loaded from: classes.dex */
public final class g extends s0.f implements m0.a {

    /* renamed from: f, reason: collision with root package name */
    public int f1552f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ J0.f f1553g;
    public /* synthetic */ Object[] h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // s0.b
    public final Object e(Object obj) {
        AbstractC0097c abstractC0097c;
        AbstractC0097c abstractC0097c2;
        r0.a aVar = r0.a.f2796b;
        int i2 = this.f1552f;
        if (i2 == 0) {
            C.G(obj);
            J0.f fVar = this.f1553g;
            AbstractC0097c[] abstractC0097cArr = (AbstractC0097c[]) this.h;
            int length = abstractC0097cArr.length;
            int i3 = 0;
            while (true) {
                abstractC0097c = C0095a.f1545a;
                if (i3 >= length) {
                    abstractC0097c2 = null;
                    break;
                }
                abstractC0097c2 = abstractC0097cArr[i3];
                if (!z0.i.a(abstractC0097c2, abstractC0097c)) {
                    break;
                }
                i3++;
            }
            if (abstractC0097c2 != null) {
                abstractC0097c = abstractC0097c2;
            }
            this.f1552f = 1;
            if (fVar.a(abstractC0097c, this) == aVar) {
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
