package o0;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import n0.AbstractC0270b;
import z0.i;

/* loaded from: classes.dex */
public final class f extends AbstractC0270b {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2731b;

    /* renamed from: c, reason: collision with root package name */
    public final e f2732c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public f(e eVar, int i2) {
        this.f2731b = i2;
        switch (i2) {
            case 1:
                i.e(eVar, "backing");
                this.f2732c = eVar;
                break;
            default:
                i.e(eVar, "backing");
                this.f2732c = eVar;
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // n0.AbstractC0270b
    public final int a() {
        switch (this.f2731b) {
        }
        return this.f2732c.f2726j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.f2731b) {
            case 0:
                i.e((Map.Entry) obj, "element");
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        switch (this.f2731b) {
            case 0:
                i.e(collection, "elements");
                throw new UnsupportedOperationException();
            default:
                i.e(collection, "elements");
                throw new UnsupportedOperationException();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f2731b) {
            case 0:
                this.f2732c.clear();
                break;
            default:
                this.f2732c.clear();
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f2731b) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                i.e(entry, "element");
                return this.f2732c.e(entry);
            default:
                return this.f2732c.containsKey(obj);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.f2731b) {
            case 0:
                i.e(collection, "elements");
                return this.f2732c.d(collection);
            default:
                return super.containsAll(collection);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.f2731b) {
        }
        return this.f2732c.isEmpty();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f2731b) {
            case 0:
                e eVar = this.f2732c;
                eVar.getClass();
                return new c(eVar, 0);
            default:
                e eVar2 = this.f2732c;
                eVar2.getClass();
                return new c(eVar2, 1);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f2731b) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                i.e(entry, "element");
                e eVar = this.f2732c;
                eVar.getClass();
                eVar.c();
                int iG = eVar.g(entry.getKey());
                if (iG < 0) {
                    return false;
                }
                Object[] objArr = eVar.f2720c;
                i.b(objArr);
                if (!i.a(objArr[iG], entry.getValue())) {
                    return false;
                }
                eVar.k(iG);
                return true;
            default:
                e eVar2 = this.f2732c;
                eVar2.c();
                int iG2 = eVar2.g(obj);
                if (iG2 < 0) {
                    iG2 = -1;
                } else {
                    eVar2.k(iG2);
                }
                return iG2 >= 0;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        switch (this.f2731b) {
            case 0:
                i.e(collection, "elements");
                this.f2732c.c();
                break;
            default:
                i.e(collection, "elements");
                this.f2732c.c();
                break;
        }
        return super.removeAll(collection);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        switch (this.f2731b) {
            case 0:
                i.e(collection, "elements");
                this.f2732c.c();
                break;
            default:
                i.e(collection, "elements");
                this.f2732c.c();
                break;
        }
        return super.retainAll(collection);
    }
}
