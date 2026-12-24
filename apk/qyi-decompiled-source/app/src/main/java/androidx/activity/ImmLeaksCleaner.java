package androidx.activity;

import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.EnumC0073m;
import androidx.lifecycle.InterfaceC0079t;

/* loaded from: classes.dex */
final class ImmLeaksCleaner implements androidx.lifecycle.r {

    /* renamed from: b, reason: collision with root package name */
    public static int f876b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.lifecycle.r
    public final void b(InterfaceC0079t interfaceC0079t, EnumC0073m enumC0073m) throws SecurityException {
        if (enumC0073m != EnumC0073m.ON_DESTROY) {
            return;
        }
        if (f876b == 0) {
            try {
                f876b = 2;
                InputMethodManager.class.getDeclaredField("mServedView").setAccessible(true);
                InputMethodManager.class.getDeclaredField("mNextServedView").setAccessible(true);
                InputMethodManager.class.getDeclaredField("mH").setAccessible(true);
                f876b = 1;
            } catch (NoSuchFieldException unused) {
            }
        }
        if (f876b == 1) {
            throw null;
        }
    }
}
