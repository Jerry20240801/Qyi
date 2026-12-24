package m;

import java.util.Map;

/* renamed from: m.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0253c implements Map.Entry {

    /* renamed from: a, reason: collision with root package name */
    public final Object f2606a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f2607b;

    /* renamed from: c, reason: collision with root package name */
    public C0253c f2608c;

    /* renamed from: d, reason: collision with root package name */
    public C0253c f2609d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0253c(Object obj, Object obj2) {
        this.f2606a = obj;
        this.f2607b = obj2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0253c)) {
            return false;
        }
        C0253c c0253c = (C0253c) obj;
        return this.f2606a.equals(c0253c.f2606a) && this.f2607b.equals(c0253c.f2607b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f2606a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f2607b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f2606a.hashCode() ^ this.f2607b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return this.f2606a + "=" + this.f2607b;
    }
}
