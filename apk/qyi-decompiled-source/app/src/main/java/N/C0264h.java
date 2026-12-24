package n;

import N.p;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: n.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0264h implements Set {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2654b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f2655c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C0264h(p pVar, int i2) {
        this.f2654b = i2;
        this.f2655c = pVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.f2654b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.f2654b) {
            case 0:
                p pVar = this.f2655c;
                int iG = pVar.g();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    pVar.j(entry.getKey(), entry.getValue());
                }
                return iG != pVar.g();
            default:
                throw new UnsupportedOperationException();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        switch (this.f2654b) {
            case 0:
                this.f2655c.d();
                break;
            default:
                this.f2655c.d();
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.f2654b) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                p pVar = this.f2655c;
                int iH = pVar.h(key);
                if (iH < 0) {
                    return false;
                }
                Object objE = pVar.e(iH, 1);
                Object value = entry.getValue();
                return objE == value || (objE != null && objE.equals(value));
            default:
                return this.f2655c.h(obj) >= 0;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        switch (this.f2654b) {
            case 0:
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (!contains(it.next())) {
                        break;
                    }
                }
                break;
            default:
                Map mapF = this.f2655c.f();
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    if (!mapF.containsKey(it2.next())) {
                        break;
                    }
                }
                break;
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        switch (this.f2654b) {
        }
        return p.o(this, obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        switch (this.f2654b) {
            case 0:
                p pVar = this.f2655c;
                int iHashCode = 0;
                for (int iG = pVar.g() - 1; iG >= 0; iG--) {
                    Object objE = pVar.e(iG, 0);
                    Object objE2 = pVar.e(iG, 1);
                    iHashCode += (objE == null ? 0 : objE.hashCode()) ^ (objE2 == null ? 0 : objE2.hashCode());
                }
                return iHashCode;
            default:
                p pVar2 = this.f2655c;
                int iHashCode2 = 0;
                for (int iG2 = pVar2.g() - 1; iG2 >= 0; iG2--) {
                    Object objE3 = pVar2.e(iG2, 0);
                    iHashCode2 += objE3 == null ? 0 : objE3.hashCode();
                }
                return iHashCode2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        switch (this.f2654b) {
            case 0:
                if (this.f2655c.g() == 0) {
                }
                break;
            default:
                if (this.f2655c.g() == 0) {
                }
                break;
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f2654b) {
            case 0:
                return new C0265i(this.f2655c);
            default:
                return new C0263g(this.f2655c, 0);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        switch (this.f2654b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                p pVar = this.f2655c;
                int iH = pVar.h(obj);
                if (iH < 0) {
                    return false;
                }
                pVar.k(iH);
                return true;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.f2654b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                Map mapF = this.f2655c.f();
                int size = mapF.size();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    mapF.remove(it.next());
                }
                return size != mapF.size();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        switch (this.f2654b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                Map mapF = this.f2655c.f();
                int size = mapF.size();
                Iterator it = mapF.keySet().iterator();
                while (it.hasNext()) {
                    if (!collection.contains(it.next())) {
                        it.remove();
                    }
                }
                return size != mapF.size();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Set, java.util.Collection
    public final int size() {
        switch (this.f2654b) {
        }
        return this.f2655c.g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.f2654b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                return this.f2655c.q(objArr, 0);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        switch (this.f2654b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                p pVar = this.f2655c;
                int iG = pVar.g();
                Object[] objArr = new Object[iG];
                for (int i2 = 0; i2 < iG; i2++) {
                    objArr[i2] = pVar.e(i2, 0);
                }
                return objArr;
        }
    }
}
