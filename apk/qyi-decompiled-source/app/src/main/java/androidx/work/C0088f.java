package androidx.work;

import G0.InterfaceC0044u;

/* renamed from: androidx.work.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0088f extends s0.f implements y0.p {

    /* renamed from: f, reason: collision with root package name */
    public int f1472f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ CoroutineWorker f1473g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0088f(CoroutineWorker coroutineWorker, q0.d dVar) {
        super(2, dVar);
        this.f1473g = coroutineWorker;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // y0.p
    public final Object a(Object obj, Object obj2) {
        return ((C0088f) b((InterfaceC0044u) obj, (q0.d) obj2)).e(m0.g.f2624a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // s0.b
    public final q0.d b(Object obj, q0.d dVar) {
        return new C0088f(this.f1473g, dVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // s0.b
    public final Object e(Object obj) {
        r0.a aVar = r0.a.f2796b;
        int i2 = this.f1472f;
        CoroutineWorker coroutineWorker = this.f1473g;
        try {
            if (i2 == 0) {
                C.G(obj);
                this.f1472f = 1;
                obj = coroutineWorker.b();
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C.G(obj);
            }
            coroutineWorker.f1431b.j((q) obj);
        } catch (Throwable th) {
            coroutineWorker.f1431b.k(th);
        }
        return m0.g.f2624a;
    }
}
