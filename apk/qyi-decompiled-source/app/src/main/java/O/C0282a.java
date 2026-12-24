package o;

import java.util.concurrent.CancellationException;

/* renamed from: o.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0282a {

    /* renamed from: b, reason: collision with root package name */
    public static final C0282a f2683b;

    /* renamed from: c, reason: collision with root package name */
    public static final C0282a f2684c;

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f2685a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        if (g.f2698d) {
            f2684c = null;
            f2683b = null;
        } else {
            f2684c = new C0282a(false, null);
            f2683b = new C0282a(true, null);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0282a(boolean z2, CancellationException cancellationException) {
        this.f2685a = cancellationException;
    }
}
