package j;

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;
import k.AbstractViewOnTouchListenerC0238w0;
import k.C0206g;
import k.C0208h;
import k.C0212j;
import k.C0214k;

/* renamed from: j.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0184b extends AbstractViewOnTouchListenerC0238w0 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2133j = 0;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ View f2134k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0184b(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.f2134k = actionMenuItemView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.AbstractViewOnTouchListenerC0238w0
    public final C b() {
        C0206g c0206g;
        switch (this.f2133j) {
            case 0:
                AbstractC0185c abstractC0185c = ((ActionMenuItemView) this.f2134k).f941m;
                if (abstractC0185c == null || (c0206g = ((C0208h) abstractC0185c).f2431a.f2487t) == null) {
                    return null;
                }
                return c0206g.a();
            default:
                C0206g c0206g2 = ((C0212j) this.f2134k).f2464d.f2486s;
                if (c0206g2 == null) {
                    return null;
                }
                return c0206g2.a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.AbstractViewOnTouchListenerC0238w0
    public final boolean c() {
        C cB;
        switch (this.f2133j) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) this.f2134k;
                l lVar = actionMenuItemView.f939k;
                return lVar != null && lVar.b(actionMenuItemView.h) && (cB = b()) != null && cB.b();
            default:
                ((C0212j) this.f2134k).f2464d.l();
                return true;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.AbstractViewOnTouchListenerC0238w0
    public boolean d() {
        switch (this.f2133j) {
            case 1:
                C0214k c0214k = ((C0212j) this.f2134k).f2464d;
                if (c0214k.f2488u != null) {
                    return false;
                }
                c0214k.e();
                return true;
            default:
                return super.d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0184b(C0212j c0212j, View view) {
        super(view);
        this.f2134k = c0212j;
    }
}
