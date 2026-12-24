package androidx.work;

import G0.InterfaceC0044u;

/* renamed from: androidx.work.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0087e extends s0.f implements y0.p {

    /* renamed from: f, reason: collision with root package name */
    public m f1469f;

    /* renamed from: g, reason: collision with root package name */
    public int f1470g;
    public final /* synthetic */ m h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ CoroutineWorker f1471i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0087e(m mVar, CoroutineWorker coroutineWorker, q0.d dVar) {
        super(2, dVar);
        this.h = mVar;
        this.f1471i = coroutineWorker;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // y0.p
    public final Object a(Object obj, Object obj2) {
        C0087e c0087e = (C0087e) b((InterfaceC0044u) obj, (q0.d) obj2);
        m0.g gVar = m0.g.f2624a;
        c0087e.e(gVar);
        return gVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // s0.b
    public final q0.d b(Object obj, q0.d dVar) {
        return new C0087e(this.h, this.f1471i, dVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // s0.b
    public final Object e(Object obj) {
        int i2 = this.f1470g;
        if (i2 == 0) {
            C.G(obj);
            this.f1469f = this.h;
            this.f1470g = 1;
            this.f1471i.getClass();
            throw new IllegalStateException("Not implemented");
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        m mVar = this.f1469f;
        C.G(obj);
        mVar.f1520a.j(obj);
        return m0.g.f2624a;
    }
}
