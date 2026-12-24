package androidx.appcompat.widget;

import A.c0;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import g.LayoutInflaterFactory2C0122C;
import g.s;
import j.m;
import k.C0206g;
import k.C0214k;
import k.InterfaceC0215k0;
import k.InterfaceC0217l0;
import k.e1;

/* loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    public TypedValue f1038a;

    /* renamed from: b, reason: collision with root package name */
    public TypedValue f1039b;

    /* renamed from: c, reason: collision with root package name */
    public TypedValue f1040c;

    /* renamed from: d, reason: collision with root package name */
    public TypedValue f1041d;

    /* renamed from: e, reason: collision with root package name */
    public TypedValue f1042e;

    /* renamed from: f, reason: collision with root package name */
    public TypedValue f1043f;

    /* renamed from: g, reason: collision with root package name */
    public final Rect f1044g;
    public InterfaceC0215k0 h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f1044g = new Rect();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public TypedValue getFixedHeightMajor() {
        if (this.f1042e == null) {
            this.f1042e = new TypedValue();
        }
        return this.f1042e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public TypedValue getFixedHeightMinor() {
        if (this.f1043f == null) {
            this.f1043f = new TypedValue();
        }
        return this.f1043f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public TypedValue getFixedWidthMajor() {
        if (this.f1040c == null) {
            this.f1040c = new TypedValue();
        }
        return this.f1040c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public TypedValue getFixedWidthMinor() {
        if (this.f1041d == null) {
            this.f1041d = new TypedValue();
        }
        return this.f1041d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public TypedValue getMinWidthMajor() {
        if (this.f1038a == null) {
            this.f1038a = new TypedValue();
        }
        return this.f1038a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public TypedValue getMinWidthMinor() {
        if (this.f1039b == null) {
            this.f1039b = new TypedValue();
        }
        return this.f1039b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC0215k0 interfaceC0215k0 = this.h;
        if (interfaceC0215k0 != null) {
            interfaceC0215k0.getClass();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C0214k c0214k;
        super.onDetachedFromWindow();
        InterfaceC0215k0 interfaceC0215k0 = this.h;
        if (interfaceC0215k0 != null) {
            LayoutInflaterFactory2C0122C layoutInflaterFactory2C0122C = ((s) interfaceC0215k0).f1859b;
            InterfaceC0217l0 interfaceC0217l0 = layoutInflaterFactory2C0122C.f1730r;
            if (interfaceC0217l0 != null) {
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC0217l0;
                actionBarOverlayLayout.k();
                ActionMenuView actionMenuView = ((e1) actionBarOverlayLayout.f1001e).f2413a.f1068a;
                if (actionMenuView != null && (c0214k = actionMenuView.f1027t) != null) {
                    c0214k.e();
                    C0206g c0206g = c0214k.f2487t;
                    if (c0206g != null && c0206g.b()) {
                        c0206g.f2256j.dismiss();
                    }
                }
            }
            if (layoutInflaterFactory2C0122C.f1735w != null) {
                layoutInflaterFactory2C0122C.f1724l.getDecorView().removeCallbacks(layoutInflaterFactory2C0122C.f1736x);
                if (layoutInflaterFactory2C0122C.f1735w.isShowing()) {
                    try {
                        layoutInflaterFactory2C0122C.f1735w.dismiss();
                    } catch (IllegalArgumentException unused) {
                    }
                }
                layoutInflaterFactory2C0122C.f1735w = null;
            }
            c0 c0Var = layoutInflaterFactory2C0122C.f1737y;
            if (c0Var != null) {
                c0Var.b();
            }
            m mVar = layoutInflaterFactory2C0122C.A(0).h;
            if (mVar != null) {
                mVar.c(true);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00de  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i2, int i3) {
        int iMakeMeasureSpec;
        boolean z2;
        int iMakeMeasureSpec2;
        int i4;
        int i5;
        float fraction;
        int i6;
        int i7;
        float fraction2;
        int i8;
        int i9;
        float fraction3;
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        boolean z3 = true;
        boolean z4 = displayMetrics.widthPixels < displayMetrics.heightPixels;
        int mode = View.MeasureSpec.getMode(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        Rect rect = this.f1044g;
        if (mode != Integer.MIN_VALUE) {
            iMakeMeasureSpec = i2;
            z2 = false;
        } else {
            TypedValue typedValue = z4 ? this.f1041d : this.f1040c;
            if (typedValue != null && (i8 = typedValue.type) != 0) {
                if (i8 == 5) {
                    fraction3 = typedValue.getDimension(displayMetrics);
                } else if (i8 == 6) {
                    int i10 = displayMetrics.widthPixels;
                    fraction3 = typedValue.getFraction(i10, i10);
                } else {
                    i9 = 0;
                    if (i9 <= 0) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.min(i9 - (rect.left + rect.right), View.MeasureSpec.getSize(i2)), 1073741824);
                        z2 = true;
                    }
                }
                i9 = (int) fraction3;
                if (i9 <= 0) {
                }
            }
        }
        if (mode2 != Integer.MIN_VALUE) {
            iMakeMeasureSpec2 = i3;
        } else {
            TypedValue typedValue2 = z4 ? this.f1042e : this.f1043f;
            if (typedValue2 != null && (i6 = typedValue2.type) != 0) {
                if (i6 == 5) {
                    fraction2 = typedValue2.getDimension(displayMetrics);
                } else if (i6 == 6) {
                    int i11 = displayMetrics.heightPixels;
                    fraction2 = typedValue2.getFraction(i11, i11);
                } else {
                    i7 = 0;
                    if (i7 <= 0) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.min(i7 - (rect.top + rect.bottom), View.MeasureSpec.getSize(i3)), 1073741824);
                    }
                }
                i7 = (int) fraction2;
                if (i7 <= 0) {
                }
            }
        }
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec2);
        int measuredWidth = getMeasuredWidth();
        int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        if (z2 || mode != Integer.MIN_VALUE) {
            z3 = false;
        } else {
            TypedValue typedValue3 = z4 ? this.f1039b : this.f1038a;
            if (typedValue3 != null && (i4 = typedValue3.type) != 0) {
                if (i4 == 5) {
                    fraction = typedValue3.getDimension(displayMetrics);
                } else if (i4 == 6) {
                    int i12 = displayMetrics.widthPixels;
                    fraction = typedValue3.getFraction(i12, i12);
                } else {
                    i5 = 0;
                    if (i5 > 0) {
                        i5 -= rect.left + rect.right;
                    }
                    if (measuredWidth >= i5) {
                        iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
                    }
                }
                i5 = (int) fraction;
                if (i5 > 0) {
                }
                if (measuredWidth >= i5) {
                }
            }
        }
        if (z3) {
            super.onMeasure(iMakeMeasureSpec3, iMakeMeasureSpec2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setAttachListener(InterfaceC0215k0 interfaceC0215k0) {
        this.h = interfaceC0215k0;
    }
}
