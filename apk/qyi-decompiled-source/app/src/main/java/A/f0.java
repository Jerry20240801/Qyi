package A;

import android.graphics.Rect;
import android.util.Log;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public final class f0 extends j0 {

    /* renamed from: c, reason: collision with root package name */
    public static Field f46c = null;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f47d = false;

    /* renamed from: e, reason: collision with root package name */
    public static Constructor f48e = null;

    /* renamed from: f, reason: collision with root package name */
    public static boolean f49f = false;

    /* renamed from: a, reason: collision with root package name */
    public WindowInsets f50a;

    /* renamed from: b, reason: collision with root package name */
    public t.c f51b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public f0() {
        this.f50a = e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static WindowInsets e() {
        if (!f47d) {
            try {
                f46c = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException e2) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e2);
            }
            f47d = true;
        }
        Field field = f46c;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException e3) {
                Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e3);
            }
        }
        if (!f49f) {
            try {
                f48e = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException e4) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e4);
            }
            f49f = true;
        }
        Constructor constructor = f48e;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException e5) {
                Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e5);
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // A.j0
    public r0 b() {
        a();
        r0 r0VarC = r0.c(this.f50a, null);
        q0 q0Var = r0VarC.f86a;
        q0Var.k(null);
        q0Var.m(this.f51b);
        return r0VarC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // A.j0
    public void c(t.c cVar) {
        this.f51b = cVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // A.j0
    public void d(t.c cVar) {
        WindowInsets windowInsets = this.f50a;
        if (windowInsets != null) {
            this.f50a = windowInsets.replaceSystemWindowInsets(cVar.f2850a, cVar.f2851b, cVar.f2852c, cVar.f2853d);
        }
    }

    public f0(r0 r0Var) {
        super(r0Var);
        this.f50a = r0Var.b();
    }
}
