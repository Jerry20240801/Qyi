package g;

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class w {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static OnBackInvokedCallback b(Object obj, LayoutInflaterFactory2C0122C layoutInflaterFactory2C0122C) {
        Objects.requireNonNull(layoutInflaterFactory2C0122C);
        androidx.activity.o oVar = new androidx.activity.o(1, layoutInflaterFactory2C0122C);
        B.c.e(obj).registerOnBackInvokedCallback(1000000, oVar);
        return oVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void c(Object obj, Object obj2) {
        B.c.e(obj).unregisterOnBackInvokedCallback(B.c.b(obj2));
    }
}
