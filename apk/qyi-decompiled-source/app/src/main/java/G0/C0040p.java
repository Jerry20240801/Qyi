package G0;

/* renamed from: G0.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0040p extends z0.j implements y0.p {

    /* renamed from: c, reason: collision with root package name */
    public static final C0040p f244c = new C0040p(2, 0);

    /* renamed from: d, reason: collision with root package name */
    public static final C0040p f245d = new C0040p(2, 1);

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f246b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0040p(int i2, int i3) {
        super(i2);
        this.f246b = i3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // y0.p
    public final Object a(Object obj, Object obj2) {
        switch (this.f246b) {
            case 0:
                return ((q0.i) obj).m((q0.g) obj2);
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            default:
                return ((q0.i) obj).m((q0.g) obj2);
        }
    }
}
