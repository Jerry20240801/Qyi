package G0;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: G0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0030f extends C0037m {

    /* renamed from: c, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f229c = AtomicIntegerFieldUpdater.newUpdater(C0030f.class, "_resumed");
    private volatile int _resumed;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0030f(q0.d dVar, Throwable th, boolean z2) {
        super(th, z2);
        this._resumed = 0;
    }
}
