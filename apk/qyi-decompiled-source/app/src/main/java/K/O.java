package k;

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import j.ViewTreeObserverOnGlobalLayoutListenerC0186d;

/* loaded from: classes.dex */
public final class O implements PopupWindow.OnDismissListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f2335a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ P f2336b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public O(P p2, ViewTreeObserverOnGlobalLayoutListenerC0186d viewTreeObserverOnGlobalLayoutListenerC0186d) {
        this.f2336b = p2;
        this.f2335a = viewTreeObserverOnGlobalLayoutListenerC0186d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        ViewTreeObserver viewTreeObserver = this.f2336b.f2341F.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.f2335a);
        }
    }
}
