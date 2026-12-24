package androidx.appcompat.widget;

import A.C0003d;
import H.c;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import j.InterfaceC0182A;
import j.k;
import j.l;
import j.m;
import j.o;
import j.x;
import k.AbstractC0242y0;
import k.C0206g;
import k.C0212j;
import k.C0214k;
import k.C0218m;
import k.C0240x0;
import k.InterfaceC0216l;
import k.InterfaceC0220n;
import k.m1;

/* loaded from: classes.dex */
public class ActionMenuView extends AbstractC0242y0 implements l, InterfaceC0182A {

    /* renamed from: A, reason: collision with root package name */
    public InterfaceC0220n f1022A;

    /* renamed from: p, reason: collision with root package name */
    public m f1023p;

    /* renamed from: q, reason: collision with root package name */
    public Context f1024q;

    /* renamed from: r, reason: collision with root package name */
    public int f1025r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f1026s;

    /* renamed from: t, reason: collision with root package name */
    public C0214k f1027t;

    /* renamed from: u, reason: collision with root package name */
    public x f1028u;

    /* renamed from: v, reason: collision with root package name */
    public k f1029v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f1030w;

    /* renamed from: x, reason: collision with root package name */
    public int f1031x;

    /* renamed from: y, reason: collision with root package name */
    public final int f1032y;

