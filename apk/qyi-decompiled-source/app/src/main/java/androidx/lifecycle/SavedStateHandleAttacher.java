package androidx.lifecycle;

/* loaded from: classes.dex */
public final class SavedStateHandleAttacher implements r {

    /* renamed from: b, reason: collision with root package name */
    public final L f1380b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SavedStateHandleAttacher(L l2) {
        this.f1380b = l2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.lifecycle.r
    public final void b(InterfaceC0079t interfaceC0079t, EnumC0073m enumC0073m) {
        if (enumC0073m == EnumC0073m.ON_CREATE) {
            interfaceC0079t.getLifecycle().b(this);
            this.f1380b.b();
        } else {
            throw new IllegalStateException(("Next event must be ON_CREATE, it was " + enumC0073m).toString());
        }
    }
}
