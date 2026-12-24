package F;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public int f136a;

    /* renamed from: b, reason: collision with root package name */
    public int f137b;

    /* renamed from: c, reason: collision with root package name */
    public float f138c;

    /* renamed from: d, reason: collision with root package name */
    public float f139d;

    /* renamed from: e, reason: collision with root package name */
    public long f140e;

    /* renamed from: f, reason: collision with root package name */
    public long f141f;

    /* renamed from: g, reason: collision with root package name */
    public long f142g;
    public float h;

    /* renamed from: i, reason: collision with root package name */
    public int f143i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final float a(long j2) {
        if (j2 < this.f140e) {
            return 0.0f;
        }
        long j3 = this.f142g;
        if (j3 < 0 || j2 < j3) {
            return h.b((j2 - r0) / this.f136a, 0.0f, 1.0f) * 0.5f;
        }
        float f2 = this.h;
        return (h.b((j2 - j3) / this.f143i, 0.0f, 1.0f) * f2) + (1.0f - f2);
    }
}
