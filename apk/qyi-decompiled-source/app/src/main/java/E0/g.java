package E0;

import F0.k;
import java.util.Iterator;
import y0.l;

/* loaded from: classes.dex */
public final class g implements b {

    /* renamed from: a, reason: collision with root package name */
    public final b f134a;

    /* renamed from: b, reason: collision with root package name */
    public final l f135b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public g(F0.c cVar, k kVar) {
        this.f134a = cVar;
        this.f135b = kVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // E0.b
    public final Iterator iterator() {
        return new f(this);
    }
}
