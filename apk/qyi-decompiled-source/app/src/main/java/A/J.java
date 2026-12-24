package A;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;

/* loaded from: classes.dex */
public final class J implements View.OnApplyWindowInsetsListener {

    /* renamed from: a, reason: collision with root package name */
    public r0 f12a = null;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f13b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0023y f14c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public J(View view, InterfaceC0023y interfaceC0023y) {
        this.f13b = view;
        this.f14c = interfaceC0023y;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        r0 r0VarC = r0.c(windowInsets, view);
        int i2 = Build.VERSION.SDK_INT;
        InterfaceC0023y interfaceC0023y = this.f14c;
        if (i2 < 30) {
            K.a(windowInsets, this.f13b);
            if (r0VarC.equals(this.f12a)) {
                return ((g.s) interfaceC0023y).b(view, r0VarC).b();
            }
        }
        this.f12a = r0VarC;
        r0 r0VarB = ((g.s) interfaceC0023y).b(view, r0VarC);
        if (i2 >= 30) {
            return r0VarB.b();
        }
        I.c(view);
        return r0VarB.b();
    }
}