    /* renamed from: z, reason: collision with root package name */
    public final int f1033z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f2 = context.getResources().getDisplayMetrics().density;
        this.f1032y = (int) (56.0f * f2);
        this.f1033z = (int) (f2 * 4.0f);
        this.f1024q = context;
        this.f1025r = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static C0218m i() {
        C0218m c0218m = new C0218m(-2, -2);
        c0218m.f2491a = false;
        ((LinearLayout.LayoutParams) c0218m).gravity = 16;
        return c0218m;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static C0218m j(ViewGroup.LayoutParams layoutParams) {
        C0218m c0218m;
        if (layoutParams == null) {
            return i();
        }
        if (layoutParams instanceof C0218m) {
            C0218m c0218m2 = (C0218m) layoutParams;
            c0218m = new C0218m(c0218m2);
            c0218m.f2491a = c0218m2.f2491a;
        } else {
            c0218m = new C0218m(layoutParams);
        }
        if (((LinearLayout.LayoutParams) c0218m).gravity <= 0) {
            ((LinearLayout.LayoutParams) c0218m).gravity = 16;
        }
        return c0218m;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.InterfaceC0182A
    public final void a(m mVar) {
        this.f1023p = mVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.l
    public final boolean b(o oVar) {
        return this.f1023p.q(oVar, null, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.AbstractC0242y0, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0218m;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.AbstractC0242y0
    /* renamed from: e */
    public final /* bridge */ /* synthetic */ C0240x0 generateDefaultLayoutParams() {
        return i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.AbstractC0242y0
    /* renamed from: f */
    public final C0240x0 generateLayoutParams(AttributeSet attributeSet) {
        return new C0218m(getContext(), attributeSet);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.AbstractC0242y0
    /* renamed from: g */
    public final /* bridge */ /* synthetic */ C0240x0 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return j(layoutParams);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.AbstractC0242y0, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.AbstractC0242y0, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return j(layoutParams);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Menu getMenu() {
        if (this.f1023p == null) {
            Context context = getContext();
            m mVar = new m(context);
            this.f1023p = mVar;
            mVar.f2186e = new C0003d(19, this);
            C0214k c0214k = new C0214k(context);
            this.f1027t = c0214k;
            c0214k.f2479l = true;
            c0214k.f2480m = true;
            x cVar = this.f1028u;
            if (cVar == null) {
                cVar = new c(17);
            }
            c0214k.f2473e = cVar;
            this.f1023p.b(c0214k, this.f1024q);
            C0214k c0214k2 = this.f1027t;
            c0214k2.h = this;
            this.f1023p = c0214k2.f2471c;
        }
        return this.f1023p;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Drawable getOverflowIcon() {
        getMenu();
        C0214k c0214k = this.f1027t;
        C0212j c0212j = c0214k.f2476i;
        if (c0212j != null) {
            return c0212j.getDrawable();
        }
        if (c0214k.f2478k) {
            return c0214k.f2477j;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int getPopupTheme() {
        return this.f1025r;
    }

    public int getWindowAnimations() {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean k(int i2) {
        boolean zB = false;
        if (i2 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i2 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i2);
        if (i2 < getChildCount() && (childAt instanceof InterfaceC0216l)) {
            zB = ((InterfaceC0216l) childAt).b();
        }
        return (i2 <= 0 || !(childAt2 instanceof InterfaceC0216l)) ? zB : zB | ((InterfaceC0216l) childAt2).a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C0214k c0214k = this.f1027t;
        if (c0214k != null) {
            c0214k.c();
            if (this.f1027t.i()) {
                this.f1027t.e();
                this.f1027t.l();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0214k c0214k = this.f1027t;
        if (c0214k != null) {
            c0214k.e();
            C0206g c0206g = c0214k.f2487t;
            if (c0206g == null || !c0206g.b()) {
                return;
            }
            c0206g.f2256j.dismiss();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.AbstractC0242y0, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        int width;
        int paddingLeft;
        if (!this.f1030w) {
            super.onLayout(z2, i2, i3, i4, i5);
            return;
        }
        int childCount = getChildCount();
        int i6 = (i5 - i3) / 2;
        int dividerWidth = getDividerWidth();
        int i7 = i4 - i2;
        int paddingRight = (i7 - getPaddingRight()) - getPaddingLeft();
        boolean z3 = m1.f2497a;
        boolean z4 = getLayoutDirection() == 1;
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                C0218m c0218m = (C0218m) childAt.getLayoutParams();
                if (c0218m.f2491a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (k(i10)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (z4) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) c0218m).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) c0218m).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i11 = i6 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i11, width, measuredHeight + i11);
                    paddingRight -= measuredWidth;
                    i8 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) c0218m).leftMargin) + ((LinearLayout.LayoutParams) c0218m).rightMargin;
                    k(i10);
                    i9++;
                }
            }
        }
        if (childCount == 1 && i8 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i12 = (i7 / 2) - (measuredWidth2 / 2);
            int i13 = i6 - (measuredHeight2 / 2);
            childAt2.layout(i12, i13, measuredWidth2 + i12, measuredHeight2 + i13);
            return;
        }
        int i14 = i9 - (i8 ^ 1);
        int iMax = Math.max(0, i14 > 0 ? paddingRight / i14 : 0);
        if (z4) {
            int width2 = getWidth() - getPaddingRight();
            for (int i15 = 0; i15 < childCount; i15++) {
                View childAt3 = getChildAt(i15);
                C0218m c0218m2 = (C0218m) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !c0218m2.f2491a) {
                    int i16 = width2 - ((LinearLayout.LayoutParams) c0218m2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i17 = i6 - (measuredHeight3 / 2);
                    childAt3.layout(i16 - measuredWidth3, i17, i16, measuredHeight3 + i17);
                    width2 = i16 - ((measuredWidth3 + ((LinearLayout.LayoutParams) c0218m2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt4 = getChildAt(i18);
            C0218m c0218m3 = (C0218m) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !c0218m3.f2491a) {
                int i19 = paddingLeft2 + ((LinearLayout.LayoutParams) c0218m3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i20 = i6 - (measuredHeight4 / 2);
                childAt4.layout(i19, i20, i19 + measuredWidth4, measuredHeight4 + i20);
                paddingLeft2 = measuredWidth4 + ((LinearLayout.LayoutParams) c0218m3).rightMargin + iMax + i19;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v26 */
    @Override // k.AbstractC0242y0, android.view.View
    public final void onMeasure(int i2, int i3) {
        int i4;
        int i5;
        int i6;
        boolean z2;
        int i7;
        int i8;
        int i9;
        int i10;
        ?? r1;
        int i11;
        int i12;
        int i13;
        m mVar;
        boolean z3 = this.f1030w;
        boolean z4 = View.MeasureSpec.getMode(i2) == 1073741824;
        this.f1030w = z4;
        if (z3 != z4) {
            this.f1031x = 0;
        }
        int size = View.MeasureSpec.getSize(i2);
        if (this.f1030w && (mVar = this.f1023p) != null && size != this.f1031x) {
            this.f1031x = size;
            mVar.p(true);
        }
        int childCount = getChildCount();
        if (!this.f1030w || childCount <= 0) {
            for (int i14 = 0; i14 < childCount; i14++) {
                C0218m c0218m = (C0218m) getChildAt(i14).getLayoutParams();
                ((LinearLayout.LayoutParams) c0218m).rightMargin = 0;
                ((LinearLayout.LayoutParams) c0218m).leftMargin = 0;
            }
            super.onMeasure(i2, i3);
            return;
        }
        int mode = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i2);
        int size3 = View.MeasureSpec.getSize(i3);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i3, paddingBottom, -2);
        int i15 = size2 - paddingRight;
        int i16 = this.f1032y;
        int i17 = i15 / i16;
        int i18 = i15 % i16;
        if (i17 == 0) {
            setMeasuredDimension(i15, 0);
            return;
        }
        int i19 = (i18 / i17) + i16;
        int childCount2 = getChildCount();
        int i20 = 0;
        int iMax = 0;
        int i21 = 0;
        boolean z5 = false;
        int i22 = 0;
        int iMax2 = 0;
        long j2 = 0;
        while (true) {
            i4 = this.f1033z;
            if (i21 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i21);
            int i23 = size3;
            if (childAt.getVisibility() == 8) {
                i11 = i15;
                i12 = paddingBottom;
            } else {
                boolean z6 = childAt instanceof ActionMenuItemView;
                int i24 = i20 + 1;
                if (z6) {
                    childAt.setPadding(i4, 0, i4, 0);
                }
                C0218m c0218m2 = (C0218m) childAt.getLayoutParams();
                c0218m2.f2496f = false;
                c0218m2.f2493c = 0;
                c0218m2.f2492b = 0;
                c0218m2.f2494d = false;
                ((LinearLayout.LayoutParams) c0218m2).leftMargin = 0;
                ((LinearLayout.LayoutParams) c0218m2).rightMargin = 0;
                c0218m2.f2495e = z6 && (TextUtils.isEmpty(((ActionMenuItemView) childAt).getText()) ^ true);
                int i25 = c0218m2.f2491a ? 1 : i17;
                C0218m c0218m3 = (C0218m) childAt.getLayoutParams();
                i11 = i15;
                i12 = paddingBottom;
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - paddingBottom, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z6 ? (ActionMenuItemView) childAt : null;
                boolean z7 = actionMenuItemView != null && (TextUtils.isEmpty(actionMenuItemView.getText()) ^ true);
                if (i25 <= 0 || (z7 && i25 < 2)) {
                    i13 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i25 * i19, Integer.MIN_VALUE), iMakeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i13 = measuredWidth / i19;
                    if (measuredWidth % i19 != 0) {
                        i13++;
                    }
                    if (z7 && i13 < 2) {
                        i13 = 2;
                    }
                }
                c0218m3.f2494d = !c0218m3.f2491a && z7;
                c0218m3.f2492b = i13;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i13 * i19, 1073741824), iMakeMeasureSpec);
                iMax = Math.max(iMax, i13);
                if (c0218m2.f2494d) {
                    i22++;
                }
                if (c0218m2.f2491a) {
                    z5 = true;
                }
                i17 -= i13;
                iMax2 = Math.max(iMax2, childAt.getMeasuredHeight());
                if (i13 == 1) {
                    j2 |= 1 << i21;
                }
                i20 = i24;
            }
            i21++;
            size3 = i23;
            paddingBottom = i12;
            i15 = i11;
        }
        int i26 = i15;
        int i27 = size3;
        int i28 = iMax2;
        boolean z8 = z5 && i20 == 2;
        boolean z9 = false;
        while (i22 > 0 && i17 > 0) {
            int i29 = Integer.MAX_VALUE;
            int i30 = 0;
            int i31 = 0;
            long j3 = 0;
            while (i31 < childCount2) {
                int i32 = i28;
                C0218m c0218m4 = (C0218m) getChildAt(i31).getLayoutParams();
                boolean z10 = z9;
                if (c0218m4.f2494d) {
                    int i33 = c0218m4.f2492b;
                    if (i33 < i29) {
                        j3 = 1 << i31;
                        i29 = i33;
                        i30 = 1;
                    } else if (i33 == i29) {
                        i30++;
                        j3 |= 1 << i31;
                    }
                }
                i31++;
                z9 = z10;
                i28 = i32;
            }
            i6 = i28;
            z2 = z9;
            j2 |= j3;
            if (i30 > i17) {
                i5 = mode;
                break;
            }
            int i34 = i29 + 1;
            int i35 = 0;
            while (i35 < childCount2) {
                View childAt2 = getChildAt(i35);
                C0218m c0218m5 = (C0218m) childAt2.getLayoutParams();
                int i36 = mode;
                int i37 = childMeasureSpec;
                int i38 = childCount2;
                long j4 = 1 << i35;
                if ((j3 & j4) != 0) {
                    if (z8 && c0218m5.f2495e) {
                        r1 = 1;
                        r1 = 1;
                        if (i17 == 1) {
                            childAt2.setPadding(i4 + i19, 0, i4, 0);
                        }
                    } else {
                        r1 = 1;
                    }
                    c0218m5.f2492b += r1;
                    c0218m5.f2496f = r1;
                    i17--;
                } else if (c0218m5.f2492b == i34) {
                    j2 |= j4;
                }
                i35++;
                childMeasureSpec = i37;
                mode = i36;
                childCount2 = i38;
            }
            i28 = i6;
            z9 = true;
        }
        i5 = mode;
        i6 = i28;
        z2 = z9;
        int i39 = childMeasureSpec;
        int i40 = childCount2;
        boolean z11 = !z5 && i20 == 1;
        if (i17 <= 0 || j2 == 0 || (i17 >= i20 - 1 && !z11 && iMax <= 1)) {
            i7 = i40;
        } else {
            float fBitCount = Long.bitCount(j2);
            if (!z11) {
                if ((j2 & 1) != 0 && !((C0218m) getChildAt(0).getLayoutParams()).f2495e) {
                    fBitCount -= 0.5f;
                }
                int i41 = i40 - 1;
                if ((j2 & (1 << i41)) != 0 && !((C0218m) getChildAt(i41).getLayoutParams()).f2495e) {
                    fBitCount -= 0.5f;
                }
            }
            int i42 = fBitCount > 0.0f ? (int) ((i17 * i19) / fBitCount) : 0;
            i7 = i40;
            for (int i43 = 0; i43 < i7; i43++) {
                if ((j2 & (1 << i43)) != 0) {
                    View childAt3 = getChildAt(i43);
                    C0218m c0218m6 = (C0218m) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        c0218m6.f2493c = i42;
                        c0218m6.f2496f = true;
                        if (i43 == 0 && !c0218m6.f2495e) {
                            ((LinearLayout.LayoutParams) c0218m6).leftMargin = (-i42) / 2;
                        }
                        z2 = true;
                    } else if (c0218m6.f2491a) {
                        c0218m6.f2493c = i42;
                        c0218m6.f2496f = true;
                        ((LinearLayout.LayoutParams) c0218m6).rightMargin = (-i42) / 2;
                        z2 = true;
                    } else {
                        if (i43 != 0) {
                            ((LinearLayout.LayoutParams) c0218m6).leftMargin = i42 / 2;
                        }
                        if (i43 != i7 - 1) {
                            ((LinearLayout.LayoutParams) c0218m6).rightMargin = i42 / 2;
                        }
                    }
                }
            }
        }
        if (z2) {
            int i44 = 0;
            while (i44 < i7) {
                View childAt4 = getChildAt(i44);
                C0218m c0218m7 = (C0218m) childAt4.getLayoutParams();
                if (c0218m7.f2496f) {
                    i10 = i39;
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((c0218m7.f2492b * i19) + c0218m7.f2493c, 1073741824), i10);
                } else {
                    i10 = i39;
                }
                i44++;
                i39 = i10;
            }
        }
        if (i5 != 1073741824) {
            i9 = i26;
            i8 = i6;
        } else {
            i8 = i27;
            i9 = i26;
        }
        setMeasuredDimension(i9, i8);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setExpandedActionViewsExclusive(boolean z2) {
        this.f1027t.f2484q = z2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setOnMenuItemClickListener(InterfaceC0220n interfaceC0220n) {
        this.f1022A = interfaceC0220n;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        C0214k c0214k = this.f1027t;
        C0212j c0212j = c0214k.f2476i;
        if (c0212j != null) {
            c0212j.setImageDrawable(drawable);
        } else {
            c0214k.f2478k = true;
            c0214k.f2477j = drawable;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setOverflowReserved(boolean z2) {
        this.f1026s = z2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setPopupTheme(int i2) {
        if (this.f1025r != i2) {
            this.f1025r = i2;
            if (i2 == 0) {
                this.f1024q = getContext();
            } else {
                this.f1024q = new ContextThemeWrapper(getContext(), i2);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setPresenter(C0214k c0214k) {
        this.f1027t = c0214k;
        c0214k.h = this;
        this.f1023p = c0214k.f2471c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // k.AbstractC0242y0, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0218m(getContext(), attributeSet);
    }
}
