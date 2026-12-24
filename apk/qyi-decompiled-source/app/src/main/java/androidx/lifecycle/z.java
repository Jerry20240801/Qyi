package androidx.lifecycle;

import android.os.Looper;
import l.C0247a;
import m.C0256f;

/* loaded from: classes.dex */
public class z {
    public static final Object h = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final Object f1415a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final C0256f f1416b = new C0256f();

    /* renamed from: c, reason: collision with root package name */
    public volatile Object f1417c;

    /* renamed from: d, reason: collision with root package name */
    public volatile Object f1418d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f1419e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f1420f;

    /* renamed from: g, reason: collision with root package name */
    public final F.b f1421g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public z() {
        Object obj = h;
        this.f1418d = obj;
        this.f1421g = new F.b(4, this);
        this.f1417c = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(String str) {
        C0247a.C().f2597a.getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }
}
