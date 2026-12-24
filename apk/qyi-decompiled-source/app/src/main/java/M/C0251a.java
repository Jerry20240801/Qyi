package m;

import java.util.HashMap;

/* renamed from: m.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0251a extends C0256f {

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f2602f = new HashMap();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // m.C0256f
    public final C0253c a(Object obj) {
        return (C0253c) this.f2602f.get(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // m.C0256f
    public final Object b(Object obj) {
        Object objB = super.b(obj);
        this.f2602f.remove(obj);
        return objB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object c(Object obj, Object obj2) {
        C0253c c0253cA = a(obj);
        if (c0253cA != null) {
            return c0253cA.f2607b;
        }
        HashMap map = this.f2602f;
        C0253c c0253c = new C0253c(obj, obj2);
        this.f2616e++;
        C0253c c0253c2 = this.f2614c;
        if (c0253c2 == null) {
            this.f2613b = c0253c;
            this.f2614c = c0253c;
        } else {
            c0253c2.f2608c = c0253c;
            c0253c.f2609d = c0253c2;
            this.f2614c = c0253c;
        }
        map.put(obj, c0253c);
        return null;
    }
}
