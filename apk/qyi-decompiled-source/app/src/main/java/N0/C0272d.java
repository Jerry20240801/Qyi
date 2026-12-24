package n0;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: n0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0272d extends AbstractC0269a {

    /* renamed from: e, reason: collision with root package name */
    public static final Object[] f2673e = new Object[0];

    /* renamed from: b, reason: collision with root package name */
    public int f2674b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f2675c = f2673e;

    /* renamed from: d, reason: collision with root package name */
    public int f2676d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // n0.AbstractC0269a
    public final int a() {
        return this.f2676d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        int length;
        int i3 = this.f2676d;
        if (i2 < 0 || i2 > i3) {
            throw new IndexOutOfBoundsException("index: " + i2 + ", size: " + i3);
        }
        if (i2 == i3) {
            c(obj);
            return;
        }
        if (i2 == 0) {
            e(i3 + 1);
            int length2 = this.f2674b;
            if (length2 == 0) {
                Object[] objArr = this.f2675c;
                z0.i.e(objArr, "<this>");
                length2 = objArr.length;
            }
            int i4 = length2 - 1;
            this.f2674b = i4;
            this.f2675c[i4] = obj;
            this.f2676d++;
            return;
        }
        e(i3 + 1);
        int iG = g(this.f2674b + i2);
        int i5 = this.f2676d;
        if (i2 < ((i5 + 1) >> 1)) {
            if (iG == 0) {
                Object[] objArr2 = this.f2675c;
                z0.i.e(objArr2, "<this>");
                length = objArr2.length - 1;
            } else {
                length = iG - 1;
            }
            int length3 = this.f2674b;
            if (length3 == 0) {
                Object[] objArr3 = this.f2675c;
                z0.i.e(objArr3, "<this>");
                length3 = objArr3.length;
            }
            int i6 = length3 - 1;
            int i7 = this.f2674b;
            if (length >= i7) {
                Object[] objArr4 = this.f2675c;
                objArr4[i6] = objArr4[i7];
                AbstractC0273e.z(objArr4, objArr4, i7, i7 + 1, length + 1);
            } else {
                Object[] objArr5 = this.f2675c;
                AbstractC0273e.z(objArr5, objArr5, i7 - 1, i7, objArr5.length);
                Object[] objArr6 = this.f2675c;
                objArr6[objArr6.length - 1] = objArr6[0];
                AbstractC0273e.z(objArr6, objArr6, 0, 1, length + 1);
            }
            this.f2675c[length] = obj;
            this.f2674b = i6;
        } else {
            int iG2 = g(i5 + this.f2674b);
            if (iG < iG2) {
                Object[] objArr7 = this.f2675c;
                AbstractC0273e.z(objArr7, objArr7, iG + 1, iG, iG2);
            } else {
                Object[] objArr8 = this.f2675c;
                AbstractC0273e.z(objArr8, objArr8, 1, 0, iG2);
                Object[] objArr9 = this.f2675c;
                objArr9[0] = objArr9[objArr9.length - 1];
                AbstractC0273e.z(objArr9, objArr9, iG + 1, iG, objArr9.length - 1);
            }
            this.f2675c[iG] = obj;
        }
        this.f2676d++;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i2, Collection collection) {
        z0.i.e(collection, "elements");
        int i3 = this.f2676d;
        if (i2 < 0 || i2 > i3) {
            throw new IndexOutOfBoundsException("index: " + i2 + ", size: " + i3);
        }
        if (collection.isEmpty()) {
            return false;
        }
        int i4 = this.f2676d;
        if (i2 == i4) {
            return addAll(collection);
        }
        e(collection.size() + i4);
        int iG = g(this.f2676d + this.f2674b);
        int iG2 = g(this.f2674b + i2);
        int size = collection.size();
        if (i2 < ((this.f2676d + 1) >> 1)) {
            int i5 = this.f2674b;
            int length = i5 - size;
            if (iG2 < i5) {
                Object[] objArr = this.f2675c;
                AbstractC0273e.z(objArr, objArr, length, i5, objArr.length);
                if (size >= iG2) {
                    Object[] objArr2 = this.f2675c;
                    AbstractC0273e.z(objArr2, objArr2, objArr2.length - size, 0, iG2);
                } else {
                    Object[] objArr3 = this.f2675c;
                    AbstractC0273e.z(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.f2675c;
                    AbstractC0273e.z(objArr4, objArr4, 0, size, iG2);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.f2675c;
                AbstractC0273e.z(objArr5, objArr5, length, i5, iG2);
            } else {
                Object[] objArr6 = this.f2675c;
                length += objArr6.length;
                int i6 = iG2 - i5;
                int length2 = objArr6.length - length;
                if (length2 >= i6) {
                    AbstractC0273e.z(objArr6, objArr6, length, i5, iG2);
                } else {
                    AbstractC0273e.z(objArr6, objArr6, length, i5, i5 + length2);
                    Object[] objArr7 = this.f2675c;
                    AbstractC0273e.z(objArr7, objArr7, 0, this.f2674b + length2, iG2);
                }
            }
            this.f2674b = length;
            int length3 = iG2 - size;
            if (length3 < 0) {
                length3 += this.f2675c.length;
            }
            d(length3, collection);
        } else {
            int i7 = iG2 + size;
            if (iG2 < iG) {
                int i8 = size + iG;
                Object[] objArr8 = this.f2675c;
                if (i8 <= objArr8.length) {
                    AbstractC0273e.z(objArr8, objArr8, i7, iG2, iG);
                } else if (i7 >= objArr8.length) {
                    AbstractC0273e.z(objArr8, objArr8, i7 - objArr8.length, iG2, iG);
                } else {
                    int length4 = iG - (i8 - objArr8.length);
                    AbstractC0273e.z(objArr8, objArr8, 0, length4, iG);
                    Object[] objArr9 = this.f2675c;
                    AbstractC0273e.z(objArr9, objArr9, i7, iG2, length4);
                }
            } else {
                Object[] objArr10 = this.f2675c;
                AbstractC0273e.z(objArr10, objArr10, size, 0, iG);
                Object[] objArr11 = this.f2675c;
                if (i7 >= objArr11.length) {
                    AbstractC0273e.z(objArr11, objArr11, i7 - objArr11.length, iG2, objArr11.length);
                } else {
                    AbstractC0273e.z(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.f2675c;
                    AbstractC0273e.z(objArr12, objArr12, i7, iG2, objArr12.length - size);
                }
            }
            d(iG2, collection);
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // n0.AbstractC0269a
    public final Object b(int i2) {
        int i3 = this.f2676d;
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException("index: " + i2 + ", size: " + i3);
        }
        if (i2 == AbstractC0275g.J(this)) {
            if (isEmpty()) {
                throw new NoSuchElementException("ArrayDeque is empty.");
            }
            int iG = g(AbstractC0275g.J(this) + this.f2674b);
            Object[] objArr = this.f2675c;
            Object obj = objArr[iG];
            objArr[iG] = null;
            this.f2676d--;
            return obj;
        }
        if (i2 == 0) {
            return h();
        }
        int iG2 = g(this.f2674b + i2);
        Object[] objArr2 = this.f2675c;
        Object obj2 = objArr2[iG2];
        if (i2 < (this.f2676d >> 1)) {
            int i4 = this.f2674b;
            if (iG2 >= i4) {
                AbstractC0273e.z(objArr2, objArr2, i4 + 1, i4, iG2);
            } else {
                AbstractC0273e.z(objArr2, objArr2, 1, 0, iG2);
                Object[] objArr3 = this.f2675c;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i5 = this.f2674b;
                AbstractC0273e.z(objArr3, objArr3, i5 + 1, i5, objArr3.length - 1);
            }
            Object[] objArr4 = this.f2675c;
            int i6 = this.f2674b;
            objArr4[i6] = null;
            this.f2674b = f(i6);
        } else {
            int iG3 = g(AbstractC0275g.J(this) + this.f2674b);
            if (iG2 <= iG3) {
                Object[] objArr5 = this.f2675c;
                AbstractC0273e.z(objArr5, objArr5, iG2, iG2 + 1, iG3 + 1);
            } else {
                Object[] objArr6 = this.f2675c;
                AbstractC0273e.z(objArr6, objArr6, iG2, iG2 + 1, objArr6.length);
                Object[] objArr7 = this.f2675c;
                objArr7[objArr7.length - 1] = objArr7[0];
                AbstractC0273e.z(objArr7, objArr7, 0, 1, iG3 + 1);
            }
            this.f2675c[iG3] = null;
        }
        this.f2676d--;
        return obj2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(Object obj) {
        e(a() + 1);
        this.f2675c[g(a() + this.f2674b)] = obj;
        this.f2676d = a() + 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        int iG = g(a() + this.f2674b);
        int i2 = this.f2674b;
        if (i2 < iG) {
            AbstractC0273e.A(this.f2675c, null, i2, iG);
        } else if (!isEmpty()) {
            Object[] objArr = this.f2675c;
            AbstractC0273e.A(objArr, null, this.f2674b, objArr.length);
            AbstractC0273e.A(this.f2675c, null, 0, iG);
        }
        this.f2674b = 0;
        this.f2676d = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(int i2, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f2675c.length;
        while (i2 < length && it.hasNext()) {
            this.f2675c[i2] = it.next();
            i2++;
        }
        int i3 = this.f2674b;
        for (int i4 = 0; i4 < i3 && it.hasNext(); i4++) {
            this.f2675c[i4] = it.next();
        }
        this.f2676d = collection.size() + a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(int i2) {
        if (i2 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f2675c;
        if (i2 <= objArr.length) {
            return;
        }
        if (objArr == f2673e) {
            if (i2 < 10) {
                i2 = 10;
            }
            this.f2675c = new Object[i2];
            return;
        }
        int length = objArr.length;
        int i3 = length + (length >> 1);
        if (i3 - i2 < 0) {
            i3 = i2;
        }
        if (i3 - 2147483639 > 0) {
            i3 = i2 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i3];
        AbstractC0273e.z(objArr, objArr2, 0, this.f2674b, objArr.length);
        Object[] objArr3 = this.f2675c;
        int length2 = objArr3.length;
        int i4 = this.f2674b;
        AbstractC0273e.z(objArr3, objArr2, length2 - i4, 0, i4);
        this.f2674b = 0;
        this.f2675c = objArr2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int f(int i2) {
        z0.i.e(this.f2675c, "<this>");
        if (i2 == r0.length - 1) {
            return 0;
        }
        return i2 + 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int g(int i2) {
        Object[] objArr = this.f2675c;
        return i2 >= objArr.length ? i2 - objArr.length : i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        int iA = a();
        if (i2 >= 0 && i2 < iA) {
            return this.f2675c[g(this.f2674b + i2)];
        }
        throw new IndexOutOfBoundsException("index: " + i2 + ", size: " + iA);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object h() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        Object[] objArr = this.f2675c;
        int i2 = this.f2674b;
        Object obj = objArr[i2];
        objArr[i2] = null;
        this.f2674b = f(i2);
        this.f2676d = a() - 1;
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i2;
        int iG = g(a() + this.f2674b);
        int length = this.f2674b;
        if (length < iG) {
            while (length < iG) {
                if (z0.i.a(obj, this.f2675c[length])) {
                    i2 = this.f2674b;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iG) {
            return -1;
        }
        int length2 = this.f2675c.length;
        while (true) {
            if (length >= length2) {
                for (int i3 = 0; i3 < iG; i3++) {
                    if (z0.i.a(obj, this.f2675c[i3])) {
                        length = i3 + this.f2675c.length;
                        i2 = this.f2674b;
                    }
                }
                return -1;
            }
            if (z0.i.a(obj, this.f2675c[length])) {
                i2 = this.f2674b;
                break;
            }
            length++;
        }
        return length - i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return a() == 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i2;
        int iG = g(this.f2676d + this.f2674b);
        int i3 = this.f2674b;
        if (i3 < iG) {
            length = iG - 1;
            if (i3 <= length) {
                while (!z0.i.a(obj, this.f2675c[length])) {
                    if (length != i3) {
                        length--;
                    }
                }
                i2 = this.f2674b;
                return length - i2;
            }
            return -1;
        }
        if (i3 > iG) {
            int i4 = iG - 1;
            while (true) {
                if (-1 >= i4) {
                    Object[] objArr = this.f2675c;
                    z0.i.e(objArr, "<this>");
                    length = objArr.length - 1;
                    int i5 = this.f2674b;
                    if (i5 <= length) {
                        while (!z0.i.a(obj, this.f2675c[length])) {
                            if (length != i5) {
                                length--;
                            }
                        }
                        i2 = this.f2674b;
                    }
                } else {
                    if (z0.i.a(obj, this.f2675c[i4])) {
                        length = i4 + this.f2675c.length;
                        i2 = this.f2674b;
                        break;
                    }
                    i4--;
                }
            }
        }
        return -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        b(iIndexOf);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int iG;
        z0.i.e(collection, "elements");
        boolean z2 = false;
        z2 = false;
        z2 = false;
        if (!isEmpty() && this.f2675c.length != 0) {
            int iG2 = g(this.f2676d + this.f2674b);
            int i2 = this.f2674b;
            if (i2 < iG2) {
                iG = i2;
                while (i2 < iG2) {
                    Object obj = this.f2675c[i2];
                    if (!collection.contains(obj)) {
                        this.f2675c[iG] = obj;
                        iG++;
                    } else {
                        z2 = true;
                    }
                    i2++;
                }
                AbstractC0273e.A(this.f2675c, null, iG, iG2);
            } else {
                int length = this.f2675c.length;
                boolean z3 = false;
                int i3 = i2;
                while (i2 < length) {
                    Object[] objArr = this.f2675c;
                    Object obj2 = objArr[i2];
                    objArr[i2] = null;
                    if (!collection.contains(obj2)) {
                        this.f2675c[i3] = obj2;
                        i3++;
                    } else {
                        z3 = true;
                    }
                    i2++;
                }
                iG = g(i3);
                for (int i4 = 0; i4 < iG2; i4++) {
                    Object[] objArr2 = this.f2675c;
                    Object obj3 = objArr2[i4];
                    objArr2[i4] = null;
                    if (!collection.contains(obj3)) {
                        this.f2675c[iG] = obj3;
                        iG = f(iG);
                    } else {
                        z3 = true;
                    }
                }
                z2 = z3;
            }
            if (z2) {
                int length2 = iG - this.f2674b;
                if (length2 < 0) {
                    length2 += this.f2675c.length;
                }
                this.f2676d = length2;
            }
        }
        return z2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int iG;
        z0.i.e(collection, "elements");
        boolean z2 = false;
        z2 = false;
        z2 = false;
        if (!isEmpty() && this.f2675c.length != 0) {
            int iG2 = g(this.f2676d + this.f2674b);
            int i2 = this.f2674b;
            if (i2 < iG2) {
                iG = i2;
                while (i2 < iG2) {
                    Object obj = this.f2675c[i2];
                    if (collection.contains(obj)) {
                        this.f2675c[iG] = obj;
                        iG++;
                    } else {
                        z2 = true;
                    }
                    i2++;
                }
                AbstractC0273e.A(this.f2675c, null, iG, iG2);
            } else {
                int length = this.f2675c.length;
                boolean z3 = false;
                int i3 = i2;
                while (i2 < length) {
                    Object[] objArr = this.f2675c;
                    Object obj2 = objArr[i2];
                    objArr[i2] = null;
                    if (collection.contains(obj2)) {
                        this.f2675c[i3] = obj2;
                        i3++;
                    } else {
                        z3 = true;
                    }
                    i2++;
                }
                iG = g(i3);
                for (int i4 = 0; i4 < iG2; i4++) {
                    Object[] objArr2 = this.f2675c;
                    Object obj3 = objArr2[i4];
                    objArr2[i4] = null;
                    if (collection.contains(obj3)) {
                        this.f2675c[iG] = obj3;
                        iG = f(iG);
                    } else {
                        z3 = true;
                    }
                }
                z2 = z3;
            }
            if (z2) {
                int length2 = iG - this.f2674b;
                if (length2 < 0) {
                    length2 += this.f2675c.length;
                }
                this.f2676d = length2;
            }
        }
        return z2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        int iA = a();
        if (i2 < 0 || i2 >= iA) {
            throw new IndexOutOfBoundsException("index: " + i2 + ", size: " + iA);
        }
        int iG = g(this.f2674b + i2);
        Object[] objArr = this.f2675c;
        Object obj2 = objArr[iG];
        objArr[iG] = obj;
        return obj2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[a()]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) throws NegativeArraySizeException {
        z0.i.e(objArr, "array");
        int length = objArr.length;
        int i2 = this.f2676d;
        if (length < i2) {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i2);
            z0.i.c(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            objArr = (Object[]) objNewInstance;
        }
        int iG = g(this.f2676d + this.f2674b);
        int i3 = this.f2674b;
        if (i3 < iG) {
            AbstractC0273e.z(this.f2675c, objArr, 0, i3, iG);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f2675c;
            AbstractC0273e.z(objArr2, objArr, 0, this.f2674b, objArr2.length);
            Object[] objArr3 = this.f2675c;
            AbstractC0273e.z(objArr3, objArr, objArr3.length - this.f2674b, 0, iG);
        }
        int i4 = this.f2676d;
        if (i4 < objArr.length) {
            objArr[i4] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        c(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        z0.i.e(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        e(collection.size() + a());
        d(g(a() + this.f2674b), collection);
        return true;
    }
}
