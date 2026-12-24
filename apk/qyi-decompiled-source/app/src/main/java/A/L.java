package A;

import android.view.View;
import android.view.WindowInsets;

/* loaded from: classes.dex */
public abstract class L {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static r0 a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        r0 r0VarC = r0.c(rootWindowInsets, null);
        q0 q0Var = r0VarC.f86a;
        q0Var.l(r0VarC);
        q0Var.d(view.getRootView());
        return r0VarC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int b(View view) {
        return view.getScrollIndicators();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void c(View view, int i2) {
        view.setScrollIndicators(i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void d(View view, int i2, int i3) {
        view.setScrollIndicators(i2, i3);
    }
}
