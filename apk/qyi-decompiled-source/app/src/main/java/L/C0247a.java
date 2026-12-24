package l;

import android.os.Looper;
import g0.AbstractC0143f;

/* renamed from: l.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0247a extends AbstractC0143f {

    /* renamed from: b, reason: collision with root package name */
    public static volatile C0247a f2595b;

    /* renamed from: c, reason: collision with root package name */
    public static final M.d f2596c = new M.d(1);

    /* renamed from: a, reason: collision with root package name */
    public final d f2597a = new d();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static C0247a C() {
        if (f2595b != null) {
            return f2595b;
        }
        synchronized (C0247a.class) {
            try {
                if (f2595b == null) {
                    f2595b = new C0247a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f2595b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void D(Runnable runnable) {
        d dVar = this.f2597a;
        if (dVar.f2601c == null) {
            synchronized (dVar.f2599a) {
                try {
                    if (dVar.f2601c == null) {
                        dVar.f2601c = d.C(Looper.getMainLooper());
                    }
                } finally {
                }
            }
        }
        dVar.f2601c.post(runnable);
    }
}
