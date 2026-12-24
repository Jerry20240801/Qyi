package androidx.lifecycle;

/* loaded from: classes.dex */
public final class SavedStateHandleController implements r {

    /* renamed from: b, reason: collision with root package name */
    public final String f1381b;

    /* renamed from: c, reason: collision with root package name */
    public final I f1382c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f1383d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SavedStateHandleController(String str, I i2) {
        this.f1381b = str;
        this.f1382c = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.lifecycle.r
    public final void b(InterfaceC0079t interfaceC0079t, EnumC0073m enumC0073m) {
        if (enumC0073m == EnumC0073m.ON_DESTROY) {
            this.f1383d = false;
            interfaceC0079t.getLifecycle().b(this);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(Q.e eVar, AbstractC0075o abstractC0075o) {
        z0.i.e(eVar, "registry");
        z0.i.e(abstractC0075o, "lifecycle");
        if (!(!this.f1383d)) {
            throw new IllegalStateException("Already attached to lifecycleOwner".toString());
        }
        this.f1383d = true;
        abstractC0075o.a(this);
        eVar.c(this.f1381b, this.f1382c.f1350e);
    }
}
