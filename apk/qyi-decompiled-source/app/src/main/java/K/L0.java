package k;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class L0 extends G0 implements H0 {

    /* renamed from: C, reason: collision with root package name */
    public static final Method f2323C;

    /* renamed from: B, reason: collision with root package name */
    public H0 f2324B;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f2323C = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.H0
    public final void f(j.m mVar, j.o oVar) {
        H0 h02 = this.f2324B;
        if (h02 != null) {
            h02.f(mVar, oVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.H0
    public final void k(j.m mVar, j.o oVar) {
        H0 h02 = this.f2324B;
        if (h02 != null) {
            h02.k(mVar, oVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.G0
    public final C0232t0 q(Context context, boolean z2) {
        K0 k02 = new K0(context, z2);
        k02.setHoverListener(this);
        return k02;
    }
}
