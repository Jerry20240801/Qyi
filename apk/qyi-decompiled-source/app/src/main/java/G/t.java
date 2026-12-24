package g;

import A.V;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import g0.C0149l;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class t extends androidx.work.C {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f1860c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1861d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ t(int i2, Object obj) {
        this.f1860c = i2;
        this.f1861d = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // A.d0
    public final void a() {
        Object obj = this.f1861d;
        switch (this.f1860c) {
            case 0:
                r rVar = (r) obj;
                rVar.f1857c.f1734v.setAlpha(1.0f);
                LayoutInflaterFactory2C0122C layoutInflaterFactory2C0122C = rVar.f1857c;
                layoutInflaterFactory2C0122C.f1737y.d(null);
                layoutInflaterFactory2C0122C.f1737y = null;
                break;
            case 1:
                LayoutInflaterFactory2C0122C layoutInflaterFactory2C0122C2 = (LayoutInflaterFactory2C0122C) obj;
                layoutInflaterFactory2C0122C2.f1734v.setAlpha(1.0f);
                layoutInflaterFactory2C0122C2.f1737y.d(null);
                layoutInflaterFactory2C0122C2.f1737y = null;
                break;
            default:
                C0149l c0149l = (C0149l) obj;
                ((LayoutInflaterFactory2C0122C) c0149l.f1895b).f1734v.setVisibility(8);
                LayoutInflaterFactory2C0122C layoutInflaterFactory2C0122C3 = (LayoutInflaterFactory2C0122C) c0149l.f1895b;
                PopupWindow popupWindow = layoutInflaterFactory2C0122C3.f1735w;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (layoutInflaterFactory2C0122C3.f1734v.getParent() instanceof View) {
                    View view = (View) layoutInflaterFactory2C0122C3.f1734v.getParent();
                    WeakHashMap weakHashMap = V.f20a;
                    A.I.c(view);
                }
                layoutInflaterFactory2C0122C3.f1734v.e();
                layoutInflaterFactory2C0122C3.f1737y.d(null);
                layoutInflaterFactory2C0122C3.f1737y = null;
                ViewGroup viewGroup = layoutInflaterFactory2C0122C3.f1690A;
                WeakHashMap weakHashMap2 = V.f20a;
                A.I.c(viewGroup);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.work.C, A.d0
    public void c() {
        Object obj = this.f1861d;
        switch (this.f1860c) {
            case 0:
                ((r) obj).f1857c.f1734v.setVisibility(0);
                break;
            case 1:
                LayoutInflaterFactory2C0122C layoutInflaterFactory2C0122C = (LayoutInflaterFactory2C0122C) obj;
                layoutInflaterFactory2C0122C.f1734v.setVisibility(0);
                if (layoutInflaterFactory2C0122C.f1734v.getParent() instanceof View) {
                    View view = (View) layoutInflaterFactory2C0122C.f1734v.getParent();
                    WeakHashMap weakHashMap = V.f20a;
                    A.I.c(view);
                    break;
                }
                break;
        }
    }
}
