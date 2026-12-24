package i0;

import g0.AbstractC0143f;

/* renamed from: i0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0177g extends AbstractC0143f {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g0.AbstractC0143f
    public final boolean e(AbstractC0179i abstractC0179i, C0174d c0174d, C0174d c0174d2) {
        synchronized (abstractC0179i) {
            try {
                if (abstractC0179i.f2092b != c0174d) {
                    return false;
                }
                abstractC0179i.f2092b = c0174d2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g0.AbstractC0143f
    public final boolean f(AbstractC0179i abstractC0179i, Object obj, Object obj2) {
        synchronized (abstractC0179i) {
            try {
                if (abstractC0179i.f2091a != obj) {
                    return false;
                }
                abstractC0179i.f2091a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g0.AbstractC0143f
    public final boolean g(AbstractC0179i abstractC0179i, C0178h c0178h, C0178h c0178h2) {
        synchronized (abstractC0179i) {
            try {
                if (abstractC0179i.f2093c != c0178h) {
                    return false;
                }
                abstractC0179i.f2093c = c0178h2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g0.AbstractC0143f
    public final void w(C0178h c0178h, C0178h c0178h2) {
        c0178h.f2086b = c0178h2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g0.AbstractC0143f
    public final void x(C0178h c0178h, Thread thread) {
        c0178h.f2085a = thread;
    }
}
