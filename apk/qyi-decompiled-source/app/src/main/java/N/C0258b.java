package n;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Map;
import java.util.Set;

/* renamed from: n.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0258b extends C0267k implements Map {

    /* renamed from: i, reason: collision with root package name */
    public C0257a f2627i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map
    public final Set entrySet() {
        if (this.f2627i == null) {
            this.f2627i = new C0257a(0, this);
        }
        C0257a c0257a = this.f2627i;
        if (((C0264h) c0257a.f560a) == null) {
            c0257a.f560a = new C0264h(c0257a, 0);
        }
        return (C0264h) c0257a.f560a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map
    public final Set keySet() {
        if (this.f2627i == null) {
            this.f2627i = new C0257a(0, this);
        }
        C0257a c0257a = this.f2627i;
        if (((C0264h) c0257a.f561b) == null) {
            c0257a.f561b = new C0264h(c0257a, 1);
        }
        return (C0264h) c0257a.f561b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map
    public final void putAll(Map map) {
        int size = map.size() + this.f2666d;
        int i2 = this.f2666d;
        int[] iArr = this.f2664b;
        if (iArr.length < size) {
            Object[] objArr = this.f2665c;
            a(size);
            if (this.f2666d > 0) {
                System.arraycopy(iArr, 0, this.f2664b, 0, i2);
                System.arraycopy(objArr, 0, this.f2665c, 0, i2 << 1);
            }
            C0267k.b(iArr, objArr, i2);
        }
        if (this.f2666d != i2) {
            throw new ConcurrentModificationException();
        }
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map
    public final Collection values() {
        if (this.f2627i == null) {
            this.f2627i = new C0257a(0, this);
        }
        C0257a c0257a = this.f2627i;
        if (((C0266j) c0257a.f562c) == null) {
            c0257a.f562c = new C0266j(c0257a);
        }
        return (C0266j) c0257a.f562c;
    }
}
