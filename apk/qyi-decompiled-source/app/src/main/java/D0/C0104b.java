package d0;

import e0.AbstractC0111f;
import z0.i;
import z0.j;

/* renamed from: d0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0104b extends j implements y0.a {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f1605b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f1606c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0104b(e eVar, c cVar) {
        super(0);
        this.f1605b = eVar;
        this.f1606c = cVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // y0.a
    public final Object invoke() {
        AbstractC0111f abstractC0111f = this.f1605b.f1611a;
        c cVar = this.f1606c;
        abstractC0111f.getClass();
        i.e(cVar, "listener");
        synchronized (abstractC0111f.f1624c) {
            if (abstractC0111f.f1625d.remove(cVar) && abstractC0111f.f1625d.isEmpty()) {
                abstractC0111f.d();
            }
        }
        return m0.g.f2624a;
    }
}
