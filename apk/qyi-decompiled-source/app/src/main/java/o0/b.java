package o0;

import g0.AbstractC0143f;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import n0.AbstractC0269a;
import n0.AbstractC0273e;
import z0.i;

/* loaded from: classes.dex */
public final class b extends AbstractC0269a implements RandomAccess, Serializable {
    public static final b h;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f2709b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2710c;

    /* renamed from: d, reason: collision with root package name */
    public int f2711d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f2712e;

    /* renamed from: f, reason: collision with root package name */
    public final b f2713f;

    /* renamed from: g, reason: collision with root package name */
    public final b f2714g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        b bVar = new b(0);
        bVar.f2712e = true;
        h = bVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public b(Object[] objArr, int i2, int i3, boolean z2, b bVar, b bVar2) {
        this.f2709b = objArr;
        this.f2710c = i2;
        this.f2711d = i3;
        this.f2712e = z2;
        this.f2713f = bVar;
        this.f2714g = bVar2;
        if (bVar != null) {
            ((AbstractList) this).modCount = ((AbstractList) bVar).modCount;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // n0.AbstractC0269a
    public final int a() {
        f();
        return this.f2711d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        g();
        f();
        e(this.f2710c + this.f2711d, obj);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        i.e(collection, "elements");
        g();
        f();
        int size = collection.size();
        d(this.f2710c + this.f2711d, collection, size);
        return size > 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // n0.AbstractC0269a
    public final Object b(int i2) {
        g();
        f();
        int i3 = this.f2711d;
        if (i2 >= 0 && i2 < i3) {
            return i(this.f2710c + i2);
        }
        throw new IndexOutOfBoundsException("index: " + i2 + ", size: " + i3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        g();
        f();
        j(this.f2710c, this.f2711d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(int i2, Collection collection, int i3) {
        ((AbstractList) this).modCount++;
        b bVar = this.f2713f;
        if (bVar != null) {
            bVar.d(i2, collection, i3);
            this.f2709b = bVar.f2709b;
            this.f2711d += i3;
        } else {
            h(i2, i3);
            Iterator it = collection.iterator();
            for (int i4 = 0; i4 < i3; i4++) {
                this.f2709b[i2 + i4] = it.next();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(int i2, Object obj) {
        ((AbstractList) this).modCount++;
        b bVar = this.f2713f;
        if (bVar == null) {
            h(i2, 1);
            this.f2709b[i2] = obj;
        } else {
            bVar.e(i2, obj);
            this.f2709b = bVar.f2709b;
            this.f2711d++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        f();
        if (obj != this) {
            if (!(obj instanceof List)) {
                return false;
            }
            List list = (List) obj;
            Object[] objArr = this.f2709b;
            int i2 = this.f2711d;
            if (i2 != list.size()) {
                return false;
            }
            for (int i3 = 0; i3 < i2; i3++) {
                if (!i.a(objArr[this.f2710c + i3], list.get(i3))) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f() {
        b bVar = this.f2714g;
        if (bVar != null && ((AbstractList) bVar).modCount != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g() {
        b bVar;
        if (this.f2712e || ((bVar = this.f2714g) != null && bVar.f2712e)) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        f();
        int i3 = this.f2711d;
        if (i2 >= 0 && i2 < i3) {
            return this.f2709b[this.f2710c + i2];
        }
        throw new IndexOutOfBoundsException("index: " + i2 + ", size: " + i3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(int i2, int i3) {
        int i4 = this.f2711d + i3;
        if (i4 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.f2709b;
        if (i4 > objArr.length) {
            int length = objArr.length;
            int i5 = length + (length >> 1);
            if (i5 - i4 < 0) {
                i5 = i4;
            }
            if (i5 - 2147483639 > 0) {
                i5 = i4 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            Object[] objArrCopyOf = Arrays.copyOf(objArr, i5);
            i.d(objArrCopyOf, "copyOf(...)");
            this.f2709b = objArrCopyOf;
        }
        Object[] objArr2 = this.f2709b;
        AbstractC0273e.z(objArr2, objArr2, i2 + i3, i2, this.f2710c + this.f2711d);
        this.f2711d += i3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        f();
        Object[] objArr = this.f2709b;
        int i2 = this.f2711d;
        int iHashCode = 1;
        for (int i3 = 0; i3 < i2; i3++) {
            Object obj = objArr[this.f2710c + i3];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object i(int i2) {
        ((AbstractList) this).modCount++;
        b bVar = this.f2713f;
        if (bVar != null) {
            this.f2711d--;
            return bVar.i(i2);
        }
        Object[] objArr = this.f2709b;
        Object obj = objArr[i2];
        int i3 = this.f2711d;
        int i4 = this.f2710c;
        AbstractC0273e.z(objArr, objArr, i2, i2 + 1, i3 + i4);
        Object[] objArr2 = this.f2709b;
        int i5 = (i4 + this.f2711d) - 1;
        i.e(objArr2, "<this>");
        objArr2[i5] = null;
        this.f2711d--;
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        f();
        for (int i2 = 0; i2 < this.f2711d; i2++) {
            if (i.a(this.f2709b[this.f2710c + i2], obj)) {
                return i2;
            }
        }
        return -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        f();
        return this.f2711d == 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(int i2, int i3) {
        if (i3 > 0) {
            ((AbstractList) this).modCount++;
        }
        b bVar = this.f2713f;
        if (bVar != null) {
            bVar.j(i2, i3);
        } else {
            Object[] objArr = this.f2709b;
            AbstractC0273e.z(objArr, objArr, i2, i2 + i3, this.f2711d);
            Object[] objArr2 = this.f2709b;
            int i4 = this.f2711d;
            AbstractC0143f.y(objArr2, i4 - i3, i4);
        }
        this.f2711d -= i3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int k(int i2, int i3, Collection collection, boolean z2) {
        int iK;
        b bVar = this.f2713f;
        if (bVar != null) {
            iK = bVar.k(i2, i3, collection, z2);
        } else {
            int i4 = 0;
            int i5 = 0;
            while (i4 < i3) {
                int i6 = i2 + i4;
                if (collection.contains(this.f2709b[i6]) == z2) {
                    Object[] objArr = this.f2709b;
                    i4++;
                    objArr[i5 + i2] = objArr[i6];
                    i5++;
                } else {
                    i4++;
                }
            }
            int i7 = i3 - i5;
            Object[] objArr2 = this.f2709b;
            AbstractC0273e.z(objArr2, objArr2, i2 + i5, i3 + i2, this.f2711d);
            Object[] objArr3 = this.f2709b;
            int i8 = this.f2711d;
            AbstractC0143f.y(objArr3, i8 - i7, i8);
            iK = i7;
        }
        if (iK > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f2711d -= iK;
        return iK;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        f();
        for (int i2 = this.f2711d - 1; i2 >= 0; i2--) {
            if (i.a(this.f2709b[this.f2710c + i2], obj)) {
                return i2;
            }
        }
        return -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        g();
        f();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            b(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        i.e(collection, "elements");
        g();
        f();
        return k(this.f2710c, this.f2711d, collection, false) > 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        i.e(collection, "elements");
        g();
        f();
        return k(this.f2710c, this.f2711d, collection, true) > 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        g();
        f();
        int i3 = this.f2711d;
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException("index: " + i2 + ", size: " + i3);
        }
        Object[] objArr = this.f2709b;
        int i4 = this.f2710c;
        Object obj2 = objArr[i4 + i2];
        objArr[i4 + i2] = obj;
        return obj2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i2, int i3) {
        int i4 = this.f2711d;
        if (i2 < 0 || i3 > i4) {
            throw new IndexOutOfBoundsException("fromIndex: " + i2 + ", toIndex: " + i3 + ", size: " + i4);
        }
        if (i2 > i3) {
            throw new IllegalArgumentException("fromIndex: " + i2 + " > toIndex: " + i3);
        }
        Object[] objArr = this.f2709b;
        int i5 = this.f2710c + i2;
        int i6 = i3 - i2;
        boolean z2 = this.f2712e;
        b bVar = this.f2714g;
        return new b(objArr, i5, i6, z2, this, bVar == null ? this : bVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        i.e(objArr, "destination");
        f();
        int length = objArr.length;
        int i2 = this.f2711d;
        int i3 = this.f2710c;
        if (length < i2) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(this.f2709b, i3, i2 + i3, objArr.getClass());
            i.d(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }
        AbstractC0273e.z(this.f2709b, objArr, 0, i3, i2 + i3);
        int i4 = this.f2711d;
        if (i4 < objArr.length) {
            objArr[i4] = null;
        }
        return objArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection
    public final String toString() {
        f();
        Object[] objArr = this.f2709b;
        int i2 = this.f2711d;
        StringBuilder sb = new StringBuilder((i2 * 3) + 2);
        sb.append("[");
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[this.f2710c + i3];
            if (obj == this) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        String string = sb.toString();
        i.d(string, "toString(...)");
        return string;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i2) {
        f();
        int i3 = this.f2711d;
        if (i2 >= 0 && i2 <= i3) {
            return new a(this, i2);
        }
        throw new IndexOutOfBoundsException("index: " + i2 + ", size: " + i3);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        g();
        f();
        int i3 = this.f2711d;
        if (i2 >= 0 && i2 <= i3) {
            e(this.f2710c + i2, obj);
            return;
        }
        throw new IndexOutOfBoundsException("index: " + i2 + ", size: " + i3);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i2, Collection collection) {
        i.e(collection, "elements");
        g();
        f();
        int i3 = this.f2711d;
        if (i2 >= 0 && i2 <= i3) {
            int size = collection.size();
            d(this.f2710c + i2, collection, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException("index: " + i2 + ", size: " + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        f();
        Object[] objArr = this.f2709b;
        int i2 = this.f2711d;
        int i3 = this.f2710c;
        int i4 = i2 + i3;
        i.e(objArr, "<this>");
        int length = objArr.length;
        if (i4 <= length) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i3, i4);
            i.d(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i4 + ") is greater than size (" + length + ").");
    }

    public b() {
        this(10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(int i2) {
        this(new Object[i2], 0, 0, false, null, null);
        if (i2 >= 0) {
            return;
        }
        throw new IllegalArgumentException("capacity must be non-negative.".toString());
    }
}
