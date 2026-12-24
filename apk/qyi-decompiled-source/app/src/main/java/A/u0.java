package A;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import g0.AbstractC0143f;

/* loaded from: classes.dex */
public final class u0 extends AbstractC0143f {

    /* renamed from: a, reason: collision with root package name */
    public final WindowInsetsController f93a;

    /* renamed from: b, reason: collision with root package name */
    public final Window f94b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public u0(Window window) {
        this.f93a = window.getInsetsController();
        this.f94b = window;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g0.AbstractC0143f
    public final void A(boolean z2) {
        Window window = this.f94b;
        if (z2) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
            }
            this.f93a.setSystemBarsAppearance(8, 8);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-8193));
        }
        this.f93a.setSystemBarsAppearance(0, 8);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g0.AbstractC0143f
    public final void z(boolean z2) {
        Window window = this.f94b;
        if (z2) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
            }
            this.f93a.setSystemBarsAppearance(16, 16);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-17));
        }
        this.f93a.setSystemBarsAppearance(0, 16);
    }
}
