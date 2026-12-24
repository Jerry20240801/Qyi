package A;

import android.view.View;
import com.qyi.app.R;
import java.util.Objects;
import n.C0267k;

/* loaded from: classes.dex */
public abstract class N {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(View view, T t2) {
        C0267k c0267k = (C0267k) view.getTag(R.id.tag_unhandled_key_listeners);
        if (c0267k == null) {
            c0267k = new C0267k();
            view.setTag(R.id.tag_unhandled_key_listeners, c0267k);
        }
        Objects.requireNonNull(t2);
        View.OnUnhandledKeyEventListener m2 = new M();
        c0267k.put(t2, m2);
        view.addOnUnhandledKeyEventListener(m2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static CharSequence b(View view) {
        return view.getAccessibilityPaneTitle();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean c(View view) {
        return view.isAccessibilityHeading();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean d(View view) {
        return view.isScreenReaderFocusable();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void e(View view, T t2) {
        View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
        C0267k c0267k = (C0267k) view.getTag(R.id.tag_unhandled_key_listeners);
        if (c0267k == null || (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) c0267k.getOrDefault(t2, null)) == null) {
            return;
        }
        view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static <T> T f(View view, int i2) {
        return (T) view.requireViewById(i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void g(View view, boolean z2) {
        view.setAccessibilityHeading(z2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void h(View view, CharSequence charSequence) {
        view.setAccessibilityPaneTitle(charSequence);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void i(View view, C.a aVar) {
        view.setAutofillId(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void j(View view, boolean z2) {
        view.setScreenReaderFocusable(z2);
    }
}
