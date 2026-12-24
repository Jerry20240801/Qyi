package N;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final long[] f511a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean[] f512b;

    /* renamed from: c, reason: collision with root package name */
    public final int[] f513c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f514d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public e(int i2) {
        this.f511a = new long[i2];
        this.f512b = new boolean[i2];
        this.f513c = new int[i2];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int[] a() {
        synchronized (this) {
            try {
                if (!this.f514d) {
                    return null;
                }
                long[] jArr = this.f511a;
                int length = jArr.length;
                int i2 = 0;
                int i3 = 0;
                while (i2 < length) {
                    int i4 = i3 + 1;
                    int i5 = 1;
                    boolean z2 = jArr[i2] > 0;
                    boolean[] zArr = this.f512b;
                    if (z2 != zArr[i3]) {
                        int[] iArr = this.f513c;
                        if (!z2) {
                            i5 = 2;
                        }
                        iArr[i3] = i5;
                    } else {
                        this.f513c[i3] = 0;
                    }
                    zArr[i3] = z2;
                    i2++;
                    i3 = i4;
                }
                this.f514d = false;
                return (int[]) this.f513c.clone();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
