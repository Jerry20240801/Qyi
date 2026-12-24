package j;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Iterator;
import k.P;
import k.T;

/* renamed from: j.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC0186d implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2135a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2136b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC0186d(int i2, Object obj) {
        this.f2135a = i2;
        this.f2136b = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        switch (this.f2135a) {
            case 0:
                g gVar = (g) this.f2136b;
                if (gVar.b()) {
                    ArrayList arrayList = gVar.f2149i;
                    if (arrayList.size() > 0 && !((f) arrayList.get(0)).f2139a.f2305x) {
                        View view = gVar.f2156p;
                        if (view != null && view.isShown()) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                ((f) it.next()).f2139a.i();
                            }
                            break;
                        } else {
                            gVar.dismiss();
                            break;
                        }
                    }
                }
                break;
            case 1:
                D d2 = (D) this.f2136b;
                if (d2.b() && !d2.f2103i.f2305x) {
                    View view2 = d2.f2108n;
                    if (view2 != null && view2.isShown()) {
                        d2.f2103i.i();
                        break;
                    } else {
                        d2.dismiss();
                        break;
                    }
                }
                break;
            case 2:
                T t2 = (T) this.f2136b;
                if (!t2.getInternalPopup().b()) {
                    t2.f2363f.g(t2.getTextDirection(), t2.getTextAlignment());
                }
                ViewTreeObserver viewTreeObserver = t2.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                    break;
                }
                break;
            default:
                P p2 = (P) this.f2136b;
                T t3 = p2.f2341F;
                p2.getClass();
                if (!t3.isAttachedToWindow() || !t3.getGlobalVisibleRect(p2.f2339D)) {
                    p2.dismiss();
                    break;
                } else {
                    p2.s();
                    p2.i();
                    break;
                }
                break;
        }
    }
}
