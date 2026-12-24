package q0;

import java.io.Serializable;
import y0.p;

/* loaded from: classes.dex */
public final class j implements i, Serializable {

    /* renamed from: b, reason: collision with root package name */
    public static final j f2793b = new j();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // q0.i
    public final i g(h hVar) {
        z0.i.e(hVar, "key");
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // q0.i
    public final g i(h hVar) {
        z0.i.e(hVar, "key");
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // q0.i
    public final i m(i iVar) {
        z0.i.e(iVar, "context");
        return iVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "EmptyCoroutineContext";
    }

    @Override // q0.i
    public final Object k(Object obj, p pVar) {
        return obj;
    }
}
