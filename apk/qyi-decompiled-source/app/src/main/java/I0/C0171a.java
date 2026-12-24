package i0;

import java.util.concurrent.CancellationException;

/* renamed from: i0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0171a {

    /* renamed from: c, reason: collision with root package name */
    public static final C0171a f2067c;

    /* renamed from: d, reason: collision with root package name */
    public static final C0171a f2068d;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f2069a;

    /* renamed from: b, reason: collision with root package name */
    public final Throwable f2070b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        if (AbstractC0179i.f2087d) {
            f2068d = null;
            f2067c = null;
        } else {
            f2068d = new C0171a(false, null);
            f2067c = new C0171a(true, null);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0171a(boolean z2, CancellationException cancellationException) {
        this.f2069a = z2;
        this.f2070b = cancellationException;
    }
}
