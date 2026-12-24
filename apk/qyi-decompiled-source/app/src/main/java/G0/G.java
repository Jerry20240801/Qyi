package G0;

import java.lang.reflect.InvocationTargetException;
import n0.C0272d;

/* loaded from: classes.dex */
public abstract class G extends AbstractC0042s {

    /* renamed from: d, reason: collision with root package name */
    public long f195d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f196e;

    /* renamed from: f, reason: collision with root package name */
    public C0272d f197f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void p() {
        long j2 = this.f195d - 4294967296L;
        this.f195d = j2;
        if (j2 <= 0 && this.f196e) {
            v();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void q(A a2) {
        C0272d c0272d = this.f197f;
        if (c0272d == null) {
            c0272d = new C0272d();
            this.f197f = c0272d;
        }
        c0272d.c(a2);
    }

    public abstract Thread r();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void s(boolean z2) {
        this.f195d = (z2 ? 4294967296L : 1L) + this.f195d;
        if (z2) {
            return;
        }
        this.f196e = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean t() {
        return this.f195d >= 4294967296L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean u() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C0272d c0272d = this.f197f;
        if (c0272d == null) {
            return false;
        }
        A a2 = (A) (c0272d.isEmpty() ? null : c0272d.h());
        if (a2 == null) {
            return false;
        }
        a2.run();
        return true;
    }

    public abstract void v();
}
