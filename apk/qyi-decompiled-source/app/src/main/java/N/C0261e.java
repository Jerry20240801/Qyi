package n;

/* renamed from: n.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0261e implements Cloneable {

    /* renamed from: e, reason: collision with root package name */
    public static final Object f2639e = new Object();

    /* renamed from: a, reason: collision with root package name */
    public boolean f2640a;

    /* renamed from: b, reason: collision with root package name */
    public long[] f2641b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f2642c;

    /* renamed from: d, reason: collision with root package name */
    public int f2643d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: clone()Ljava/lang/Object; */
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0261e clone() {
        try {
            C0261e c0261e = (C0261e) super.clone();
            c0261e.f2641b = (long[]) this.f2641b.clone();
            c0261e.f2642c = (Object[]) this.f2642c.clone();
            return c0261e;
        } catch (CloneNotSupportedException e2) {
            throw new AssertionError(e2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        int i2 = this.f2643d;
        long[] jArr = this.f2641b;
        Object[] objArr = this.f2642c;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            Object obj = objArr[i4];
            if (obj != f2639e) {
                if (i4 != i3) {
                    jArr[i3] = jArr[i4];
                    objArr[i3] = obj;
                    objArr[i4] = null;
                }
                i3++;
            }
        }
        this.f2640a = false;
        this.f2643d = i3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object c(long j2, Long l2) {
        Object obj;
        int iB = AbstractC0260d.b(this.f2641b, this.f2643d, j2);
        return (iB < 0 || (obj = this.f2642c[iB]) == f2639e) ? l2 : obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(long j2, Object obj) {
        int iB = AbstractC0260d.b(this.f2641b, this.f2643d, j2);
        if (iB >= 0) {
            this.f2642c[iB] = obj;
            return;
        }
        int i2 = ~iB;
        int i3 = this.f2643d;
        if (i2 < i3) {
            Object[] objArr = this.f2642c;
            if (objArr[i2] == f2639e) {
                this.f2641b[i2] = j2;
                objArr[i2] = obj;
                return;
            }
        }
        if (this.f2640a && i3 >= this.f2641b.length) {
            b();
            i2 = ~AbstractC0260d.b(this.f2641b, this.f2643d, j2);
        }
        int i4 = this.f2643d;
        if (i4 >= this.f2641b.length) {
            int i5 = (i4 + 1) * 8;
            int i6 = 4;
            while (true) {
                if (i6 >= 32) {
                    break;
                }
                int i7 = (1 << i6) - 12;
                if (i5 <= i7) {
                    i5 = i7;
                    break;
                }
                i6++;
            }
            int i8 = i5 / 8;
            long[] jArr = new long[i8];
            Object[] objArr2 = new Object[i8];
            long[] jArr2 = this.f2641b;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f2642c;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f2641b = jArr;
            this.f2642c = objArr2;
        }
        int i9 = this.f2643d - i2;
        if (i9 != 0) {
            long[] jArr3 = this.f2641b;
            int i10 = i2 + 1;
            System.arraycopy(jArr3, i2, jArr3, i10, i9);
            Object[] objArr4 = this.f2642c;
            System.arraycopy(objArr4, i2, objArr4, i10, this.f2643d - i2);
        }
        this.f2641b[i2] = j2;
        this.f2642c[i2] = obj;
        this.f2643d++;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        if (this.f2640a) {
            b();
        }
        int i2 = this.f2643d;
        if (i2 <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i2 * 28);
        sb.append('{');
        for (int i3 = 0; i3 < this.f2643d; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            if (this.f2640a) {
                b();
            }
            sb.append(this.f2641b[i3]);
            sb.append('=');
            if (this.f2640a) {
                b();
            }
            Object obj = this.f2642c[i3];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
