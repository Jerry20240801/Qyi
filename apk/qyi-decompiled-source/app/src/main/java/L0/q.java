package L0;

import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public final class q extends z0.j implements y0.l {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y0.l f438b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f439c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0.i f440d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(y0.l lVar, Object obj, q0.i iVar) {
        super(1);
        this.f438b = lVar;
        this.f439c = obj;
        this.f440d = iVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // y0.l
    public final Object invoke(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        AbstractC0050a.a(this.f438b, this.f439c, this.f440d);
        return m0.g.f2624a;
    }
}
