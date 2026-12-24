package m;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: m.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0256f implements Iterable {

    /* renamed from: b, reason: collision with root package name */
    public C0253c f2613b;

    /* renamed from: c, reason: collision with root package name */
    public C0253c f2614c;

    /* renamed from: d, reason: collision with root package name */
    public final WeakHashMap f2615d = new WeakHashMap();

    /* renamed from: e, reason: collision with root package name */
    public int f2616e = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0253c a(Object obj) {
        C0253c c0253c = this.f2613b;
        while (c0253c != null && !c0253c.f2606a.equals(obj)) {
            c0253c = c0253c.f2608c;
        }
        return c0253c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Object b(Object obj) {
        C0253c c0253cA = a(obj);
        if (c0253cA == null) {
            return null;
        }
        this.f2616e--;
        WeakHashMap weakHashMap = this.f2615d;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((AbstractC0255e) it.next()).a(c0253cA);
            }
        }
        C0253c c0253c = c0253cA.f2609d;
        if (c0253c != null) {
            c0253c.f2608c = c0253cA.f2608c;
        } else {
            this.f2613b = c0253cA.f2608c;
        }
        C0253c c0253c2 = c0253cA.f2608c;
        if (c0253c2 != null) {
            c0253c2.f2609d = c0253c;
        } else {
            this.f2614c = c0253c;
        }
        c0253cA.f2608c = null;
        c0253cA.f2609d = null;
        return c0253cA.f2607b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0048, code lost:
    
        if (r3.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0050, code lost:
    
        if (((m.C0252b) r7).hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0054, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:?, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0256f)) {
            return false;
        }
        C0256f c0256f = (C0256f) obj;
        if (this.f2616e != c0256f.f2616e) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = c0256f.iterator();
        while (true) {
            C0252b c0252b = (C0252b) it;
            if (!c0252b.hasNext()) {
                break;
            }
            C0252b c0252b2 = (C0252b) it2;
            if (!c0252b2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) c0252b.next();
            Object next = c0252b2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                break;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            C0252b c0252b = (C0252b) it;
            if (!c0252b.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) c0252b.next()).hashCode();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Iterable
    public final Iterator iterator() {
        C0252b c0252b = new C0252b(this.f2613b, this.f2614c, 0);
        this.f2615d.put(c0252b, Boolean.FALSE);
        return c0252b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            C0252b c0252b = (C0252b) it;
            if (!c0252b.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) c0252b.next()).toString());
            if (c0252b.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
