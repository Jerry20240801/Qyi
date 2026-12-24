package N0;

import L0.AbstractC0050a;
import L0.y;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static final String f590a;

    /* renamed from: b, reason: collision with root package name */
    public static final long f591b;

    /* renamed from: c, reason: collision with root package name */
    public static final int f592c;

    /* renamed from: d, reason: collision with root package name */
    public static final int f593d;

    /* renamed from: e, reason: collision with root package name */
    public static final long f594e;

    /* renamed from: f, reason: collision with root package name */
    public static final f f595f;

    /* renamed from: g, reason: collision with root package name */
    public static final i f596g;
    public static final i h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        String property;
        int i2 = y.f448a;
        try {
            property = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            property = "DefaultDispatcher";
        }
        f590a = property;
        f591b = AbstractC0050a.j("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i3 = y.f448a;
        if (i3 < 2) {
            i3 = 2;
        }
        f592c = AbstractC0050a.k("kotlinx.coroutines.scheduler.core.pool.size", i3, 1, 0, 8);
        f593d = AbstractC0050a.k("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4);
        f594e = TimeUnit.SECONDS.toNanos(AbstractC0050a.j("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f595f = f.f584a;
        f596g = new i(0);
        h = new i(1);
    }
}
