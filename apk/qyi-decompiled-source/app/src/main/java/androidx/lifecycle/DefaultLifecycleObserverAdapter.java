package androidx.lifecycle;

/* loaded from: classes.dex */
public final class DefaultLifecycleObserverAdapter implements r {

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0065e f1333b;

    /* renamed from: c, reason: collision with root package name */
    public final r f1334c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public DefaultLifecycleObserverAdapter(InterfaceC0065e interfaceC0065e, r rVar) {
        z0.i.e(interfaceC0065e, "defaultLifecycleObserver");
        this.f1333b = interfaceC0065e;
        this.f1334c = rVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.lifecycle.r
    public final void b(InterfaceC0079t interfaceC0079t, EnumC0073m enumC0073m) {
        int i2 = AbstractC0066f.f1394a[enumC0073m.ordinal()];
        InterfaceC0065e interfaceC0065e = this.f1333b;
        switch (i2) {
            case 1:
                interfaceC0065e.getClass();
                break;
            case 2:
                interfaceC0065e.getClass();
                break;
            case 3:
                interfaceC0065e.a();
                break;
            case 4:
                interfaceC0065e.getClass();
                break;
            case 5:
                interfaceC0065e.getClass();
                break;
            case 6:
                interfaceC0065e.getClass();
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        r rVar = this.f1334c;
        if (rVar != null) {
            rVar.b(interfaceC0079t, enumC0073m);
        }
    }
}
