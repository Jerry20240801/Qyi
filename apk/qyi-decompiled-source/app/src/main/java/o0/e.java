package o0;

import g0.AbstractC0143f;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import z0.i;

/* loaded from: classes.dex */
public final class e implements Map, Serializable {

    /* renamed from: o, reason: collision with root package name */
    public static final e f2718o;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f2719b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f2720c;

    /* renamed from: d, reason: collision with root package name */
    public int[] f2721d;

    /* renamed from: e, reason: collision with root package name */
    public int[] f2722e;

    /* renamed from: f, reason: collision with root package name */
    public int f2723f;

    /* renamed from: g, reason: collision with root package name */
    public int f2724g;
    public int h;

    /* renamed from: i, reason: collision with root package name */
    public int f2725i;

    /* renamed from: j, reason: collision with root package name */
    public int f2726j;

    /* renamed from: k, reason: collision with root package name */
    public f f2727k;

    /* renamed from: l, reason: collision with root package name */
    public g f2728l;

    /* renamed from: m, reason: collision with root package name */
    public f f2729m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f2730n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        e eVar = new e(0);
        eVar.f2730n = true;
        f2718o = eVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public e() {
        this(8);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a(Object obj) {
        c();
        while (true) {
            int i2 = i(obj);
            int i3 = this.f2723f * 2;
            int length = this.f2722e.length / 2;
            if (i3 > length) {
                i3 = length;
            }
            int i4 = 0;
            while (true) {
                int[] iArr = this.f2722e;
                int i5 = iArr[i2];
                if (i5 <= 0) {
                    int i6 = this.f2724g;
                    Object[] objArr = this.f2719b;
                    if (i6 < objArr.length) {
                        int i7 = i6 + 1;
                        this.f2724g = i7;
                        objArr[i6] = obj;
                        this.f2721d[i6] = i2;
                        iArr[i2] = i7;
                        this.f2726j++;
                        this.f2725i++;
                        if (i4 > this.f2723f) {
                            this.f2723f = i4;
                        }
                        return i6;
                    }
                    f(1);
                } else {
                    if (i.a(this.f2719b[i5 - 1], obj)) {
                        return -i5;
                    }
                    i4++;
                    if (i4 > i3) {
                        j(this.f2722e.length * 2);
                        break;
                    }
                    i2 = i2 == 0 ? this.f2722e.length - 1 : i2 - 1;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final e b() {
        c();
        this.f2730n = true;
        if (this.f2726j > 0) {
            return this;
        }
        e eVar = f2718o;
        i.c(eVar, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return eVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        if (this.f2730n) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map
    public final void clear() {
        int i2;
        c();
        int i3 = new C0.c(0, this.f2724g - 1, 1).f114c;
        boolean z2 = i3 >= 0;
        int i4 = z2 ? 0 : i3;
        while (z2) {
            if (i4 != i3) {
                i2 = i4 + 1;
            } else {
                if (!z2) {
                    throw new NoSuchElementException();
                }
                z2 = false;
                i2 = i4;
            }
            int[] iArr = this.f2721d;
            int i5 = iArr[i4];
            if (i5 >= 0) {
                this.f2722e[i5] = 0;
                iArr[i4] = -1;
            }
            i4 = i2;
        }
        AbstractC0143f.y(this.f2719b, 0, this.f2724g);
        Object[] objArr = this.f2720c;
        if (objArr != null) {
            AbstractC0143f.y(objArr, 0, this.f2724g);
        }
        this.f2726j = 0;
        this.f2724g = 0;
        this.f2725i++;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return g(obj) >= 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return h(obj) >= 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean d(Collection collection) {
        i.e(collection, "m");
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    if (!e((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean e(Map.Entry entry) {
        i.e(entry, "entry");
        int iG = g(entry.getKey());
        if (iG < 0) {
            return false;
        }
        Object[] objArr = this.f2720c;
        i.b(objArr);
        return i.a(objArr[iG], entry.getValue());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map
    public final Set entrySet() {
        f fVar = this.f2729m;
        if (fVar != null) {
            return fVar;
        }
        f fVar2 = new f(this, 0);
        this.f2729m = fVar2;
        return fVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Map) {
                Map map = (Map) obj;
                if (this.f2726j != map.size() || !d(map.entrySet())) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(int i2) {
        Object[] objArrCopyOf;
        Object[] objArr = this.f2719b;
        int length = objArr.length;
        int i3 = this.f2724g;
        int i4 = length - i3;
        int i5 = i3 - this.f2726j;
        if (i4 < i2 && i4 + i5 >= i2 && i5 >= objArr.length / 4) {
            j(this.f2722e.length);
            return;
        }
        int i6 = i3 + i2;
        if (i6 < 0) {
            throw new OutOfMemoryError();
        }
        if (i6 > objArr.length) {
            int length2 = objArr.length;
            int i7 = length2 + (length2 >> 1);
            if (i7 - i6 < 0) {
                i7 = i6;
            }
            if (i7 - 2147483639 > 0) {
                i7 = i6 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            Object[] objArrCopyOf2 = Arrays.copyOf(objArr, i7);
            i.d(objArrCopyOf2, "copyOf(...)");
            this.f2719b = objArrCopyOf2;
            Object[] objArr2 = this.f2720c;
            if (objArr2 != null) {
                objArrCopyOf = Arrays.copyOf(objArr2, i7);
                i.d(objArrCopyOf, "copyOf(...)");
            } else {
                objArrCopyOf = null;
            }
            this.f2720c = objArrCopyOf;
            int[] iArrCopyOf = Arrays.copyOf(this.f2721d, i7);
            i.d(iArrCopyOf, "copyOf(...)");
            this.f2721d = iArrCopyOf;
            if (i7 < 1) {
                i7 = 1;
            }
            int iHighestOneBit = Integer.highestOneBit(i7 * 3);
            if (iHighestOneBit > this.f2722e.length) {
                j(iHighestOneBit);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int g(Object obj) {
        int i2 = i(obj);
        int i3 = this.f2723f;
        while (true) {
            int i4 = this.f2722e[i2];
            if (i4 == 0) {
                return -1;
            }
            if (i4 > 0) {
                int i5 = i4 - 1;
                if (i.a(this.f2719b[i5], obj)) {
                    return i5;
                }
            }
            i3--;
            if (i3 < 0) {
                return -1;
            }
            i2 = i2 == 0 ? this.f2722e.length - 1 : i2 - 1;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map
    public final Object get(Object obj) {
        int iG = g(obj);
        if (iG < 0) {
            return null;
        }
        Object[] objArr = this.f2720c;
        i.b(objArr);
        return objArr[iG];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int h(Object obj) {
        int i2 = this.f2724g;
        while (true) {
            i2--;
            if (i2 < 0) {
                return -1;
            }
            if (this.f2721d[i2] >= 0) {
                Object[] objArr = this.f2720c;
                i.b(objArr);
                if (i.a(objArr[i2], obj)) {
                    return i2;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map
    public final int hashCode() {
        c cVar = new c(this, 0);
        int i2 = 0;
        while (cVar.hasNext()) {
            int i3 = cVar.f8a;
            e eVar = (e) cVar.f11d;
            if (i3 >= eVar.f2724g) {
                throw new NoSuchElementException();
            }
            cVar.f8a = i3 + 1;
            cVar.f9b = i3;
            Object obj = eVar.f2719b[i3];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = eVar.f2720c;
            i.b(objArr);
            Object obj2 = objArr[cVar.f9b];
            int iHashCode2 = obj2 != null ? obj2.hashCode() : 0;
            cVar.f();
            i2 += iHashCode ^ iHashCode2;
        }
        return i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int i(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f2726j == 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0066, code lost:
    
        r3[r0] = r7;
        r6.f2721d[r2] = r0;
        r2 = r7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(int i2) {
        int i3;
        this.f2725i++;
        int i4 = 0;
        if (this.f2724g > this.f2726j) {
            Object[] objArr = this.f2720c;
            int i5 = 0;
            int i6 = 0;
            while (true) {
                i3 = this.f2724g;
                if (i5 >= i3) {
                    break;
                }
                if (this.f2721d[i5] >= 0) {
                    Object[] objArr2 = this.f2719b;
                    objArr2[i6] = objArr2[i5];
                    if (objArr != null) {
                        objArr[i6] = objArr[i5];
                    }
                    i6++;
                }
                i5++;
            }
            AbstractC0143f.y(this.f2719b, i6, i3);
            if (objArr != null) {
                AbstractC0143f.y(objArr, i6, this.f2724g);
            }
            this.f2724g = i6;
        }
        int[] iArr = this.f2722e;
        if (i2 != iArr.length) {
            this.f2722e = new int[i2];
            this.h = Integer.numberOfLeadingZeros(i2) + 1;
        } else {
            Arrays.fill(iArr, 0, iArr.length, 0);
        }
        while (i4 < this.f2724g) {
            int i7 = i4 + 1;
            int i8 = i(this.f2719b[i4]);
            int i9 = this.f2723f;
            while (true) {
                int[] iArr2 = this.f2722e;
                if (iArr2[i8] == 0) {
                    break;
                }
                i9--;
                if (i9 < 0) {
                    throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                }
                i8 = i8 == 0 ? iArr2.length - 1 : i8 - 1;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0062 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[LOOP:0: B:6:0x001e->B:30:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(int i2) {
        Object[] objArr = this.f2719b;
        i.e(objArr, "<this>");
        objArr[i2] = null;
        int length = this.f2721d[i2];
        int i3 = this.f2723f * 2;
        int length2 = this.f2722e.length / 2;
        if (i3 > length2) {
            i3 = length2;
        }
        int i4 = i3;
        int i5 = 0;
        int i6 = length;
        while (true) {
            length = length == 0 ? this.f2722e.length - 1 : length - 1;
            i5++;
            if (i5 > this.f2723f) {
                this.f2722e[i6] = 0;
                break;
            }
            int[] iArr = this.f2722e;
            int i7 = iArr[length];
            if (i7 == 0) {
                iArr[i6] = 0;
                break;
            }
            if (i7 < 0) {
                iArr[i6] = -1;
            } else {
                int i8 = i7 - 1;
                int i9 = i(this.f2719b[i8]) - length;
                int[] iArr2 = this.f2722e;
                if ((i9 & (iArr2.length - 1)) >= i5) {
                    iArr2[i6] = i7;
                    this.f2721d[i8] = i6;
                }
                i4--;
                if (i4 >= 0) {
                    this.f2722e[i6] = -1;
                    break;
                }
            }
            i6 = length;
            i5 = 0;
            i4--;
            if (i4 >= 0) {
            }
        }
        this.f2721d[i2] = -1;
        this.f2726j--;
        this.f2725i++;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map
    public final Set keySet() {
        f fVar = this.f2727k;
        if (fVar != null) {
            return fVar;
        }
        f fVar2 = new f(this, 1);
        this.f2727k = fVar2;
        return fVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        c();
        int iA = a(obj);
        Object[] objArr = this.f2720c;
        if (objArr == null) {
            int length = this.f2719b.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.".toString());
            }
            objArr = new Object[length];
            this.f2720c = objArr;
        }
        if (iA >= 0) {
            objArr[iA] = obj2;
            return null;
        }
        int i2 = (-iA) - 1;
        Object obj3 = objArr[i2];
        objArr[i2] = obj2;
        return obj3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map
    public final void putAll(Map map) {
        i.e(map, "from");
        c();
        Set<Map.Entry> setEntrySet = map.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        f(setEntrySet.size());
        for (Map.Entry entry : setEntrySet) {
            int iA = a(entry.getKey());
            Object[] objArr = this.f2720c;
            if (objArr == null) {
                int length = this.f2719b.length;
                if (length < 0) {
                    throw new IllegalArgumentException("capacity must be non-negative.".toString());
                }
                objArr = new Object[length];
                this.f2720c = objArr;
            }
            if (iA >= 0) {
                objArr[iA] = entry.getValue();
            } else {
                int i2 = (-iA) - 1;
                if (!i.a(entry.getValue(), objArr[i2])) {
                    objArr[i2] = entry.getValue();
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map
    public final Object remove(Object obj) {
        c();
        int iG = g(obj);
        if (iG < 0) {
            iG = -1;
        } else {
            k(iG);
        }
        if (iG < 0) {
            return null;
        }
        Object[] objArr = this.f2720c;
        i.b(objArr);
        Object obj2 = objArr[iG];
        objArr[iG] = null;
        return obj2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map
    public final int size() {
        return this.f2726j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        StringBuilder sb = new StringBuilder((this.f2726j * 3) + 2);
        sb.append("{");
        c cVar = new c(this, 0);
        int i2 = 0;
        while (cVar.hasNext()) {
            if (i2 > 0) {
                sb.append(", ");
            }
            int i3 = cVar.f8a;
            e eVar = (e) cVar.f11d;
            if (i3 >= eVar.f2724g) {
                throw new NoSuchElementException();
            }
            cVar.f8a = i3 + 1;
            cVar.f9b = i3;
            Object obj = eVar.f2719b[i3];
            if (obj == eVar) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = eVar.f2720c;
            i.b(objArr);
            Object obj2 = objArr[cVar.f9b];
            if (obj2 == eVar) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            cVar.f();
            i2++;
        }
        sb.append("}");
        String string = sb.toString();
        i.d(string, "toString(...)");
        return string;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map
    public final Collection values() {
        g gVar = this.f2728l;
        if (gVar != null) {
            return gVar;
        }
        g gVar2 = new g(this);
        this.f2728l = gVar2;
        return gVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public e(int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.".toString());
        }
        Object[] objArr = new Object[i2];
        int[] iArr = new int[i2];
        int iHighestOneBit = Integer.highestOneBit((i2 < 1 ? 1 : i2) * 3);
        this.f2719b = objArr;
        this.f2720c = null;
        this.f2721d = iArr;
        this.f2722e = new int[iHighestOneBit];
        this.f2723f = 2;
        this.f2724g = 0;
        this.h = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
    }
}
