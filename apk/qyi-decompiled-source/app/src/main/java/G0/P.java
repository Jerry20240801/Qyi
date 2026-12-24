package G0;

import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class P extends CancellationException {

    /* renamed from: b, reason: collision with root package name */
    public final transient O f204b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public P(String str, Throwable th, O o2) {
        super(str);
        this.f204b = o2;
        if (th != null) {
            initCause(th);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof P) {
                P p2 = (P) obj;
                if (!z0.i.a(p2.getMessage(), getMessage()) || !z0.i.a(p2.f204b, this.f204b) || !z0.i.a(p2.getCause(), getCause())) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        String message = getMessage();
        z0.i.b(message);
        int iHashCode = (this.f204b.hashCode() + (message.hashCode() * 31)) * 31;
        Throwable cause = getCause();
        return iHashCode + (cause != null ? cause.hashCode() : 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Throwable
    public final String toString() {
        return super.toString() + "; job=" + this.f204b;
    }
}
