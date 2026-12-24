package A;

import android.view.View;
import android.view.Window;
import g0.AbstractC0143f;

/* loaded from: classes.dex */
public class s0 extends AbstractC0143f {

    /* renamed from: a, reason: collision with root package name */
    public final Window f87a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public s0(Window window) {
        this.f87a = window;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g0.AbstractC0143f
    public final void A(boolean z2) {
        Window window = this.f87a;
        if (!z2) {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
        } else {
            window.clearFlags(67108864);
            window.addFlags(Integer.MIN_VALUE);
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() | 8192);
        }
    }
}
