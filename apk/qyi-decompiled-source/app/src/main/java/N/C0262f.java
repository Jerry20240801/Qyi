package n;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* renamed from: n.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0262f {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f2644a;

    /* renamed from: b, reason: collision with root package name */
    public int f2645b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2646c;

    /* renamed from: d, reason: collision with root package name */
    public int f2647d;

    /* renamed from: e, reason: collision with root package name */
    public int f2648e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0262f(int i2) {
        if (i2 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f2646c = i2;
        this.f2644a = new LinkedHashMap(0, 0.75f, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object a(Object obj) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                Object obj2 = this.f2644a.get(obj);
                if (obj2 != null) {
                    this.f2647d++;
                    return obj2;
                }
                this.f2648e++;
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0082, code lost:
    
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj, Object obj2) {
        Object objPut;
        if (obj == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            try {
                this.f2645b++;
                objPut = this.f2644a.put(obj, obj2);
                if (objPut != null) {
                    this.f2645b--;
                }
            } finally {
            }
        }
        int i2 = this.f2646c;
        while (true) {
            synchronized (this) {
                try {
                    if (this.f2645b < 0 || (this.f2644a.isEmpty() && this.f2645b != 0)) {
                        break;
                    }
                    if (this.f2645b <= i2 || this.f2644a.isEmpty()) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) this.f2644a.entrySet().iterator().next();
                    Object key = entry.getKey();
                    entry.getValue();
                    this.f2644a.remove(key);
                    this.f2645b--;
                } finally {
                }
            }
        }
        return objPut;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized String toString() {
        int i2;
        try {
            int i3 = this.f2647d;
            int i4 = this.f2648e + i3;
            i2 = i4 != 0 ? (i3 * 100) / i4 : 0;
            Locale locale = Locale.US;
        } catch (Throwable th) {
            throw th;
        }
        return "LruCache[maxSize=" + this.f2646c + ",hits=" + this.f2647d + ",misses=" + this.f2648e + ",hitRate=" + i2 + "%]";
    }
}
