package g;

import A.V;
import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import i.InterfaceC0161a;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class M extends androidx.work.C {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f1766c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ O f1767d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ M(O o2, int i2) {
        this.f1766c = i2;
        this.f1767d = o2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // A.d0
    public final void a() {
        View view;
        O o2 = this.f1767d;
        switch (this.f1766c) {
            case 0:
                if (o2.f1788o && (view = o2.f1781g) != null) {
                    view.setTranslationY(0.0f);
                    o2.f1778d.setTranslationY(0.0f);
                }
                o2.f1778d.setVisibility(8);
                o2.f1778d.setTransitioning(false);
                o2.f1792s = null;
                InterfaceC0161a interfaceC0161a = o2.f1784k;
                if (interfaceC0161a != null) {
                    interfaceC0161a.d(o2.f1783j);
                    o2.f1783j = null;
                    o2.f1784k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = o2.f1777c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = V.f20a;
                    A.I.c(actionBarOverlayLayout);
                    break;
                }
                break;
            default:
                o2.f1792s = null;
                o2.f1778d.requestLayout();
                break;
        }
    }
}
