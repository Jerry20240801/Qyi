package k;

/* loaded from: classes.dex */
public final class P0 {

    /* renamed from: a, reason: collision with root package name */
    public int f2342a;

    /* renamed from: b, reason: collision with root package name */
    public int f2343b;

    /* renamed from: c, reason: collision with root package name */
    public int f2344c;

    /* renamed from: d, reason: collision with root package name */
    public int f2345d;

    /* renamed from: e, reason: collision with root package name */
    public int f2346e;

    /* renamed from: f, reason: collision with root package name */
    public int f2347f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f2348g;
    public boolean h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(int i2, int i3) {
        this.f2344c = i2;
        this.f2345d = i3;
        this.h = true;
        if (this.f2348g) {
            if (i3 != Integer.MIN_VALUE) {
                this.f2342a = i3;
            }
            if (i2 != Integer.MIN_VALUE) {
                this.f2343b = i2;
                return;
            }
            return;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.f2342a = i2;
        }
        if (i3 != Integer.MIN_VALUE) {
            this.f2343b = i3;
        }
    }
}
