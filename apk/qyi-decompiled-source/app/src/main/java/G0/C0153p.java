package g0;

import androidx.fragment.app.B;
import androidx.work.C0086d;
import androidx.work.OverwritingInputMerger;

/* renamed from: g0.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0153p {

    /* renamed from: x, reason: collision with root package name */
    public static final String f1904x;

    /* renamed from: a, reason: collision with root package name */
    public final String f1905a;

    /* renamed from: b, reason: collision with root package name */
    public int f1906b;

    /* renamed from: c, reason: collision with root package name */
    public final String f1907c;

    /* renamed from: d, reason: collision with root package name */
    public final String f1908d;

    /* renamed from: e, reason: collision with root package name */
    public final androidx.work.h f1909e;

    /* renamed from: f, reason: collision with root package name */
    public final androidx.work.h f1910f;

    /* renamed from: g, reason: collision with root package name */
    public final long f1911g;
    public long h;

    /* renamed from: i, reason: collision with root package name */
    public long f1912i;

    /* renamed from: j, reason: collision with root package name */
    public C0086d f1913j;

    /* renamed from: k, reason: collision with root package name */
    public final int f1914k;

    /* renamed from: l, reason: collision with root package name */
    public final int f1915l;

    /* renamed from: m, reason: collision with root package name */
    public final long f1916m;

    /* renamed from: n, reason: collision with root package name */
    public long f1917n;

    /* renamed from: o, reason: collision with root package name */
    public final long f1918o;

    /* renamed from: p, reason: collision with root package name */
    public final long f1919p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f1920q;

    /* renamed from: r, reason: collision with root package name */
    public final int f1921r;

    /* renamed from: s, reason: collision with root package name */
    public final int f1922s;

    /* renamed from: t, reason: collision with root package name */
    public final int f1923t;

    /* renamed from: u, reason: collision with root package name */
    public final long f1924u;

    /* renamed from: v, reason: collision with root package name */
    public final int f1925v;

    /* renamed from: w, reason: collision with root package name */
    public final int f1926w;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        String strF = androidx.work.s.f("WorkSpec");
        z0.i.d(strF, "tagWithPrefix(\"WorkSpec\")");
        f1904x = strF;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0153p(String str, int i2, String str2, String str3, androidx.work.h hVar, androidx.work.h hVar2, long j2, long j3, long j4, C0086d c0086d, int i3, int i4, long j5, long j6, long j7, long j8, boolean z2, int i5, int i6, int i7, long j9, int i8, int i9) {
        z0.i.e(str, "id");
        I0.a.c("state", i2);
        z0.i.e(str2, "workerClassName");
        z0.i.e(str3, "inputMergerClassName");
        z0.i.e(hVar, "input");
        z0.i.e(hVar2, "output");
        z0.i.e(c0086d, "constraints");
        I0.a.c("backoffPolicy", i4);
        I0.a.c("outOfQuotaPolicy", i5);
        this.f1905a = str;
        this.f1906b = i2;
        this.f1907c = str2;
        this.f1908d = str3;
        this.f1909e = hVar;
        this.f1910f = hVar2;
        this.f1911g = j2;
        this.h = j3;
        this.f1912i = j4;
        this.f1913j = c0086d;
        this.f1914k = i3;
        this.f1915l = i4;
        this.f1916m = j5;
        this.f1917n = j6;
        this.f1918o = j7;
        this.f1919p = j8;
        this.f1920q = z2;
        this.f1921r = i5;
        this.f1922s = i6;
        this.f1923t = i7;
        this.f1924u = j9;
        this.f1925v = i8;
        this.f1926w = i9;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long a() {
        long j2;
        boolean z2 = this.f1906b == 1 && this.f1914k > 0;
        long j3 = this.f1917n;
        boolean zC = c();
        long j4 = this.f1912i;
        long j5 = this.h;
        long j6 = this.f1924u;
        int i2 = this.f1915l;
        I0.a.c("backoffPolicy", i2);
        int i3 = this.f1922s;
        if (j6 != Long.MAX_VALUE && zC) {
            if (i3 == 0) {
                return j6;
            }
            long j7 = j3 + 900000;
            return j6 < j7 ? j7 : j6;
        }
        if (z2) {
            int i4 = this.f1914k;
            long j8 = this.f1916m;
            long jScalb = i2 == 2 ? j8 * i4 : (long) Math.scalb(j8, i4 - 1);
            if (jScalb > 18000000) {
                jScalb = 18000000;
            }
            j2 = jScalb + j3;
        } else {
            long j9 = this.f1911g;
            if (zC) {
                long j10 = i3 == 0 ? j3 + j9 : j3 + j5;
                j2 = (j4 == j5 || i3 != 0) ? j10 : (j5 - j4) + j10;
            } else {
                j2 = j3 == -1 ? Long.MAX_VALUE : j3 + j9;
            }
        }
        return j2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean b() {
        return !z0.i.a(C0086d.f1461i, this.f1913j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean c() {
        return this.h != 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0153p)) {
            return false;
        }
        C0153p c0153p = (C0153p) obj;
        return z0.i.a(this.f1905a, c0153p.f1905a) && this.f1906b == c0153p.f1906b && z0.i.a(this.f1907c, c0153p.f1907c) && z0.i.a(this.f1908d, c0153p.f1908d) && z0.i.a(this.f1909e, c0153p.f1909e) && z0.i.a(this.f1910f, c0153p.f1910f) && this.f1911g == c0153p.f1911g && this.h == c0153p.h && this.f1912i == c0153p.f1912i && z0.i.a(this.f1913j, c0153p.f1913j) && this.f1914k == c0153p.f1914k && this.f1915l == c0153p.f1915l && this.f1916m == c0153p.f1916m && this.f1917n == c0153p.f1917n && this.f1918o == c0153p.f1918o && this.f1919p == c0153p.f1919p && this.f1920q == c0153p.f1920q && this.f1921r == c0153p.f1921r && this.f1922s == c0153p.f1922s && this.f1923t == c0153p.f1923t && this.f1924u == c0153p.f1924u && this.f1925v == c0153p.f1925v && this.f1926w == c0153p.f1926w;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v27, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iHashCode = (Long.hashCode(this.f1919p) + ((Long.hashCode(this.f1918o) + ((Long.hashCode(this.f1917n) + ((Long.hashCode(this.f1916m) + ((B.a(this.f1915l) + ((Integer.hashCode(this.f1914k) + ((this.f1913j.hashCode() + ((Long.hashCode(this.f1912i) + ((Long.hashCode(this.h) + ((Long.hashCode(this.f1911g) + ((this.f1910f.hashCode() + ((this.f1909e.hashCode() + ((this.f1908d.hashCode() + ((this.f1907c.hashCode() + ((B.a(this.f1906b) + (this.f1905a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        boolean z2 = this.f1920q;
        int i2 = z2;
        if (z2 != 0) {
            i2 = 1;
        }
        return Integer.hashCode(this.f1926w) + ((Integer.hashCode(this.f1925v) + ((Long.hashCode(this.f1924u) + ((Integer.hashCode(this.f1923t) + ((Integer.hashCode(this.f1922s) + ((B.a(this.f1921r) + ((iHashCode + i2) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "{WorkSpec: " + this.f1905a + '}';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C0153p(String str, int i2, String str2, String str3, androidx.work.h hVar, androidx.work.h hVar2, long j2, long j3, long j4, C0086d c0086d, int i3, int i4, long j5, long j6, long j7, long j8, boolean z2, int i5, int i6, long j9, int i7, int i8, int i9) {
        androidx.work.h hVar3;
        androidx.work.h hVar4;
        int i10 = (i9 & 2) != 0 ? 1 : i2;
        String name = (i9 & 8) != 0 ? OverwritingInputMerger.class.getName() : str3;
        if ((i9 & 16) != 0) {
            androidx.work.h hVar5 = androidx.work.h.f1476c;
            z0.i.d(hVar5, "EMPTY");
            hVar3 = hVar5;
        } else {
            hVar3 = hVar;
        }
        if ((i9 & 32) != 0) {
            androidx.work.h hVar6 = androidx.work.h.f1476c;
            z0.i.d(hVar6, "EMPTY");
            hVar4 = hVar6;
        } else {
            hVar4 = hVar2;
        }
        this(str, i10, str2, name, hVar3, hVar4, (i9 & 64) != 0 ? 0L : j2, (i9 & 128) != 0 ? 0L : j3, (i9 & 256) != 0 ? 0L : j4, (i9 & 512) != 0 ? C0086d.f1461i : c0086d, (i9 & 1024) != 0 ? 0 : i3, (i9 & 2048) != 0 ? 1 : i4, (i9 & 4096) != 0 ? 30000L : j5, (i9 & 8192) != 0 ? -1L : j6, (i9 & 16384) != 0 ? 0L : j7, (32768 & i9) != 0 ? -1L : j8, (65536 & i9) != 0 ? false : z2, (131072 & i9) == 0 ? i5 : 1, (262144 & i9) != 0 ? 0 : i6, 0, (1048576 & i9) != 0 ? Long.MAX_VALUE : j9, (2097152 & i9) != 0 ? 0 : i7, (i9 & 4194304) != 0 ? -256 : i8);
    }
}
