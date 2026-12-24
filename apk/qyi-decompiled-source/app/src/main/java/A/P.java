package A;

import android.view.View;

/* loaded from: classes.dex */
public abstract class P {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int a(View view) {
        return view.getImportantForContentCapture();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static CharSequence b(View view) {
        return view.getStateDescription();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean c(View view) {
        return view.isImportantForContentCapture();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void d(View view, int i2) {
        view.setImportantForContentCapture(i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void e(View view, CharSequence charSequence) {
        view.setStateDescription(charSequence);
    }
}
