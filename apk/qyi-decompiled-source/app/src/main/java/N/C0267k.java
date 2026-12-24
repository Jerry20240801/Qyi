package n;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* renamed from: n.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0267k {

    /* renamed from: e, reason: collision with root package name */
    public static Object[] f2661e;

    /* renamed from: f, reason: collision with root package name */
    public static int f2662f;

    /* renamed from: g, reason: collision with root package name */
    public static Object[] f2663g;
    public static int h;

    /* renamed from: b, reason: collision with root package name */
    public int[] f2664b = AbstractC0260d.f2637a;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f2665c = AbstractC0260d.f2638b;

    /* renamed from: d, reason: collision with root package name */
    public int f2666d = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void b(int[] iArr, Object[] objArr, int i2) {
        if (iArr.length == 8) {
            synchronized (C0267k.class) {
                try {
                    if (h < 10) {
                        objArr[0] = f2663g;
                        objArr[1] = iArr;
                        for (int i3 = (i2 << 1) - 1; i3 >= 2; i3--) {
                            objArr[i3] = null;
                        }
                        f2663g = objArr;
                        h++;
                    }
                } finally {
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (C0267k.class) {
                try {
                    if (f2662f < 10) {
                        objArr[0] = f2661e;
                        objArr[1] = iArr;
                        for (int i4 = (i2 << 1) - 1; i4 >= 2; i4--) {
                            objArr[i4] = null;
                        }
                        f2661e = objArr;
                        f2662f++;
                    }
                } finally {
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(int i2) {
        if (i2 == 8) {
            synchronized (C0267k.class) {
                try {
                    Object[] objArr = f2663g;
                    if (objArr != null) {
                        this.f2665c = objArr;
                        f2663g = (Object[]) objArr[0];
                        this.f2664b = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        h--;
                        return;
                    }
                } finally {
                }
            }
        } else if (i2 == 4) {
            synchronized (C0267k.class) {
                try {
                    Object[] objArr2 = f2661e;
                    if (objArr2 != null) {
                        this.f2665c = objArr2;
                        f2661e = (Object[]) objArr2[0];
                        this.f2664b = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        f2662f--;
                        return;
                    }
                } finally {
                }
            }
        }
        this.f2664b = new int[i2];
        this.f2665c = new Object[i2 << 1];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int c(int i2, Object obj) {
        int i3 = this.f2666d;
        if (i3 == 0) {
            return -1;
        }
        try {
            int iA = AbstractC0260d.a(i3, i2, this.f2664b);
            if (iA < 0 || obj.equals(this.f2665c[iA << 1])) {
                return iA;
            }
            int i4 = iA + 1;
            while (i4 < i3 && this.f2664b[i4] == i2) {
                if (obj.equals(this.f2665c[i4 << 1])) {
                    return i4;
                }
                i4++;
            }
            for (int i5 = iA - 1; i5 >= 0 && this.f2664b[i5] == i2; i5--) {
                if (obj.equals(this.f2665c[i5 << 1])) {
                    return i5;
                }
            }
            return ~i4;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void clear() {
        int i2 = this.f2666d;
        if (i2 > 0) {
            int[] iArr = this.f2664b;
            Object[] objArr = this.f2665c;
            this.f2664b = AbstractC0260d.f2637a;
            this.f2665c = AbstractC0260d.f2638b;
            this.f2666d = 0;
            b(iArr, objArr, i2);
        }
        if (this.f2666d > 0) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean containsKey(Object obj) {
        return d(obj) >= 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean containsValue(Object obj) {
        return f(obj) >= 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int d(Object obj) {
        return obj == null ? e() : c(obj.hashCode(), obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int e() {
        int i2 = this.f2666d;
        if (i2 == 0) {
            return -1;
        }
        try {
            int iA = AbstractC0260d.a(i2, 0, this.f2664b);
            if (iA < 0 || this.f2665c[iA << 1] == null) {
                return iA;
            }
            int i3 = iA + 1;
            while (i3 < i2 && this.f2664b[i3] == 0) {
                if (this.f2665c[i3 << 1] == null) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = iA - 1; i4 >= 0 && this.f2664b[i4] == 0; i4--) {
                if (this.f2665c[i4 << 1] == null) {
                    return i4;
                }
            }
            return ~i3;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0267k) {
            C0267k c0267k = (C0267k) obj;
            if (this.f2666d != c0267k.f2666d) {
                return false;
            }
            for (int i2 = 0; i2 < this.f2666d; i2++) {
                try {
                    Object objG = g(i2);
                    Object objI = i(i2);
                    Object orDefault = c0267k.getOrDefault(objG, null);
                    if (objI == null) {
                        if (orDefault != null || !c0267k.containsKey(objG)) {
                            return false;
                        }
                    } else if (!objI.equals(orDefault)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (this.f2666d != map.size()) {
                return false;
            }
            for (int i3 = 0; i3 < this.f2666d; i3++) {
                try {
                    Object objG2 = g(i3);
                    Object objI2 = i(i3);
                    Object obj2 = map.get(objG2);
                    if (objI2 == null) {
                        if (obj2 != null || !map.containsKey(objG2)) {
                            return false;
                        }
                    } else if (!objI2.equals(obj2)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused2) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int f(Object obj) {
        int i2 = this.f2666d * 2;
        Object[] objArr = this.f2665c;
        if (obj == null) {
            for (int i3 = 1; i3 < i2; i3 += 2) {
                if (objArr[i3] == null) {
                    return i3 >> 1;
                }
            }
            return -1;
        }
        for (int i4 = 1; i4 < i2; i4 += 2) {
            if (obj.equals(objArr[i4])) {
                return i4 >> 1;
            }
        }
        return -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object g(int i2) {
        return this.f2665c[i2 << 1];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object get(Object obj) {
        return getOrDefault(obj, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object getOrDefault(Object obj, Object obj2) {
        int iD = d(obj);
        return iD >= 0 ? this.f2665c[(iD << 1) + 1] : obj2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object h(int i2) {
        Object[] objArr = this.f2665c;
        int i3 = i2 << 1;
        Object obj = objArr[i3 + 1];
        int i4 = this.f2666d;
        int i5 = 0;
        if (i4 <= 1) {
            b(this.f2664b, objArr, i4);
            this.f2664b = AbstractC0260d.f2637a;
            this.f2665c = AbstractC0260d.f2638b;
        } else {
            int i6 = i4 - 1;
            int[] iArr = this.f2664b;
            if (iArr.length <= 8 || i4 >= iArr.length / 3) {
                if (i2 < i6) {
                    int i7 = i2 + 1;
                    int i8 = i6 - i2;
                    System.arraycopy(iArr, i7, iArr, i2, i8);
                    Object[] objArr2 = this.f2665c;
                    System.arraycopy(objArr2, i7 << 1, objArr2, i3, i8 << 1);
                }
                Object[] objArr3 = this.f2665c;
                int i9 = i6 << 1;
                objArr3[i9] = null;
                objArr3[i9 + 1] = null;
            } else {
                a(i4 > 8 ? i4 + (i4 >> 1) : 8);
                if (i4 != this.f2666d) {
                    throw new ConcurrentModificationException();
                }
                if (i2 > 0) {
                    System.arraycopy(iArr, 0, this.f2664b, 0, i2);
                    System.arraycopy(objArr, 0, this.f2665c, 0, i3);
                }
                if (i2 < i6) {
                    int i10 = i2 + 1;
                    int i11 = i6 - i2;
                    System.arraycopy(iArr, i10, this.f2664b, i2, i11);
                    System.arraycopy(objArr, i10 << 1, this.f2665c, i3, i11 << 1);
                }
            }
            i5 = i6;
        }
        if (i4 != this.f2666d) {
            throw new ConcurrentModificationException();
        }
        this.f2666d = i5;
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int[] iArr = this.f2664b;
        Object[] objArr = this.f2665c;
        int i2 = this.f2666d;
        int i3 = 1;
        int i4 = 0;
        int iHashCode = 0;
        while (i4 < i2) {
            Object obj = objArr[i3];
            iHashCode += (obj == null ? 0 : obj.hashCode()) ^ iArr[i4];
            i4++;
            i3 += 2;
        }
        return iHashCode;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object i(int i2) {
        return this.f2665c[(i2 << 1) + 1];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean isEmpty() {
        return this.f2666d <= 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object put(Object obj, Object obj2) {
        int i2;
        int iC;
        int i3 = this.f2666d;
        if (obj == null) {
            iC = e();
            i2 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i2 = iHashCode;
            iC = c(iHashCode, obj);
        }
        if (iC >= 0) {
            int i4 = (iC << 1) + 1;
            Object[] objArr = this.f2665c;
            Object obj3 = objArr[i4];
            objArr[i4] = obj2;
            return obj3;
        }
        int i5 = ~iC;
        int[] iArr = this.f2664b;
        if (i3 >= iArr.length) {
            int i6 = 8;
            if (i3 >= 8) {
                i6 = (i3 >> 1) + i3;
            } else if (i3 < 4) {
                i6 = 4;
            }
            Object[] objArr2 = this.f2665c;
            a(i6);
            if (i3 != this.f2666d) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f2664b;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.f2665c, 0, objArr2.length);
            }
            b(iArr, objArr2, i3);
        }
        if (i5 < i3) {
            int[] iArr3 = this.f2664b;
            int i7 = i5 + 1;
            System.arraycopy(iArr3, i5, iArr3, i7, i3 - i5);
            Object[] objArr3 = this.f2665c;
            System.arraycopy(objArr3, i5 << 1, objArr3, i7 << 1, (this.f2666d - i5) << 1);
        }
        int i8 = this.f2666d;
        if (i3 == i8) {
            int[] iArr4 = this.f2664b;
            if (i5 < iArr4.length) {
                iArr4[i5] = i2;
                Object[] objArr4 = this.f2665c;
                int i9 = i5 << 1;
                objArr4[i9] = obj;
                objArr4[i9 + 1] = obj2;
                this.f2666d = i8 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object putIfAbsent(Object obj, Object obj2) {
        Object orDefault = getOrDefault(obj, null);
        return orDefault == null ? put(obj, obj2) : orDefault;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object remove(Object obj) {
        int iD = d(obj);
        if (iD >= 0) {
            return h(iD);
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object replace(Object obj, Object obj2) {
        int iD = d(obj);
        if (iD < 0) {
            return null;
        }
        int i2 = (iD << 1) + 1;
        Object[] objArr = this.f2665c;
        Object obj3 = objArr[i2];
        objArr[i2] = obj2;
        return obj3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int size() {
        return this.f2666d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f2666d * 28);
        sb.append('{');
        for (int i2 = 0; i2 < this.f2666d; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object objG = g(i2);
            if (objG != this) {
                sb.append(objG);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object objI = i(i2);
            if (objI != this) {
                sb.append(objI);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public final boolean remove(Object obj, Object obj2) {
        int iD = d(obj);
        if (iD < 0) {
            return false;
        }
        Object objI = i(iD);
        if (obj2 != objI && (obj2 == null || !obj2.equals(objI))) {
            return false;
        }
        h(iD);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int iD = d(obj);
        if (iD < 0) {
            return false;
        }
        Object objI = i(iD);
        if (objI != obj2 && (obj2 == null || !obj2.equals(objI))) {
            return false;
        }
        int i2 = (iD << 1) + 1;
        Object[] objArr = this.f2665c;
        Object obj4 = objArr[i2];
        objArr[i2] = obj3;
        return true;
    }
}
