package androidx.lifecycle;

/* renamed from: androidx.lifecycle.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0080u {

    /* renamed from: a, reason: collision with root package name */
    public EnumC0074n f1403a;

    /* renamed from: b, reason: collision with root package name */
    public r f1404b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(InterfaceC0079t interfaceC0079t, EnumC0073m enumC0073m) {
        EnumC0074n enumC0074nA = enumC0073m.a();
        EnumC0074n enumC0074n = this.f1403a;
        z0.i.e(enumC0074n, "state1");
        if (enumC0074nA.compareTo(enumC0074n) < 0) {
            enumC0074n = enumC0074nA;
        }
        this.f1403a = enumC0074n;
        this.f1404b.b(interfaceC0079t, enumC0073m);
        this.f1403a = enumC0074nA;
    }
}
