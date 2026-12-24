package G0;

/* loaded from: classes.dex */
public abstract class e0 {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f228a = new ThreadLocal();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static G a() {
        ThreadLocal threadLocal = f228a;
        G g2 = (G) threadLocal.get();
        if (g2 != null) {
            return g2;
        }
        C0027c c0027c = new C0027c(Thread.currentThread());
        threadLocal.set(c0027c);
        return c0027c;
    }
}
