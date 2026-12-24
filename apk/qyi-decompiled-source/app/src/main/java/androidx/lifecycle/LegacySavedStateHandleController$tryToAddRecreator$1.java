package androidx.lifecycle;

/* loaded from: classes.dex */
public final class LegacySavedStateHandleController$tryToAddRecreator$1 implements r {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC0075o f1359b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Q.e f1360c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public LegacySavedStateHandleController$tryToAddRecreator$1(Q.e eVar, AbstractC0075o abstractC0075o) {
        this.f1359b = abstractC0075o;
        this.f1360c = eVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.lifecycle.r
    public final void b(InterfaceC0079t interfaceC0079t, EnumC0073m enumC0073m) throws NoSuchMethodException, SecurityException {
        if (enumC0073m == EnumC0073m.ON_START) {
            this.f1359b.b(this);
            this.f1360c.d();
        }
    }
}
