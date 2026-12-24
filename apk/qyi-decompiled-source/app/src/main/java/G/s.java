package g;

import A.InterfaceC0023y;
import A.V;
import A.f0;
import A.h0;
import A.i0;
import A.j0;
import A.q0;
import A.r0;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import com.qyi.app.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import k.InterfaceC0215k0;
import k.l1;
import k.m1;
import r.AbstractC0296b;

/* loaded from: classes.dex */
public final class s implements InterfaceC0023y, InterfaceC0215k0, j.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1858a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LayoutInflaterFactory2C0122C f1859b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ s(LayoutInflaterFactory2C0122C layoutInflaterFactory2C0122C, int i2) {
        this.f1858a = i2;
        this.f1859b = layoutInflaterFactory2C0122C;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.x
    public void a(j.m mVar, boolean z2) {
        C0121B c0121b;
        switch (this.f1858a) {
            case 2:
                this.f1859b.s(mVar);
                break;
            default:
                j.m mVarK = mVar.k();
                int i2 = 0;
                boolean z3 = mVarK != mVar;
                if (z3) {
                    mVar = mVarK;
                }
                LayoutInflaterFactory2C0122C layoutInflaterFactory2C0122C = this.f1859b;
                C0121B[] c0121bArr = layoutInflaterFactory2C0122C.f1701L;
                int length = c0121bArr != null ? c0121bArr.length : 0;
                while (true) {
                    if (i2 >= length) {
                        c0121b = null;
                    } else {
                        c0121b = c0121bArr[i2];
                        if (c0121b == null || c0121b.h != mVar) {
                            i2++;
                        }
                    }
                }
                if (c0121b != null) {
                    if (!z3) {
                        layoutInflaterFactory2C0122C.t(c0121b, z2);
                        break;
                    } else {
                        layoutInflaterFactory2C0122C.r(c0121b.f1672a, c0121b, mVarK);
                        layoutInflaterFactory2C0122C.t(c0121b, true);
                        break;
                    }
                }
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public r0 b(View view, r0 r0Var) {
        int i2;
        boolean z2;
        r0 r0VarB;
        boolean z3;
        boolean z4;
        q0 q0Var = r0Var.f86a;
        int i3 = q0Var.g().f2851b;
        LayoutInflaterFactory2C0122C layoutInflaterFactory2C0122C = this.f1859b;
        layoutInflaterFactory2C0122C.getClass();
        int i4 = q0Var.g().f2851b;
        ActionBarContextView actionBarContextView = layoutInflaterFactory2C0122C.f1734v;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            i2 = 0;
            z2 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutInflaterFactory2C0122C.f1734v.getLayoutParams();
            if (layoutInflaterFactory2C0122C.f1734v.isShown()) {
                if (layoutInflaterFactory2C0122C.f1717c0 == null) {
                    layoutInflaterFactory2C0122C.f1717c0 = new Rect();
                    layoutInflaterFactory2C0122C.f1718d0 = new Rect();
                }
                Rect rect = layoutInflaterFactory2C0122C.f1717c0;
                Rect rect2 = layoutInflaterFactory2C0122C.f1718d0;
                rect.set(q0Var.g().f2850a, q0Var.g().f2851b, q0Var.g().f2852c, q0Var.g().f2853d);
                ViewGroup viewGroup = layoutInflaterFactory2C0122C.f1690A;
                if (Build.VERSION.SDK_INT >= 29) {
                    boolean z5 = m1.f2497a;
                    l1.a(viewGroup, rect, rect2);
                } else {
                    if (!m1.f2497a) {
                        m1.f2497a = true;
                        try {
                            Method declaredMethod = View.class.getDeclaredMethod("computeFitSystemWindows", Rect.class, Rect.class);
                            m1.f2498b = declaredMethod;
                            if (!declaredMethod.isAccessible()) {
                                m1.f2498b.setAccessible(true);
                            }
                        } catch (NoSuchMethodException unused) {
                            Log.d("ViewUtils", "Could not find method computeFitSystemWindows. Oh well.");
                        }
                    }
                    Method method = m1.f2498b;
                    if (method != null) {
                        try {
                            method.invoke(viewGroup, rect, rect2);
                        } catch (Exception e2) {
                            Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e2);
                        }
                    }
                }
                int i5 = rect.top;
                int i6 = rect.left;
                int i7 = rect.right;
                ViewGroup viewGroup2 = layoutInflaterFactory2C0122C.f1690A;
                WeakHashMap weakHashMap = V.f20a;
                r0 r0VarA = A.L.a(viewGroup2);
                int i8 = r0VarA == null ? 0 : r0VarA.f86a.g().f2850a;
                int i9 = r0VarA == null ? 0 : r0VarA.f86a.g().f2852c;
                if (marginLayoutParams.topMargin == i5 && marginLayoutParams.leftMargin == i6 && marginLayoutParams.rightMargin == i7) {
                    z4 = false;
                } else {
                    marginLayoutParams.topMargin = i5;
                    marginLayoutParams.leftMargin = i6;
                    marginLayoutParams.rightMargin = i7;
                    z4 = true;
                }
                Context context = layoutInflaterFactory2C0122C.f1723k;
                if (i5 <= 0 || layoutInflaterFactory2C0122C.f1692C != null) {
                    View view2 = layoutInflaterFactory2C0122C.f1692C;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i10 = marginLayoutParams2.height;
                        int i11 = marginLayoutParams.topMargin;
                        if (i10 != i11 || marginLayoutParams2.leftMargin != i8 || marginLayoutParams2.rightMargin != i9) {
                            marginLayoutParams2.height = i11;
                            marginLayoutParams2.leftMargin = i8;
                            marginLayoutParams2.rightMargin = i9;
                            layoutInflaterFactory2C0122C.f1692C.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view3 = new View(context);
                    layoutInflaterFactory2C0122C.f1692C = view3;
                    view3.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = i8;
                    layoutParams.rightMargin = i9;
                    layoutInflaterFactory2C0122C.f1690A.addView(layoutInflaterFactory2C0122C.f1692C, -1, layoutParams);
                }
                View view4 = layoutInflaterFactory2C0122C.f1692C;
                boolean z6 = view4 != null;
                if (z6 && view4.getVisibility() != 0) {
                    View view5 = layoutInflaterFactory2C0122C.f1692C;
                    view5.setBackgroundColor((view5.getWindowSystemUiVisibility() & 8192) != 0 ? AbstractC0296b.a(context, R.color.abc_decor_view_status_guard_light) : AbstractC0296b.a(context, R.color.abc_decor_view_status_guard));
                }
                if (!layoutInflaterFactory2C0122C.f1697H && z6) {
                    i4 = 0;
                }
                z3 = z4;
                z2 = z6;
                i2 = 0;
            } else {
                i2 = 0;
                if (marginLayoutParams.topMargin != 0) {
                    marginLayoutParams.topMargin = 0;
                    z2 = false;
                    z3 = true;
                } else {
                    z2 = false;
                    z3 = false;
                }
            }
            if (z3) {
                layoutInflaterFactory2C0122C.f1734v.setLayoutParams(marginLayoutParams);
            }
        }
        View view6 = layoutInflaterFactory2C0122C.f1692C;
        if (view6 != null) {
            view6.setVisibility(z2 ? i2 : 8);
        }
        if (i3 != i4) {
            int i12 = q0Var.g().f2850a;
            int i13 = q0Var.g().f2852c;
            int i14 = q0Var.g().f2853d;
            int i15 = Build.VERSION.SDK_INT;
            j0 i0Var = i15 >= 30 ? new i0(r0Var) : i15 >= 29 ? new h0(r0Var) : new f0(r0Var);
            i0Var.d(t.c.a(i12, i4, i13, i14));
            r0VarB = i0Var.b();
        } else {
            r0VarB = r0Var;
        }
        WeakHashMap weakHashMap2 = V.f20a;
        WindowInsets windowInsetsB = r0VarB.b();
        if (windowInsetsB == null) {
            return r0VarB;
        }
        WindowInsets windowInsetsB2 = A.I.b(view, windowInsetsB);
        return !windowInsetsB2.equals(windowInsetsB) ? r0.c(windowInsetsB2, view) : r0VarB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.x
    public boolean c(j.m mVar) {
        Window.Callback callback;
        switch (this.f1858a) {
            case 2:
                Window.Callback callback2 = this.f1859b.f1724l.getCallback();
                if (callback2 != null) {
                    callback2.onMenuOpened(108, mVar);
                    break;
                }
                break;
            default:
                if (mVar == mVar.k()) {
                    LayoutInflaterFactory2C0122C layoutInflaterFactory2C0122C = this.f1859b;
                    if (layoutInflaterFactory2C0122C.f1695F && (callback = layoutInflaterFactory2C0122C.f1724l.getCallback()) != null && !layoutInflaterFactory2C0122C.f1706Q) {
                        callback.onMenuOpened(108, mVar);
                        break;
                    }
                }
                break;
        }
        return true;
    }
}
