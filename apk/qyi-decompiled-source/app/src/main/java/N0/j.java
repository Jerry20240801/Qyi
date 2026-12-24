package N0;

import G0.AbstractC0046w;

/* loaded from: classes.dex */
public final class j extends h {

    /* renamed from: d, reason: collision with root package name */
    public final Runnable f589d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public j(Runnable runnable, long j2, i iVar) {
        super(j2, iVar);
        this.f589d = runnable;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f589d.run();
        } finally {
            this.f587c.getClass();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.f589d;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(AbstractC0046w.c(runnable));
        sb.append(", ");
        sb.append(this.f586b);
        sb.append(", ");
        sb.append(this.f587c);
        sb.append(']');
        return sb.toString();
    }
}
