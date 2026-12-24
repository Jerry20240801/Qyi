package n;

import N.p;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* renamed from: n.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0265i implements Iterator, Map.Entry {

    /* renamed from: a, reason: collision with root package name */
    public int f2656a;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f2659d;

    /* renamed from: c, reason: collision with root package name */
    public boolean f2658c = false;

    /* renamed from: b, reason: collision with root package name */
    public int f2657b = -1;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0265i(p pVar) {
        this.f2659d = pVar;
        this.f2656a = pVar.g() - 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.f2658c) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        int i2 = this.f2657b;
        p pVar = this.f2659d;
        Object objE = pVar.e(i2, 0);
        if (key != objE && (key == null || !key.equals(objE))) {
            return false;
        }
        Object value = entry.getValue();
        Object objE2 = pVar.e(this.f2657b, 1);
        return value == objE2 || (value != null && value.equals(objE2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (!this.f2658c) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        return this.f2659d.e(this.f2657b, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (!this.f2658c) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        return this.f2659d.e(this.f2657b, 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2657b < this.f2656a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.f2658c) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        int i2 = this.f2657b;
        p pVar = this.f2659d;
        Object objE = pVar.e(i2, 0);
        Object objE2 = pVar.e(this.f2657b, 1);
        return (objE == null ? 0 : objE.hashCode()) ^ (objE2 != null ? objE2.hashCode() : 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f2657b++;
        this.f2658c = true;
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f2658c) {
            throw new IllegalStateException();
        }
        this.f2659d.k(this.f2657b);
        this.f2657b--;
        this.f2656a--;
        this.f2658c = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.f2658c) {
            return this.f2659d.l(this.f2657b, obj);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
