package n;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: n.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0259c implements Collection, Set {

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f2628f = new int[0];

    /* renamed from: g, reason: collision with root package name */
    public static final Object[] f2629g = new Object[0];
    public static Object[] h;

    /* renamed from: i, reason: collision with root package name */
    public static int f2630i;

    /* renamed from: j, reason: collision with root package name */
    public static Object[] f2631j;

    /* renamed from: k, reason: collision with root package name */
    public static int f2632k;

    /* renamed from: b, reason: collision with root package name */
    public int[] f2633b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f2634c;

    /* renamed from: d, reason: collision with root package name */
    public int f2635d;

    /* renamed from: e, reason: collision with root package name */
    public C0257a f2636e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0259c(int i2) {
        if (i2 == 0) {
            this.f2633b = f2628f;
            this.f2634c = f2629g;
        } else {
            a(i2);
        }
        this.f2635d = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void b(int[] iArr, Object[] objArr, int i2) {
        if (iArr.length == 8) {
            synchronized (C0259c.class) {
                try {
                    if (f2632k < 10) {
                        objArr[0] = f2631j;
                        objArr[1] = iArr;
                        for (int i3 = i2 - 1; i3 >= 2; i3--) {
                            objArr[i3] = null;
                        }
                        f2631j = objArr;
                        f2632k++;
                    }
                } finally {
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (C0259c.class) {
                try {
                    if (f2630i < 10) {
                        objArr[0] = h;
                        objArr[1] = iArr;
                        for (int i4 = i2 - 1; i4 >= 2; i4--) {
                            objArr[i4] = null;
                        }
                        h = objArr;
                        f2630i++;
                    }
                } finally {
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(int i2) {
        if (i2 == 8) {
            synchronized (C0259c.class) {
                try {
                    Object[] objArr = f2631j;
                    if (objArr != null) {
                        this.f2634c = objArr;
                        f2631j = (Object[]) objArr[0];
                        this.f2633b = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        f2632k--;
                        return;
                    }
                } finally {
                }
            }
        } else if (i2 == 4) {
            synchronized (C0259c.class) {
                try {
                    Object[] objArr2 = h;
                    if (objArr2 != null) {
                        this.f2634c = objArr2;
                        h = (Object[]) objArr2[0];
                        this.f2633b = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        f2630i--;
                        return;
                    }
                } finally {
                }
            }
        }
        this.f2633b = new int[i2];
        this.f2634c = new Object[i2];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i2;
        int iC;
        if (obj == null) {
            iC = d();
            i2 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i2 = iHashCode;
            iC = c(iHashCode, obj);
        }
        if (iC >= 0) {
            return false;
        }
        int i3 = ~iC;
        int i4 = this.f2635d;
        int[] iArr = this.f2633b;
        if (i4 >= iArr.length) {
            int i5 = 8;
            if (i4 >= 8) {
                i5 = (i4 >> 1) + i4;
            } else if (i4 < 4) {
                i5 = 4;
            }
            Object[] objArr = this.f2634c;
            a(i5);
            int[] iArr2 = this.f2633b;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f2634c, 0, objArr.length);
            }
            b(iArr, objArr, this.f2635d);
        }
        int i6 = this.f2635d;
        if (i3 < i6) {
            int[] iArr3 = this.f2633b;
            int i7 = i3 + 1;
            System.arraycopy(iArr3, i3, iArr3, i7, i6 - i3);
            Object[] objArr2 = this.f2634c;
            System.arraycopy(objArr2, i3, objArr2, i7, this.f2635d - i3);
        }
        this.f2633b[i3] = i2;
        this.f2634c[i3] = obj;
        this.f2635d++;
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        int size = collection.size() + this.f2635d;
        int[] iArr = this.f2633b;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.f2634c;
            a(size);
            int i2 = this.f2635d;
            if (i2 > 0) {
                System.arraycopy(iArr, 0, this.f2633b, 0, i2);
                System.arraycopy(objArr, 0, this.f2634c, 0, this.f2635d);
            }
            b(iArr, objArr, this.f2635d);
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int c(int i2, Object obj) {
        int i3 = this.f2635d;
        if (i3 == 0) {
            return -1;
        }
        int iA = AbstractC0260d.a(i3, i2, this.f2633b);
        if (iA < 0 || obj.equals(this.f2634c[iA])) {
            return iA;
        }
        int i4 = iA + 1;
        while (i4 < i3 && this.f2633b[i4] == i2) {
            if (obj.equals(this.f2634c[i4])) {
                return i4;
            }
            i4++;
        }
        for (int i5 = iA - 1; i5 >= 0 && this.f2633b[i5] == i2; i5--) {
            if (obj.equals(this.f2634c[i5])) {
                return i5;
            }
        }
        return ~i4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        int i2 = this.f2635d;
        if (i2 != 0) {
            b(this.f2633b, this.f2634c, i2);
            this.f2633b = f2628f;
            this.f2634c = f2629g;
            this.f2635d = 0;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int d() {
        int i2 = this.f2635d;
        if (i2 == 0) {
            return -1;
        }
        int iA = AbstractC0260d.a(i2, 0, this.f2633b);
        if (iA < 0 || this.f2634c[iA] == null) {
            return iA;
        }
        int i3 = iA + 1;
        while (i3 < i2 && this.f2633b[i3] == 0) {
            if (this.f2634c[i3] == null) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iA - 1; i4 >= 0 && this.f2633b[i4] == 0; i4--) {
            if (this.f2634c[i4] == null) {
                return i4;
            }
        }
        return ~i3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(int i2) {
        Object[] objArr = this.f2634c;
        Object obj = objArr[i2];
        int i3 = this.f2635d;
        if (i3 <= 1) {
            b(this.f2633b, objArr, i3);
            this.f2633b = f2628f;
            this.f2634c = f2629g;
            this.f2635d = 0;
            return;
        }
        int[] iArr = this.f2633b;
        if (iArr.length <= 8 || i3 >= iArr.length / 3) {
            int i4 = i3 - 1;
            this.f2635d = i4;
            if (i2 < i4) {
                int i5 = i2 + 1;
                System.arraycopy(iArr, i5, iArr, i2, i4 - i2);
                Object[] objArr2 = this.f2634c;
                System.arraycopy(objArr2, i5, objArr2, i2, this.f2635d - i2);
            }
            this.f2634c[this.f2635d] = null;
            return;
        }
        a(i3 > 8 ? i3 + (i3 >> 1) : 8);
        this.f2635d--;
        if (i2 > 0) {
            System.arraycopy(iArr, 0, this.f2633b, 0, i2);
            System.arraycopy(objArr, 0, this.f2634c, 0, i2);
        }
        int i6 = this.f2635d;
        if (i2 < i6) {
            int i7 = i2 + 1;
            System.arraycopy(iArr, i7, this.f2633b, i2, i6 - i2);
            System.arraycopy(objArr, i7, this.f2634c, i2, this.f2635d - i2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (this.f2635d != set.size()) {
                return false;
            }
            for (int i2 = 0; i2 < this.f2635d; i2++) {
                try {
                    if (!set.contains(this.f2634c[i2])) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f2633b;
        int i2 = this.f2635d;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            i3 += iArr[i4];
        }
        return i3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int indexOf(Object obj) {
        return obj == null ? d() : c(obj.hashCode(), obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f2635d <= 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        if (this.f2636e == null) {
            this.f2636e = new C0257a(1, this);
        }
        C0257a c0257a = this.f2636e;
        if (((C0264h) c0257a.f561b) == null) {
            c0257a.f561b = new C0264h(c0257a, 1);
        }
        return ((C0264h) c0257a.f561b).iterator();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        e(iIndexOf);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        boolean z2 = false;
        for (int i2 = this.f2635d - 1; i2 >= 0; i2--) {
            if (!collection.contains(this.f2634c[i2])) {
                e(i2);
                z2 = true;
            }
        }
        return z2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f2635d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        int i2 = this.f2635d;
        Object[] objArr = new Object[i2];
        System.arraycopy(this.f2634c, 0, objArr, 0, i2);
        return objArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f2635d * 14);
        sb.append('{');
        for (int i2 = 0; i2 < this.f2635d; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object obj = this.f2634c[i2];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        if (objArr.length < this.f2635d) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), this.f2635d);
        }
        System.arraycopy(this.f2634c, 0, objArr, 0, this.f2635d);
        int length = objArr.length;
        int i2 = this.f2635d;
        if (length > i2) {
            objArr[i2] = null;
        }
        return objArr;
    }
}
