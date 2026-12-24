package A;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class r0 {

    /* renamed from: b, reason: collision with root package name */
    public static final r0 f85b;

    /* renamed from: a, reason: collision with root package name */
    public final q0 f86a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        if (Build.VERSION.SDK_INT >= 30) {
            f85b = p0.f77l;
        } else {
            f85b = q0.f80b;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public r0(WindowInsets windowInsets) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            this.f86a = new p0(this, windowInsets);
            return;
        }
        if (i2 >= 29) {
            this.f86a = new n0(this, windowInsets);
        } else if (i2 >= 28) {
            this.f86a = new m0(this, windowInsets);
        } else {
            this.f86a = new l0(this, windowInsets);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static t.c a(t.c cVar, int i2, int i3, int i4, int i5) {
        int iMax = Math.max(0, cVar.f2850a - i2);
        int iMax2 = Math.max(0, cVar.f2851b - i3);
        int iMax3 = Math.max(0, cVar.f2852c - i4);
        int iMax4 = Math.max(0, cVar.f2853d - i5);
        return (iMax == i2 && iMax2 == i3 && iMax3 == i4 && iMax4 == i5) ? cVar : t.c.a(iMax, iMax2, iMax3, iMax4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static r0 c(WindowInsets windowInsets, View view) {
        windowInsets.getClass();
        r0 r0Var = new r0(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = V.f20a;
            r0 r0VarA = L.a(view);
            q0 q0Var = r0Var.f86a;
            q0Var.l(r0VarA);
            q0Var.d(view.getRootView());
        }
        return r0Var;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final WindowInsets b() {
        q0 q0Var = this.f86a;
        if (q0Var instanceof k0) {
            return ((k0) q0Var).f67c;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        return Objects.equals(this.f86a, ((r0) obj).f86a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        q0 q0Var = this.f86a;
        if (q0Var == null) {
            return 0;
        }
        return q0Var.hashCode();
    }

    public r0() {
        this.f86a = new q0(this);
    }
}
