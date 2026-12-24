package m0;

import java.io.Serializable;
import z0.i;

/* loaded from: classes.dex */
public final class e implements Serializable {

    /* renamed from: b, reason: collision with root package name */
    public y0.a f2620b;

    /* renamed from: c, reason: collision with root package name */
    public volatile Object f2621c = f.f2623a;

    /* renamed from: d, reason: collision with root package name */
    public final Object f2622d = this;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public e(y0.a aVar) {
        this.f2620b = aVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object a() {
        Object objInvoke;
        Object obj = this.f2621c;
        f fVar = f.f2623a;
        if (obj != fVar) {
            return obj;
        }
        synchronized (this.f2622d) {
            objInvoke = this.f2621c;
            if (objInvoke == fVar) {
                y0.a aVar = this.f2620b;
                i.b(aVar);
                objInvoke = aVar.invoke();
                this.f2621c = objInvoke;
                this.f2620b = null;
            }
        }
        return objInvoke;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return this.f2621c != f.f2623a ? String.valueOf(a()) : "Lazy value not initialized yet.";
    }
}
