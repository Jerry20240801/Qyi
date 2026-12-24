package androidx.work;

import java.util.Set;

/* renamed from: androidx.work.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0086d {

    /* renamed from: i, reason: collision with root package name */
    public static final C0086d f1461i = new C0086d(1, false, false, false, false, -1, -1, n0.p.f2680b);

    /* renamed from: a, reason: collision with root package name */
    public final int f1462a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f1463b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f1464c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f1465d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f1466e;

    /* renamed from: f, reason: collision with root package name */
    public final long f1467f;

    /* renamed from: g, reason: collision with root package name */
    public final long f1468g;
    public final Set h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0086d(int i2, boolean z2, boolean z3, boolean z4, boolean z5, long j2, long j3, Set set) {
        I0.a.c("requiredNetworkType", i2);
        z0.i.e(set, "contentUriTriggers");
        this.f1462a = i2;
        this.f1463b = z2;
        this.f1464c = z3;
        this.f1465d = z4;
        this.f1466e = z5;
        this.f1467f = j2;
        this.f1468g = j3;
        this.h = set;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C0086d.class.equals(obj.getClass())) {
            return false;
        }
        C0086d c0086d = (C0086d) obj;
        if (this.f1463b == c0086d.f1463b && this.f1464c == c0086d.f1464c && this.f1465d == c0086d.f1465d && this.f1466e == c0086d.f1466e && this.f1467f == c0086d.f1467f && this.f1468g == c0086d.f1468g && this.f1462a == c0086d.f1462a) {
            return z0.i.a(this.h, c0086d.h);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iA = ((((((((androidx.fragment.app.B.a(this.f1462a) * 31) + (this.f1463b ? 1 : 0)) * 31) + (this.f1464c ? 1 : 0)) * 31) + (this.f1465d ? 1 : 0)) * 31) + (this.f1466e ? 1 : 0)) * 31;
        long j2 = this.f1467f;
        int i2 = (iA + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.f1468g;
        return this.h.hashCode() + ((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Constraints{requiredNetworkType=" + I0.a.e(this.f1462a) + ", requiresCharging=" + this.f1463b + ", requiresDeviceIdle=" + this.f1464c + ", requiresBatteryNotLow=" + this.f1465d + ", requiresStorageNotLow=" + this.f1466e + ", contentTriggerUpdateDelayMillis=" + this.f1467f + ", contentTriggerMaxDelayMillis=" + this.f1468g + ", contentUriTriggers=" + this.h + ", }";
    }

    public C0086d(C0086d c0086d) {
        z0.i.e(c0086d, "other");
        this.f1463b = c0086d.f1463b;
        this.f1464c = c0086d.f1464c;
        this.f1462a = c0086d.f1462a;
        this.f1465d = c0086d.f1465d;
        this.f1466e = c0086d.f1466e;
        this.h = c0086d.h;
        this.f1467f = c0086d.f1467f;
        this.f1468g = c0086d.f1468g;
    }
}
