package A;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class k0 extends q0 {

    /* renamed from: f, reason: collision with root package name */
    public static boolean f63f = false;

    /* renamed from: g, reason: collision with root package name */
    public static Method f64g;
    public static Class h;

    /* renamed from: i, reason: collision with root package name */
    public static Field f65i;

    /* renamed from: j, reason: collision with root package name */
    public static Field f66j;

    /* renamed from: c, reason: collision with root package name */
    public final WindowInsets f67c;

    /* renamed from: d, reason: collision with root package name */
    public t.c f68d;

    /* renamed from: e, reason: collision with root package name */
    public t.c f69e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public k0(r0 r0Var, WindowInsets windowInsets) {
        super(r0Var);
        this.f68d = null;
        this.f67c = windowInsets;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private t.c n(View view) throws IllegalAccessException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!f63f) {
            o();
        }
        Method method = f64g;
        if (method != null && h != null && f65i != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) f65i.get(f66j.get(objInvoke));
                if (rect != null) {
                    return t.c.a(rect.left, rect.top, rect.right, rect.bottom);
                }
                return null;
            } catch (ReflectiveOperationException e2) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e2.getMessage(), e2);
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @SuppressLint({"PrivateApi"})
    private static void o() throws ClassNotFoundException, SecurityException {
        try {
            f64g = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            h = cls;
            f65i = cls.getDeclaredField("mVisibleInsets");
            f66j = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            f65i.setAccessible(true);
            f66j.setAccessible(true);
        } catch (ReflectiveOperationException e2) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e2.getMessage(), e2);
        }
        f63f = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // A.q0
    public void d(View view) throws IllegalAccessException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        t.c cVarN = n(view);
        if (cVarN == null) {
            cVarN = t.c.f2849e;
        }
        p(cVarN);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // A.q0
    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return Objects.equals(this.f69e, ((k0) obj).f69e);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // A.q0
    public final t.c g() {
        if (this.f68d == null) {
            WindowInsets windowInsets = this.f67c;
            this.f68d = t.c.a(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.f68d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // A.q0
    public r0 h(int i2, int i3, int i4, int i5) {
        r0 r0VarC = r0.c(this.f67c, null);
        int i6 = Build.VERSION.SDK_INT;
        j0 i0Var = i6 >= 30 ? new i0(r0VarC) : i6 >= 29 ? new h0(r0VarC) : new f0(r0VarC);
        i0Var.d(r0.a(g(), i2, i3, i4, i5));
        i0Var.c(r0.a(f(), i2, i3, i4, i5));
        return i0Var.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // A.q0
    public boolean j() {
        return this.f67c.isRound();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void p(t.c cVar) {
        this.f69e = cVar;
    }

    @Override // A.q0
    public void k(t.c[] cVarArr) {
    }

    @Override // A.q0
    public void l(r0 r0Var) {
    }
}
