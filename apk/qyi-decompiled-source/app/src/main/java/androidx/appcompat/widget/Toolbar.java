package androidx.appcompat.widget;

import A.InterfaceC0013n;
import A.V;
import A.r;
import E.h;
import F.b;
import a.AbstractC0052a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.work.C;
import com.qyi.app.R;
import f.AbstractC0113a;
import g.ViewOnClickListenerC0125c;
import i.C0169i;
import j.k;
import j.m;
import j.o;
import j.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import k.C0190A;
import k.C0201d0;
import k.C0214k;
import k.C0243z;
import k.InterfaceC0219m0;
import k.P0;
import k.W0;
import k.X0;
import k.Y0;
import k.Z0;
import k.a1;
import k.b1;
import k.c1;
import k.e1;
import k.m1;

/* loaded from: classes.dex */
public class Toolbar extends ViewGroup implements InterfaceC0013n {

    /* renamed from: A, reason: collision with root package name */
    public ColorStateList f1048A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f1049B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f1050C;

    /* renamed from: D, reason: collision with root package name */
    public final ArrayList f1051D;

    /* renamed from: E, reason: collision with root package name */
    public final ArrayList f1052E;

    /* renamed from: F, reason: collision with root package name */
    public final int[] f1053F;

    /* renamed from: G, reason: collision with root package name */
    public final r f1054G;

    /* renamed from: H, reason: collision with root package name */
    public ArrayList f1055H;

    /* renamed from: I, reason: collision with root package name */
    public b1 f1056I;

    /* renamed from: J, reason: collision with root package name */
    public final X0 f1057J;

    /* renamed from: K, reason: collision with root package name */
    public e1 f1058K;

    /* renamed from: L, reason: collision with root package name */
    public C0214k f1059L;

    /* renamed from: M, reason: collision with root package name */
    public Z0 f1060M;

    /* renamed from: N, reason: collision with root package name */
    public x f1061N;

    /* renamed from: O, reason: collision with root package name */
    public k f1062O;

    /* renamed from: P, reason: collision with root package name */
    public boolean f1063P;

    /* renamed from: Q, reason: collision with root package name */
    public OnBackInvokedCallback f1064Q;

    /* renamed from: R, reason: collision with root package name */
    public OnBackInvokedDispatcher f1065R;

    /* renamed from: S, reason: collision with root package name */
    public boolean f1066S;

    /* renamed from: T, reason: collision with root package name */
    public final b f1067T;

    /* renamed from: a, reason: collision with root package name */
    public ActionMenuView f1068a;

    /* renamed from: b, reason: collision with root package name */
    public C0201d0 f1069b;

    /* renamed from: c, reason: collision with root package name */
    public C0201d0 f1070c;

    /* renamed from: d, reason: collision with root package name */
    public C0243z f1071d;

    /* renamed from: e, reason: collision with root package name */
    public C0190A f1072e;

    /* renamed from: f, reason: collision with root package name */
    public final Drawable f1073f;

    /* renamed from: g, reason: collision with root package name */
    public final CharSequence f1074g;
    public C0243z h;

    /* renamed from: i, reason: collision with root package name */
    public View f1075i;

    /* renamed from: j, reason: collision with root package name */
    public Context f1076j;

    /* renamed from: k, reason: collision with root package name */
    public int f1077k;

    /* renamed from: l, reason: collision with root package name */
    public int f1078l;

    /* renamed from: m, reason: collision with root package name */
    public int f1079m;

    /* renamed from: n, reason: collision with root package name */
    public final int f1080n;

    /* renamed from: o, reason: collision with root package name */
    public final int f1081o;

    /* renamed from: p, reason: collision with root package name */
    public int f1082p;

    /* renamed from: q, reason: collision with root package name */
    public int f1083q;

    /* renamed from: r, reason: collision with root package name */
    public int f1084r;

    /* renamed from: s, reason: collision with root package name */
    public int f1085s;

    /* renamed from: t, reason: collision with root package name */
    public P0 f1086t;

    /* renamed from: u, reason: collision with root package name */
    public int f1087u;

    /* renamed from: v, reason: collision with root package name */
    public int f1088v;

    /* renamed from: w, reason: collision with root package name */
    public final int f1089w;

    /* renamed from: x, reason: collision with root package name */
    public CharSequence f1090x;

    /* renamed from: y, reason: collision with root package name */
    public CharSequence f1091y;

