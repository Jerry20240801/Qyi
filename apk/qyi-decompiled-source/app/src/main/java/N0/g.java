package N0;

import G0.H;

/* loaded from: classes.dex */
public abstract class g extends H {

    /* renamed from: d, reason: collision with root package name */
    public final b f585d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public g(int i2, int i3, long j2, String str) {
        this.f585d = new b(i2, i3, j2, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.AbstractC0042s
    public final void l(q0.i iVar, Runnable runnable) {
        b.g(this.f585d, runnable, false, 6);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.AbstractC0042s
    public final void n(q0.i iVar, Runnable runnable) {
        b.g(this.f585d, runnable, true, 2);
    }
}
