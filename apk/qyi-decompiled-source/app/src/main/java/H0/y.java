package h0;

import A.C0003d;
import g0.C0147j;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class y {

    /* renamed from: e, reason: collision with root package name */
    public static final String f1998e = androidx.work.s.f("WorkTimer");

    /* renamed from: a, reason: collision with root package name */
    public final C0003d f1999a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f2000b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f2001c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final Object f2002d = new Object();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public y(C0003d c0003d) {
        this.f1999a = c0003d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(C0147j c0147j) {
        synchronized (this.f2002d) {
            try {
                if (((x) this.f2000b.remove(c0147j)) != null) {
                    androidx.work.s.d().a(f1998e, "Stopping timer for " + c0147j);
                    this.f2001c.remove(c0147j);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
