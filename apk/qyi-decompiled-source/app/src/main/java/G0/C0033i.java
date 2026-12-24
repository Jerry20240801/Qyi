package G0;

import java.lang.reflect.InvocationTargetException;

/* renamed from: G0.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0033i extends Q implements InterfaceC0032h {

    /* renamed from: f, reason: collision with root package name */
    public final InterfaceC0034j f233f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0033i(X x2) {
        this.f233f = x2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.InterfaceC0032h
    public final boolean e(Throwable th) {
        return k().y(th);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // y0.l
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        l((Throwable) obj);
        return m0.g.f2624a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.T
    public final void l(Throwable th) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ((X) this.f233f).u(k());
    }
}
