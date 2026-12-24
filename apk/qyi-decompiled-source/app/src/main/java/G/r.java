package g;

import A.V;
import A.c0;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class r implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1856b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LayoutInflaterFactory2C0122C f1857c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ r(LayoutInflaterFactory2C0122C layoutInflaterFactory2C0122C, int i2) {
        this.f1856b = i2;
        this.f1857c = layoutInflaterFactory2C0122C;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        switch (this.f1856b) {
            case 0:
                LayoutInflaterFactory2C0122C layoutInflaterFactory2C0122C = this.f1857c;
                if ((layoutInflaterFactory2C0122C.f1714Z & 1) != 0) {
                    layoutInflaterFactory2C0122C.w(0);
                }
                if ((layoutInflaterFactory2C0122C.f1714Z & 4096) != 0) {
                    layoutInflaterFactory2C0122C.w(108);
                }
                layoutInflaterFactory2C0122C.f1713Y = false;
                layoutInflaterFactory2C0122C.f1714Z = 0;
                break;
            default:
                LayoutInflaterFactory2C0122C layoutInflaterFactory2C0122C2 = this.f1857c;
                layoutInflaterFactory2C0122C2.f1735w.showAtLocation(layoutInflaterFactory2C0122C2.f1734v, 55, 0, 0);
                c0 c0Var = layoutInflaterFactory2C0122C2.f1737y;
                if (c0Var != null) {
                    c0Var.b();
                }
                if (!(layoutInflaterFactory2C0122C2.f1738z && (viewGroup = layoutInflaterFactory2C0122C2.f1690A) != null && viewGroup.isLaidOut())) {
                    layoutInflaterFactory2C0122C2.f1734v.setAlpha(1.0f);
                    layoutInflaterFactory2C0122C2.f1734v.setVisibility(0);
                    break;
                } else {
                    layoutInflaterFactory2C0122C2.f1734v.setAlpha(0.0f);
                    c0 c0VarA = V.a(layoutInflaterFactory2C0122C2.f1734v);
                    c0VarA.a(1.0f);
                    layoutInflaterFactory2C0122C2.f1737y = c0VarA;
                    c0VarA.d(new t(0, this));
                    break;
                }
                break;
        }
    }
}
