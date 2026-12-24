package k;

import android.view.View;
import android.view.Window;
import j.C0183a;

/* loaded from: classes.dex */
public final class d1 implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final C0183a f2411a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e1 f2412b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public d1(e1 e1Var) {
        this.f2412b = e1Var;
        this.f2411a = new C0183a(e1Var.f2413a.getContext(), e1Var.h);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e1 e1Var = this.f2412b;
        Window.Callback callback = e1Var.f2422k;
        if (callback == null || !e1Var.f2423l) {
            return;
        }
        callback.onMenuItemSelected(0, this.f2411a);
    }
}
