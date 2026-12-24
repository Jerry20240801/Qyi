package G0;

/* loaded from: classes.dex */
public final class f0 extends AbstractC0042s {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f230d = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        new f0();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.AbstractC0042s
    public final void l(q0.i iVar, Runnable runnable) {
        i0 i0Var = (i0) iVar.i(i0.f234d);
        if (i0Var == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        i0Var.f235c = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.AbstractC0042s
    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
