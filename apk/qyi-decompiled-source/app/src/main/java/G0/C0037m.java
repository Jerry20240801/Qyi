package G0;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: G0.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0037m {

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f240b = AtomicIntegerFieldUpdater.newUpdater(C0037m.class, "_handled");
    private volatile int _handled;

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f241a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0037m(Throwable th, boolean z2) {
        this.f241a = th;
        this._handled = z2 ? 1 : 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return getClass().getSimpleName() + '[' + this.f241a + ']';
    }
}
