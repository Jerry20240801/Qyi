package j;

import android.view.View;
import android.view.ViewTreeObserver;

/* renamed from: j.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC0187e implements View.OnAttachStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2137a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f2138b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ ViewOnAttachStateChangeListenerC0187e(u uVar, int i2) {
        this.f2137a = i2;
        this.f2138b = uVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i2 = this.f2137a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.f2137a) {
            case 0:
                g gVar = (g) this.f2138b;
                ViewTreeObserver viewTreeObserver = gVar.f2165y;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        gVar.f2165y = view.getViewTreeObserver();
                    }
                    gVar.f2165y.removeGlobalOnLayoutListener(gVar.f2150j);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            default:
                D d2 = (D) this.f2138b;
                ViewTreeObserver viewTreeObserver2 = d2.f2110p;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        d2.f2110p = view.getViewTreeObserver();
                    }
                    d2.f2110p.removeGlobalOnLayoutListener(d2.f2104j);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }
}
