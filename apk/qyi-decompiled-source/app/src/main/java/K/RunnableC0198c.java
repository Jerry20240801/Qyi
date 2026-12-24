package k;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* renamed from: k.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0198c implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2399b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ActionBarOverlayLayout f2400c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ RunnableC0198c(ActionBarOverlayLayout actionBarOverlayLayout, int i2) {
        this.f2399b = i2;
        this.f2400c = actionBarOverlayLayout;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2399b) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = this.f2400c;
                actionBarOverlayLayout.h();
                actionBarOverlayLayout.f1018w = actionBarOverlayLayout.f1000d.animate().translationY(0.0f).setListener(actionBarOverlayLayout.f1019x);
                break;
            default:
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.f2400c;
                actionBarOverlayLayout2.h();
                actionBarOverlayLayout2.f1018w = actionBarOverlayLayout2.f1000d.animate().translationY(-actionBarOverlayLayout2.f1000d.getHeight()).setListener(actionBarOverlayLayout2.f1019x);
                break;
        }
    }
}
