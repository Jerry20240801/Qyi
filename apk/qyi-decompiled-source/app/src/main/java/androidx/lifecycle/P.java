package androidx.lifecycle;

/* loaded from: classes.dex */
public final class P implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final C0081v f1369b;

    /* renamed from: c, reason: collision with root package name */
    public final EnumC0073m f1370c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f1371d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public P(C0081v c0081v, EnumC0073m enumC0073m) {
        z0.i.e(c0081v, "registry");
        z0.i.e(enumC0073m, "event");
        this.f1369b = c0081v;
        this.f1370c = enumC0073m;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        if (this.f1371d) {
            return;
        }
        this.f1369b.e(this.f1370c);
        this.f1371d = true;
    }
}