    /* renamed from: z, reason: collision with root package name */
    public ColorStateList f1092z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Toolbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.toolbarStyle);
        this.f1089w = 8388627;
        this.f1051D = new ArrayList();
        this.f1052E = new ArrayList();
        this.f1053F = new int[2];
        this.f1054G = new r(new W0(this, 1));
        this.f1055H = new ArrayList();
        this.f1057J = new X0(this);
        this.f1067T = new b(8, this);
        Context context2 = getContext();
        int[] iArr = AbstractC0113a.f1654w;
        h hVarN = h.n(context2, attributeSet, iArr, R.attr.toolbarStyle, 0);
        V.g(this, context, iArr, attributeSet, (TypedArray) hVarN.f128d, R.attr.toolbarStyle);
        TypedArray typedArray = (TypedArray) hVarN.f128d;
        this.f1078l = typedArray.getResourceId(28, 0);
        this.f1079m = typedArray.getResourceId(19, 0);
        this.f1089w = typedArray.getInteger(0, 8388627);
        this.f1080n = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.f1085s = dimensionPixelOffset;
        this.f1084r = dimensionPixelOffset;
        this.f1083q = dimensionPixelOffset;
        this.f1082p = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.f1082p = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.f1083q = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.f1084r = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.f1085s = dimensionPixelOffset5;
        }
        this.f1081o = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        d();
        P0 p02 = this.f1086t;
        p02.h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            p02.f2346e = dimensionPixelSize;
            p02.f2342a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            p02.f2347f = dimensionPixelSize2;
            p02.f2343b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            p02.a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.f1087u = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.f1088v = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.f1073f = hVarN.j(4);
        this.f1074g = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.f1076j = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable drawableJ = hVarN.j(16);
        if (drawableJ != null) {
            setNavigationIcon(drawableJ);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable drawableJ2 = hVarN.j(11);
        if (drawableJ2 != null) {
            setLogo(drawableJ2);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(hVarN.i(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(hVarN.i(20));
        }
        if (typedArray.hasValue(14)) {
            getMenuInflater().inflate(typedArray.getResourceId(14, 0), getMenu());
        }
        hVarN.q();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i2 = 0; i2 < menu.size(); i2++) {
            arrayList.add(menu.getItem(i2));
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private MenuInflater getMenuInflater() {
        return new C0169i(getContext());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static a1 h() {
        a1 a1Var = new a1(-2, -2);
        a1Var.f2396b = 0;
        a1Var.f2395a = 8388627;
        return a1Var;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static a1 i(ViewGroup.LayoutParams layoutParams) {
        boolean z2 = layoutParams instanceof a1;
        if (z2) {
            a1 a1Var = (a1) layoutParams;
            a1 a1Var2 = new a1(a1Var);
            a1Var2.f2396b = 0;
            a1Var2.f2396b = a1Var.f2396b;
            return a1Var2;
        }
        if (z2) {
            a1 a1Var3 = new a1((a1) layoutParams);
            a1Var3.f2396b = 0;
            return a1Var3;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            a1 a1Var4 = new a1(layoutParams);
            a1Var4.f2396b = 0;
            return a1Var4;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        a1 a1Var5 = new a1(marginLayoutParams);
        a1Var5.f2396b = 0;
        ((ViewGroup.MarginLayoutParams) a1Var5).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) a1Var5).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) a1Var5).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) a1Var5).bottomMargin = marginLayoutParams.bottomMargin;
        return a1Var5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(ArrayList arrayList, int i2) {
        boolean z2 = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i2, getLayoutDirection());
        arrayList.clear();
        if (!z2) {
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                a1 a1Var = (a1) childAt.getLayoutParams();
                if (a1Var.f2396b == 0 && t(childAt)) {
                    int i4 = a1Var.f2395a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i4, layoutDirection) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i5 = childCount - 1; i5 >= 0; i5--) {
            View childAt2 = getChildAt(i5);
            a1 a1Var2 = (a1) childAt2.getLayoutParams();
            if (a1Var2.f2396b == 0 && t(childAt2)) {
                int i6 = a1Var2.f2395a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i6, layoutDirection2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(View view, boolean z2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        a1 a1VarH = layoutParams == null ? h() : !checkLayoutParams(layoutParams) ? i(layoutParams) : (a1) layoutParams;
        a1VarH.f2396b = 1;
        if (!z2 || this.f1075i == null) {
            addView(view, a1VarH);
        } else {
            view.setLayoutParams(a1VarH);
            this.f1052E.add(view);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        if (this.h == null) {
            C0243z c0243z = new C0243z(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.h = c0243z;
            c0243z.setImageDrawable(this.f1073f);
            this.h.setContentDescription(this.f1074g);
            a1 a1VarH = h();
            a1VarH.f2395a = (this.f1080n & 112) | 8388611;
            a1VarH.f2396b = 2;
            this.h.setLayoutParams(a1VarH);
            this.h.setOnClickListener(new ViewOnClickListenerC0125c(2, this));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof a1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        if (this.f1086t == null) {
            P0 p02 = new P0();
            p02.f2342a = 0;
            p02.f2343b = 0;
            p02.f2344c = Integer.MIN_VALUE;
            p02.f2345d = Integer.MIN_VALUE;
            p02.f2346e = 0;
            p02.f2347f = 0;
            p02.f2348g = false;
            p02.h = false;
            this.f1086t = p02;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e() {
        f();
        ActionMenuView actionMenuView = this.f1068a;
        if (actionMenuView.f1023p == null) {
            m mVar = (m) actionMenuView.getMenu();
            if (this.f1060M == null) {
                this.f1060M = new Z0(this);
            }
            this.f1068a.setExpandedActionViewsExclusive(true);
            mVar.b(this.f1060M, this.f1076j);
            v();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f() {
        if (this.f1068a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.f1068a = actionMenuView;
            actionMenuView.setPopupTheme(this.f1077k);
            this.f1068a.setOnMenuItemClickListener(this.f1057J);
            ActionMenuView actionMenuView2 = this.f1068a;
            x xVar = this.f1061N;
            X0 x0 = new X0(this);
            actionMenuView2.f1028u = xVar;
            actionMenuView2.f1029v = x0;
            a1 a1VarH = h();
            a1VarH.f2395a = (this.f1080n & 112) | 8388613;
            this.f1068a.setLayoutParams(a1VarH);
            b(this.f1068a, false);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g() {
        if (this.f1071d == null) {
            this.f1071d = new C0243z(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            a1 a1VarH = h();
            a1VarH.f2395a = (this.f1080n & 112) | 8388611;
            this.f1071d.setLayoutParams(a1VarH);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return h();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CharSequence getCollapseContentDescription() {
        C0243z c0243z = this.h;
        if (c0243z != null) {
            return c0243z.getContentDescription();
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Drawable getCollapseIcon() {
        C0243z c0243z = this.h;
        if (c0243z != null) {
            return c0243z.getDrawable();
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int getContentInsetEnd() {
        P0 p02 = this.f1086t;
        if (p02 != null) {
            return p02.f2348g ? p02.f2342a : p02.f2343b;
        }
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int getContentInsetEndWithActions() {
        int i2 = this.f1088v;
        return i2 != Integer.MIN_VALUE ? i2 : getContentInsetEnd();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int getContentInsetLeft() {
        P0 p02 = this.f1086t;
        if (p02 != null) {
            return p02.f2342a;
        }
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int getContentInsetRight() {
        P0 p02 = this.f1086t;
        if (p02 != null) {
            return p02.f2343b;
        }
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int getContentInsetStart() {
        P0 p02 = this.f1086t;
        if (p02 != null) {
            return p02.f2348g ? p02.f2343b : p02.f2342a;
        }
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int getContentInsetStartWithNavigation() {
        int i2 = this.f1087u;
        return i2 != Integer.MIN_VALUE ? i2 : getContentInsetStart();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int getCurrentContentInsetEnd() {
        m mVar;
        ActionMenuView actionMenuView = this.f1068a;
        return (actionMenuView == null || (mVar = actionMenuView.f1023p) == null || !mVar.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f1088v, 0));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f1087u, 0)) : getContentInsetStart();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Drawable getLogo() {
        C0190A c0190a = this.f1072e;
        if (c0190a != null) {
            return c0190a.getDrawable();
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CharSequence getLogoDescription() {
        C0190A c0190a = this.f1072e;
        if (c0190a != null) {
            return c0190a.getContentDescription();
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Menu getMenu() {
        e();
        return this.f1068a.getMenu();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public View getNavButtonView() {
        return this.f1071d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CharSequence getNavigationContentDescription() {
        C0243z c0243z = this.f1071d;
        if (c0243z != null) {
            return c0243z.getContentDescription();
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Drawable getNavigationIcon() {
        C0243z c0243z = this.f1071d;
        if (c0243z != null) {
            return c0243z.getDrawable();
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0214k getOuterActionMenuPresenter() {
        return this.f1059L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Drawable getOverflowIcon() {
        e();
        return this.f1068a.getOverflowIcon();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Context getPopupContext() {
        return this.f1076j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int getPopupTheme() {
        return this.f1077k;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CharSequence getSubtitle() {
        return this.f1091y;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final TextView getSubtitleTextView() {
        return this.f1070c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CharSequence getTitle() {
        return this.f1090x;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int getTitleMarginBottom() {
        return this.f1085s;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int getTitleMarginEnd() {
        return this.f1083q;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int getTitleMarginStart() {
        return this.f1082p;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int getTitleMarginTop() {
        return this.f1084r;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final TextView getTitleTextView() {
        return this.f1069b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public InterfaceC0219m0 getWrapper() {
        if (this.f1058K == null) {
            this.f1058K = new e1(this, true);
        }
        return this.f1058K;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int j(View view, int i2) {
        a1 a1Var = (a1) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i3 = i2 > 0 ? (measuredHeight - i2) / 2 : 0;
        int i4 = a1Var.f2395a & 112;
        if (i4 != 16 && i4 != 48 && i4 != 80) {
            i4 = this.f1089w & 112;
        }
        if (i4 == 48) {
            return getPaddingTop() - i3;
        }
        if (i4 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) a1Var).bottomMargin) - i3;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i5 = ((ViewGroup.MarginLayoutParams) a1Var).topMargin;
        if (iMax < i5) {
            iMax = i5;
        } else {
            int i6 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i7 = ((ViewGroup.MarginLayoutParams) a1Var).bottomMargin;
            if (i6 < i7) {
                iMax = Math.max(0, iMax - (i7 - i6));
            }
        }
        return paddingTop + iMax;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m() {
        Iterator it = this.f1055H.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(((MenuItem) it.next()).getItemId());
        }
        getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        getMenuInflater();
        this.f1054G.a();
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f1055H = currentMenuItems2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean n(View view) {
        return view.getParent() == this || this.f1052E.contains(view);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean o() {
        C0214k c0214k;
        ActionMenuView actionMenuView = this.f1068a;
        return (actionMenuView == null || (c0214k = actionMenuView.f1027t) == null || !c0214k.i()) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f1067T);
        v();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f1050C = false;
        }
        if (!this.f1050C) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f1050C = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f1050C = false;
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0298 A[LOOP:0: B:105:0x0296->B:106:0x0298, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02b5 A[LOOP:1: B:108:0x02b3->B:109:0x02b5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02d3 A[LOOP:2: B:111:0x02d1->B:112:0x02d3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0321 A[LOOP:3: B:120:0x031f->B:121:0x0321, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0221  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        int iP;
        int iQ;
        boolean zT;
        boolean zT2;
        int i6;
        int measuredHeight;
        int i7;
        int i8;
        boolean z3;
        int i9;
        int i10;
        int i11;
        int paddingTop;
        int i12;
        int i13;
        int i14;
        int i15;
        int size;
        int iP2;
        int i16;
        int size2;
        int i17;
        int size3;
        int i18;
        int i19;
        int i20;
        int size4;
        boolean z4 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i21 = width - paddingRight;
        int[] iArr = this.f1053F;
        iArr[1] = 0;
        iArr[0] = 0;
        WeakHashMap weakHashMap = V.f20a;
        int minimumHeight = getMinimumHeight();
        int iMin = minimumHeight >= 0 ? Math.min(minimumHeight, i5 - i3) : 0;
        if (!t(this.f1071d)) {
            iP = paddingLeft;
        } else {
            if (z4) {
                iQ = q(this.f1071d, i21, iMin, iArr);
                iP = paddingLeft;
                if (t(this.h)) {
                    if (z4) {
                        iQ = q(this.h, iQ, iMin, iArr);
                    } else {
                        iP = p(this.h, iP, iMin, iArr);
                    }
                }
                if (t(this.f1068a)) {
                    if (z4) {
                        iP = p(this.f1068a, iP, iMin, iArr);
                    } else {
                        iQ = q(this.f1068a, iQ, iMin, iArr);
                    }
                }
                int currentContentInsetLeft = getCurrentContentInsetLeft();
                int currentContentInsetRight = getCurrentContentInsetRight();
                iArr[0] = Math.max(0, currentContentInsetLeft - iP);
                iArr[1] = Math.max(0, currentContentInsetRight - (i21 - iQ));
                int iMax = Math.max(iP, currentContentInsetLeft);
                int iMin2 = Math.min(iQ, i21 - currentContentInsetRight);
                if (t(this.f1075i)) {
                    if (z4) {
                        iMin2 = q(this.f1075i, iMin2, iMin, iArr);
                    } else {
                        iMax = p(this.f1075i, iMax, iMin, iArr);
                    }
                }
                if (t(this.f1072e)) {
                    if (z4) {
                        iMin2 = q(this.f1072e, iMin2, iMin, iArr);
                    } else {
                        iMax = p(this.f1072e, iMax, iMin, iArr);
                    }
                }
                zT = t(this.f1069b);
                zT2 = t(this.f1070c);
                if (zT) {
                    i6 = paddingRight;
                    measuredHeight = 0;
                } else {
                    a1 a1Var = (a1) this.f1069b.getLayoutParams();
                    i6 = paddingRight;
                    measuredHeight = ((ViewGroup.MarginLayoutParams) a1Var).bottomMargin + this.f1069b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) a1Var).topMargin;
                }
                if (zT2) {
                    i7 = width;
                } else {
                    a1 a1Var2 = (a1) this.f1070c.getLayoutParams();
                    i7 = width;
                    measuredHeight += this.f1070c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) a1Var2).topMargin + ((ViewGroup.MarginLayoutParams) a1Var2).bottomMargin;
                }
                if (!zT || zT2) {
                    C0201d0 c0201d0 = !zT ? this.f1069b : this.f1070c;
                    C0201d0 c0201d02 = !zT2 ? this.f1070c : this.f1069b;
                    a1 a1Var3 = (a1) c0201d0.getLayoutParams();
                    a1 a1Var4 = (a1) c0201d02.getLayoutParams();
                    if ((zT || this.f1069b.getMeasuredWidth() <= 0) && (!zT2 || this.f1070c.getMeasuredWidth() <= 0)) {
                        i8 = paddingLeft;
                        z3 = false;
                    } else {
                        i8 = paddingLeft;
                        z3 = true;
                    }
                    i9 = this.f1089w & 112;
                    i10 = iMin;
                    if (i9 == 48) {
                        i11 = iMax;
                        paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) a1Var3).topMargin + this.f1084r;
                    } else if (i9 != 80) {
                        int iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                        i11 = iMax;
                        int i22 = ((ViewGroup.MarginLayoutParams) a1Var3).topMargin + this.f1084r;
                        if (iMax2 < i22) {
                            iMax2 = i22;
                        } else {
                            int i23 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                            int i24 = ((ViewGroup.MarginLayoutParams) a1Var3).bottomMargin;
                            int i25 = this.f1085s;
                            if (i23 < i24 + i25) {
                                iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) a1Var4).bottomMargin + i25) - i23));
                            }
                        }
                        paddingTop = paddingTop2 + iMax2;
                    } else {
                        i11 = iMax;
                        paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) a1Var4).bottomMargin) - this.f1085s) - measuredHeight;
                    }
                    if (z4) {
                        int i26 = (z3 ? this.f1082p : 0) - iArr[1];
                        iMin2 -= Math.max(0, i26);
                        iArr[1] = Math.max(0, -i26);
                        if (zT) {
                            a1 a1Var5 = (a1) this.f1069b.getLayoutParams();
                            int measuredWidth = iMin2 - this.f1069b.getMeasuredWidth();
                            int measuredHeight2 = this.f1069b.getMeasuredHeight() + paddingTop;
                            this.f1069b.layout(measuredWidth, paddingTop, iMin2, measuredHeight2);
                            i14 = measuredWidth - this.f1083q;
                            paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) a1Var5).bottomMargin;
                        } else {
                            i14 = iMin2;
                        }
                        if (zT2) {
                            int i27 = paddingTop + ((ViewGroup.MarginLayoutParams) ((a1) this.f1070c.getLayoutParams())).topMargin;
                            this.f1070c.layout(iMin2 - this.f1070c.getMeasuredWidth(), i27, iMin2, this.f1070c.getMeasuredHeight() + i27);
                            i15 = iMin2 - this.f1083q;
                        } else {
                            i15 = iMin2;
                        }
                        if (z3) {
                            iMin2 = Math.min(i14, i15);
                        }
                        iMax = i11;
                    } else {
                        int i28 = (z3 ? this.f1082p : 0) - iArr[0];
                        iMax = Math.max(0, i28) + i11;
                        iArr[0] = Math.max(0, -i28);
                        if (zT) {
                            a1 a1Var6 = (a1) this.f1069b.getLayoutParams();
                            int measuredWidth2 = this.f1069b.getMeasuredWidth() + iMax;
                            int measuredHeight3 = this.f1069b.getMeasuredHeight() + paddingTop;
                            this.f1069b.layout(iMax, paddingTop, measuredWidth2, measuredHeight3);
                            i12 = measuredWidth2 + this.f1083q;
                            paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) a1Var6).bottomMargin;
                        } else {
                            i12 = iMax;
                        }
                        if (zT2) {
                            int i29 = paddingTop + ((ViewGroup.MarginLayoutParams) ((a1) this.f1070c.getLayoutParams())).topMargin;
                            int measuredWidth3 = this.f1070c.getMeasuredWidth() + iMax;
                            this.f1070c.layout(iMax, i29, measuredWidth3, this.f1070c.getMeasuredHeight() + i29);
                            i13 = measuredWidth3 + this.f1083q;
                        } else {
                            i13 = iMax;
                        }
                        if (z3) {
                            iMax = Math.max(i12, i13);
                        }
                    }
                } else {
                    i8 = paddingLeft;
                    i10 = iMin;
                }
                ArrayList arrayList = this.f1051D;
                a(arrayList, 3);
                size = arrayList.size();
                iP2 = iMax;
                for (i16 = 0; i16 < size; i16++) {
                    iP2 = p((View) arrayList.get(i16), iP2, i10, iArr);
                }
                int i30 = i10;
                a(arrayList, 5);
                size2 = arrayList.size();
                for (i17 = 0; i17 < size2; i17++) {
                    iMin2 = q((View) arrayList.get(i17), iMin2, i30, iArr);
                }
                a(arrayList, 1);
                int i31 = iArr[0];
                int i32 = iArr[1];
                size3 = arrayList.size();
                int i33 = i32;
                int i34 = i31;
                i18 = 0;
                int measuredWidth4 = 0;
                while (i18 < size3) {
                    View view = (View) arrayList.get(i18);
                    a1 a1Var7 = (a1) view.getLayoutParams();
                    int i35 = ((ViewGroup.MarginLayoutParams) a1Var7).leftMargin - i34;
                    int i36 = ((ViewGroup.MarginLayoutParams) a1Var7).rightMargin - i33;
                    int iMax3 = Math.max(0, i35);
                    int iMax4 = Math.max(0, i36);
                    int iMax5 = Math.max(0, -i35);
                    int iMax6 = Math.max(0, -i36);
                    measuredWidth4 += view.getMeasuredWidth() + iMax3 + iMax4;
                    i18++;
                    i33 = iMax6;
                    i34 = iMax5;
                }
                i20 = ((((i7 - i8) - i6) / 2) + i8) - (measuredWidth4 / 2);
                int i37 = measuredWidth4 + i20;
                if (i20 >= iP2) {
                    iP2 = i37 > iMin2 ? i20 - (i37 - iMin2) : i20;
                }
                size4 = arrayList.size();
                for (i19 = 0; i19 < size4; i19++) {
                    iP2 = p((View) arrayList.get(i19), iP2, i30, iArr);
                }
                arrayList.clear();
            }
            iP = p(this.f1071d, paddingLeft, iMin, iArr);
        }
        iQ = i21;
        if (t(this.h)) {
        }
        if (t(this.f1068a)) {
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iP);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i21 - iQ));
        int iMax7 = Math.max(iP, currentContentInsetLeft2);
        int iMin22 = Math.min(iQ, i21 - currentContentInsetRight2);
        if (t(this.f1075i)) {
        }
        if (t(this.f1072e)) {
        }
        zT = t(this.f1069b);
        zT2 = t(this.f1070c);
        if (zT) {
        }
        if (zT2) {
        }
        if (zT) {
            if (!zT) {
            }
            if (!zT2) {
            }
            a1 a1Var32 = (a1) c0201d0.getLayoutParams();
            a1 a1Var42 = (a1) c0201d02.getLayoutParams();
            if (zT) {
                i8 = paddingLeft;
                z3 = false;
                i9 = this.f1089w & 112;
                i10 = iMin;
                if (i9 == 48) {
                }
                if (z4) {
                }
            } else {
                i8 = paddingLeft;
                z3 = false;
                i9 = this.f1089w & 112;
                i10 = iMin;
                if (i9 == 48) {
                }
                if (z4) {
                }
            }
        }
        ArrayList arrayList2 = this.f1051D;
        a(arrayList2, 3);
        size = arrayList2.size();
        iP2 = iMax7;
        while (i16 < size) {
        }
        int i302 = i10;
        a(arrayList2, 5);
        size2 = arrayList2.size();
        while (i17 < size2) {
        }
        a(arrayList2, 1);
        int i312 = iArr[0];
        int i322 = iArr[1];
        size3 = arrayList2.size();
        int i332 = i322;
        int i342 = i312;
        i18 = 0;
        int measuredWidth42 = 0;
        while (i18 < size3) {
        }
        i20 = ((((i7 - i8) - i6) / 2) + i8) - (measuredWidth42 / 2);
        int i372 = measuredWidth42 + i20;
        if (i20 >= iP2) {
        }
        size4 = arrayList2.size();
        while (i19 < size4) {
        }
        arrayList2.clear();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        char c2;
        char c3;
        int iK;
        int iMax;
        int iCombineMeasuredStates;
        int iK2;
        int iL;
        int iCombineMeasuredStates2;
        int iMax2;
        boolean z2 = m1.f2497a;
        int i4 = 0;
        if (getLayoutDirection() == 1) {
            c3 = 1;
            c2 = 0;
        } else {
            c2 = 1;
            c3 = 0;
        }
        if (t(this.f1071d)) {
            s(this.f1071d, i2, 0, i3, this.f1081o);
            iK = k(this.f1071d) + this.f1071d.getMeasuredWidth();
            iMax = Math.max(0, l(this.f1071d) + this.f1071d.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f1071d.getMeasuredState());
        } else {
            iK = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (t(this.h)) {
            s(this.h, i2, 0, i3, this.f1081o);
            iK = k(this.h) + this.h.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.h) + this.h.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.h.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, iK);
        int iMax4 = Math.max(0, currentContentInsetStart - iK);
        int[] iArr = this.f1053F;
        iArr[c3] = iMax4;
        if (t(this.f1068a)) {
            s(this.f1068a, i2, iMax3, i3, this.f1081o);
            iK2 = k(this.f1068a) + this.f1068a.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.f1068a) + this.f1068a.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f1068a.getMeasuredState());
        } else {
            iK2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax5 = iMax3 + Math.max(currentContentInsetEnd, iK2);
        iArr[c2] = Math.max(0, currentContentInsetEnd - iK2);
        if (t(this.f1075i)) {
            iMax5 += r(this.f1075i, i2, iMax5, i3, 0, iArr);
            iMax = Math.max(iMax, l(this.f1075i) + this.f1075i.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f1075i.getMeasuredState());
        }
        if (t(this.f1072e)) {
            iMax5 += r(this.f1072e, i2, iMax5, i3, 0, iArr);
            iMax = Math.max(iMax, l(this.f1072e) + this.f1072e.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f1072e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (((a1) childAt.getLayoutParams()).f2396b == 0 && t(childAt)) {
                iMax5 += r(childAt, i2, iMax5, i3, 0, iArr);
                iMax = Math.max(iMax, l(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
            }
        }
        int i6 = this.f1084r + this.f1085s;
        int i7 = this.f1082p + this.f1083q;
        if (t(this.f1069b)) {
            r(this.f1069b, i2, iMax5 + i7, i3, i6, iArr);
            int iK3 = k(this.f1069b) + this.f1069b.getMeasuredWidth();
            iL = l(this.f1069b) + this.f1069b.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f1069b.getMeasuredState());
            iMax2 = iK3;
        } else {
            iL = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (t(this.f1070c)) {
            iMax2 = Math.max(iMax2, r(this.f1070c, i2, iMax5 + i7, i3, iL + i6, iArr));
            iL = l(this.f1070c) + this.f1070c.getMeasuredHeight() + iL;
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f1070c.getMeasuredState());
        }
        int iMax6 = Math.max(iMax, iL);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax6;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight + iMax5 + iMax2, getSuggestedMinimumWidth()), i2, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i3, iCombineMeasuredStates2 << 16);
        if (!this.f1063P) {
            i4 = iResolveSizeAndState2;
            break;
        }
        int childCount2 = getChildCount();
        for (int i8 = 0; i8 < childCount2; i8++) {
            View childAt2 = getChildAt(i8);
            if (t(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                i4 = iResolveSizeAndState2;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, i4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof c1)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        c1 c1Var = (c1) parcelable;
        super.onRestoreInstanceState(c1Var.f188a);
        ActionMenuView actionMenuView = this.f1068a;
        m mVar = actionMenuView != null ? actionMenuView.f1023p : null;
        int i2 = c1Var.f2402c;
        if (i2 != 0 && this.f1060M != null && mVar != null && (menuItemFindItem = mVar.findItem(i2)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (c1Var.f2403d) {
            b bVar = this.f1067T;
            removeCallbacks(bVar);
            post(bVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i2) {
        super.onRtlPropertiesChanged(i2);
        d();
        P0 p02 = this.f1086t;
        boolean z2 = i2 == 1;
        if (z2 == p02.f2348g) {
            return;
        }
        p02.f2348g = z2;
        if (!p02.h) {
            p02.f2342a = p02.f2346e;
            p02.f2343b = p02.f2347f;
            return;
        }
        if (z2) {
            int i3 = p02.f2345d;
            if (i3 == Integer.MIN_VALUE) {
                i3 = p02.f2346e;
            }
            p02.f2342a = i3;
            int i4 = p02.f2344c;
            if (i4 == Integer.MIN_VALUE) {
                i4 = p02.f2347f;
            }
            p02.f2343b = i4;
            return;
        }
        int i5 = p02.f2344c;
        if (i5 == Integer.MIN_VALUE) {
            i5 = p02.f2346e;
        }
        p02.f2342a = i5;
        int i6 = p02.f2345d;
        if (i6 == Integer.MIN_VALUE) {
            i6 = p02.f2347f;
        }
        p02.f2343b = i6;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        o oVar;
        c1 c1Var = new c1(super.onSaveInstanceState());
        Z0 z02 = this.f1060M;
        if (z02 != null && (oVar = z02.f2390b) != null) {
            c1Var.f2402c = oVar.f2211a;
        }
        c1Var.f2403d = o();
        return c1Var;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1049B = false;
        }
        if (!this.f1049B) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f1049B = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f1049B = false;
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int p(View view, int i2, int i3, int[] iArr) {
        a1 a1Var = (a1) view.getLayoutParams();
        int i4 = ((ViewGroup.MarginLayoutParams) a1Var).leftMargin - iArr[0];
        int iMax = Math.max(0, i4) + i2;
        iArr[0] = Math.max(0, -i4);
        int iJ = j(view, i3);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iJ, iMax + measuredWidth, view.getMeasuredHeight() + iJ);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) a1Var).rightMargin + iMax;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int q(View view, int i2, int i3, int[] iArr) {
        a1 a1Var = (a1) view.getLayoutParams();
        int i4 = ((ViewGroup.MarginLayoutParams) a1Var).rightMargin - iArr[1];
        int iMax = i2 - Math.max(0, i4);
        iArr[1] = Math.max(0, -i4);
        int iJ = j(view, i3);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iJ, iMax, view.getMeasuredHeight() + iJ);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) a1Var).leftMargin);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int r(View view, int i2, int i3, int i4, int i5, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i6 = marginLayoutParams.leftMargin - iArr[0];
        int i7 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i7) + Math.max(0, i6);
        iArr[0] = Math.max(0, -i6);
        iArr[1] = Math.max(0, -i7);
        view.measure(ViewGroup.getChildMeasureSpec(i2, getPaddingRight() + getPaddingLeft() + iMax + i3, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i4, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i5, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void s(View view, int i2, int i3, int i4, int i5) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i3, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i4, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i5 >= 0) {
            if (mode != 0) {
                i5 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i5);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setBackInvokedCallbackEnabled(boolean z2) {
        if (this.f1066S != z2) {
            this.f1066S = z2;
            v();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setCollapseContentDescription(int i2) {
        setCollapseContentDescription(i2 != 0 ? getContext().getText(i2) : null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setCollapseIcon(int i2) {
        setCollapseIcon(AbstractC0052a.n(getContext(), i2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setCollapsible(boolean z2) {
        this.f1063P = z2;
        requestLayout();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setContentInsetEndWithActions(int i2) {
        if (i2 < 0) {
            i2 = Integer.MIN_VALUE;
        }
        if (i2 != this.f1088v) {
            this.f1088v = i2;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setContentInsetStartWithNavigation(int i2) {
        if (i2 < 0) {
            i2 = Integer.MIN_VALUE;
        }
        if (i2 != this.f1087u) {
            this.f1087u = i2;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setLogo(int i2) {
        setLogo(AbstractC0052a.n(getContext(), i2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setLogoDescription(int i2) {
        setLogoDescription(getContext().getText(i2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setNavigationContentDescription(int i2) {
        setNavigationContentDescription(i2 != 0 ? getContext().getText(i2) : null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setNavigationIcon(int i2) {
        setNavigationIcon(AbstractC0052a.n(getContext(), i2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        g();
        this.f1071d.setOnClickListener(onClickListener);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setOnMenuItemClickListener(b1 b1Var) {
        this.f1056I = b1Var;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setOverflowIcon(Drawable drawable) {
        e();
        this.f1068a.setOverflowIcon(drawable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setPopupTheme(int i2) {
        if (this.f1077k != i2) {
            this.f1077k = i2;
            if (i2 == 0) {
                this.f1076j = getContext();
            } else {
                this.f1076j = new ContextThemeWrapper(getContext(), i2);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setSubtitle(int i2) {
        setSubtitle(getContext().getText(i2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setSubtitleTextColor(int i2) {
        setSubtitleTextColor(ColorStateList.valueOf(i2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setTitle(int i2) {
        setTitle(getContext().getText(i2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setTitleMarginBottom(int i2) {
        this.f1085s = i2;
        requestLayout();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setTitleMarginEnd(int i2) {
        this.f1083q = i2;
        requestLayout();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setTitleMarginStart(int i2) {
        this.f1082p = i2;
        requestLayout();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setTitleMarginTop(int i2) {
        this.f1084r = i2;
        requestLayout();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setTitleTextColor(int i2) {
        setTitleTextColor(ColorStateList.valueOf(i2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean t(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean u() {
        C0214k c0214k;
        ActionMenuView actionMenuView = this.f1068a;
        return (actionMenuView == null || (c0214k = actionMenuView.f1027t) == null || !c0214k.l()) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void v() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = Y0.a(this);
            Z0 z02 = this.f1060M;
            boolean z2 = (z02 == null || z02.f2390b == null || onBackInvokedDispatcherA == null || !isAttachedToWindow() || !this.f1066S) ? false : true;
            if (z2 && this.f1065R == null) {
                if (this.f1064Q == null) {
                    this.f1064Q = Y0.b(new W0(this, 0));
                }
                Y0.c(onBackInvokedDispatcherA, this.f1064Q);
                this.f1065R = onBackInvokedDispatcherA;
                return;
            }
            if (z2 || (onBackInvokedDispatcher = this.f1065R) == null) {
                return;
            }
            Y0.d(onBackInvokedDispatcher, this.f1064Q);
            this.f1065R = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        a1 a1Var = new a1(context, attributeSet);
        a1Var.f2395a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0113a.f1634b);
        a1Var.f2395a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        a1Var.f2396b = 0;
        return a1Var;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        C0243z c0243z = this.h;
        if (c0243z != null) {
            c0243z.setContentDescription(charSequence);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.h.setImageDrawable(drawable);
        } else {
            C0243z c0243z = this.h;
            if (c0243z != null) {
                c0243z.setImageDrawable(this.f1073f);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.f1072e == null) {
                this.f1072e = new C0190A(getContext(), null, 0);
            }
            if (!n(this.f1072e)) {
                b(this.f1072e, true);
            }
        } else {
            C0190A c0190a = this.f1072e;
            if (c0190a != null && n(c0190a)) {
                removeView(this.f1072e);
                this.f1052E.remove(this.f1072e);
            }
        }
        C0190A c0190a2 = this.f1072e;
        if (c0190a2 != null) {
            c0190a2.setImageDrawable(drawable);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f1072e == null) {
            this.f1072e = new C0190A(getContext(), null, 0);
        }
        C0190A c0190a = this.f1072e;
        if (c0190a != null) {
            c0190a.setContentDescription(charSequence);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        C0243z c0243z = this.f1071d;
        if (c0243z != null) {
            c0243z.setContentDescription(charSequence);
            C.E(this.f1071d, charSequence);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            if (!n(this.f1071d)) {
                b(this.f1071d, true);
            }
        } else {
            C0243z c0243z = this.f1071d;
            if (c0243z != null && n(c0243z)) {
                removeView(this.f1071d);
                this.f1052E.remove(this.f1071d);
            }
        }
        C0243z c0243z2 = this.f1071d;
        if (c0243z2 != null) {
            c0243z2.setImageDrawable(drawable);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            C0201d0 c0201d0 = this.f1070c;
            if (c0201d0 != null && n(c0201d0)) {
                removeView(this.f1070c);
                this.f1052E.remove(this.f1070c);
            }
        } else {
            if (this.f1070c == null) {
                Context context = getContext();
                C0201d0 c0201d02 = new C0201d0(context, null);
                this.f1070c = c0201d02;
                c0201d02.setSingleLine();
                this.f1070c.setEllipsize(TextUtils.TruncateAt.END);
                int i2 = this.f1079m;
                if (i2 != 0) {
                    this.f1070c.setTextAppearance(context, i2);
                }
                ColorStateList colorStateList = this.f1048A;
                if (colorStateList != null) {
                    this.f1070c.setTextColor(colorStateList);
                }
            }
            if (!n(this.f1070c)) {
                b(this.f1070c, true);
            }
        }
        C0201d0 c0201d03 = this.f1070c;
        if (c0201d03 != null) {
            c0201d03.setText(charSequence);
        }
        this.f1091y = charSequence;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f1048A = colorStateList;
        C0201d0 c0201d0 = this.f1070c;
        if (c0201d0 != null) {
            c0201d0.setTextColor(colorStateList);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            C0201d0 c0201d0 = this.f1069b;
            if (c0201d0 != null && n(c0201d0)) {
                removeView(this.f1069b);
                this.f1052E.remove(this.f1069b);
            }
        } else {
            if (this.f1069b == null) {
                Context context = getContext();
                C0201d0 c0201d02 = new C0201d0(context, null);
                this.f1069b = c0201d02;
                c0201d02.setSingleLine();
                this.f1069b.setEllipsize(TextUtils.TruncateAt.END);
                int i2 = this.f1078l;
                if (i2 != 0) {
                    this.f1069b.setTextAppearance(context, i2);
                }
                ColorStateList colorStateList = this.f1092z;
                if (colorStateList != null) {
                    this.f1069b.setTextColor(colorStateList);
                }
            }
            if (!n(this.f1069b)) {
                b(this.f1069b, true);
            }
        }
        C0201d0 c0201d03 = this.f1069b;
        if (c0201d03 != null) {
            c0201d03.setText(charSequence);
        }
        this.f1090x = charSequence;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f1092z = colorStateList;
        C0201d0 c0201d0 = this.f1069b;
        if (c0201d0 != null) {
            c0201d0.setTextColor(colorStateList);
        }
    }
}
