package androidx.appcompat.widget;

import A.C0022x;
import A.I;
import A.InterfaceC0020v;
import A.InterfaceC0021w;
import A.K;
import A.V;
import A.b0;
import A.f0;
import A.h0;
import A.i0;
import A.j0;
import A.q0;
import A.r0;
import a.AbstractC0052a;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import com.qyi.app.R;
import g.O;
import i.k;
import j.m;
import j.x;
import java.util.WeakHashMap;
import k.C0202e;
import k.C0204f;
import k.C0214k;
import k.InterfaceC0200d;
import k.InterfaceC0217l0;
import k.InterfaceC0219m0;
import k.RunnableC0198c;
import k.Z0;
import k.e1;
import t.c;

@SuppressLint({"UnknownNullness"})
/* loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements InterfaceC0217l0, InterfaceC0020v, InterfaceC0021w {

    /* renamed from: C, reason: collision with root package name */
    public static final int[] f992C = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};

    /* renamed from: D, reason: collision with root package name */
    public static final r0 f993D;

    /* renamed from: E, reason: collision with root package name */
    public static final Rect f994E;

    /* renamed from: A, reason: collision with root package name */
    public final C0022x f995A;

    /* renamed from: B, reason: collision with root package name */
    public final C0204f f996B;

    /* renamed from: a, reason: collision with root package name */
    public int f997a;

    /* renamed from: b, reason: collision with root package name */
    public int f998b;

    /* renamed from: c, reason: collision with root package name */
    public ContentFrameLayout f999c;

    /* renamed from: d, reason: collision with root package name */
    public ActionBarContainer f1000d;

    /* renamed from: e, reason: collision with root package name */
    public InterfaceC0219m0 f1001e;

    /* renamed from: f, reason: collision with root package name */
    public Drawable f1002f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f1003g;
    public boolean h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f1004i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f1005j;

    /* renamed from: k, reason: collision with root package name */
    public int f1006k;

    /* renamed from: l, reason: collision with root package name */
    public int f1007l;

    /* renamed from: m, reason: collision with root package name */
    public final Rect f1008m;

    /* renamed from: n, reason: collision with root package name */
    public final Rect f1009n;

    /* renamed from: o, reason: collision with root package name */
    public final Rect f1010o;

    /* renamed from: p, reason: collision with root package name */
    public final Rect f1011p;

    /* renamed from: q, reason: collision with root package name */
    public r0 f1012q;

    /* renamed from: r, reason: collision with root package name */
    public r0 f1013r;

    /* renamed from: s, reason: collision with root package name */
    public r0 f1014s;

    /* renamed from: t, reason: collision with root package name */
    public r0 f1015t;

    /* renamed from: u, reason: collision with root package name */
    public InterfaceC0200d f1016u;

    /* renamed from: v, reason: collision with root package name */
    public OverScroller f1017v;

    /* renamed from: w, reason: collision with root package name */
    public ViewPropertyAnimator f1018w;

    /* renamed from: x, reason: collision with root package name */
    public final b0 f1019x;

    /* renamed from: y, reason: collision with root package name */
    public final RunnableC0198c f1020y;

    /* renamed from: z, reason: collision with root package name */
    public final RunnableC0198c f1021z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        int i2 = Build.VERSION.SDK_INT;
        j0 i0Var = i2 >= 30 ? new i0() : i2 >= 29 ? new h0() : new f0();
        i0Var.d(c.a(0, 1, 0, 1));
        f993D = i0Var.b();
        f994E = new Rect();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f998b = 0;
        this.f1008m = new Rect();
        this.f1009n = new Rect();
        this.f1010o = new Rect();
        this.f1011p = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        r0 r0Var = r0.f85b;
        this.f1012q = r0Var;
        this.f1013r = r0Var;
        this.f1014s = r0Var;
        this.f1015t = r0Var;
        this.f1019x = new b0(this);
        this.f1020y = new RunnableC0198c(this, 0);
        this.f1021z = new RunnableC0198c(this, 1);
        i(context);
        this.f995A = new C0022x();
        C0204f c0204f = new C0204f(context);
        c0204f.setWillNotDraw(true);
        this.f996B = c0204f;
        addView(c0204f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean g(View view, Rect rect, boolean z2) {
        boolean z3;
        C0202e c0202e = (C0202e) view.getLayoutParams();
        int i2 = ((ViewGroup.MarginLayoutParams) c0202e).leftMargin;
        int i3 = rect.left;
        if (i2 != i3) {
            ((ViewGroup.MarginLayoutParams) c0202e).leftMargin = i3;
            z3 = true;
        } else {
            z3 = false;
        }
        int i4 = ((ViewGroup.MarginLayoutParams) c0202e).topMargin;
        int i5 = rect.top;
        if (i4 != i5) {
            ((ViewGroup.MarginLayoutParams) c0202e).topMargin = i5;
            z3 = true;
        }
        int i6 = ((ViewGroup.MarginLayoutParams) c0202e).rightMargin;
        int i7 = rect.right;
        if (i6 != i7) {
            ((ViewGroup.MarginLayoutParams) c0202e).rightMargin = i7;
            z3 = true;
        }
        if (z2) {
            int i8 = ((ViewGroup.MarginLayoutParams) c0202e).bottomMargin;
            int i9 = rect.bottom;
            if (i8 != i9) {
                ((ViewGroup.MarginLayoutParams) c0202e).bottomMargin = i9;
                return true;
            }
        }
        return z3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // A.InterfaceC0020v
    public final void a(View view, View view2, int i2, int i3) {
        if (i3 == 0) {
            onNestedScrollAccepted(view, view2, i2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // A.InterfaceC0021w
    public final void b(View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
        c(view, i2, i3, i4, i5, i6);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // A.InterfaceC0020v
    public final void c(View view, int i2, int i3, int i4, int i5, int i6) {
        if (i6 == 0) {
            onNestedScroll(view, i2, i3, i4, i5);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0202e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // A.InterfaceC0020v
    public final void d(View view, int i2) {
        if (i2 == 0) {
            onStopNestedScroll(view);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.f1002f != null) {
            if (this.f1000d.getVisibility() == 0) {
                translationY = (int) (this.f1000d.getTranslationY() + this.f1000d.getBottom() + 0.5f);
            } else {
                translationY = 0;
            }
            this.f1002f.setBounds(0, translationY, getWidth(), this.f1002f.getIntrinsicHeight() + translationY);
            this.f1002f.draw(canvas);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // A.InterfaceC0020v
    public final boolean f(View view, View view2, int i2, int i3) {
        return i3 == 0 && onStartNestedScroll(view, view2, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0202e(-1, -1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0202e(getContext(), attributeSet);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f1000d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C0022x c0022x = this.f995A;
        return c0022x.f96b | c0022x.f95a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CharSequence getTitle() {
        k();
        return ((e1) this.f1001e).f2413a.getTitle();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h() {
        removeCallbacks(this.f1020y);
        removeCallbacks(this.f1021z);
        ViewPropertyAnimator viewPropertyAnimator = this.f1018w;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f992C);
        this.f997a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f1002f = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f1017v = new OverScroller(context);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(int i2) {
        k();
        if (i2 == 2) {
            ((e1) this.f1001e).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else if (i2 == 5) {
            ((e1) this.f1001e).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else {
            if (i2 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k() {
        InterfaceC0219m0 wrapper;
        if (this.f999c == null) {
            this.f999c = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.f1000d = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.action_bar);
            if (callbackFindViewById instanceof InterfaceC0219m0) {
                wrapper = (InterfaceC0219m0) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.f1001e = wrapper;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l(Menu menu, x xVar) {
        k();
        e1 e1Var = (e1) this.f1001e;
        C0214k c0214k = e1Var.f2424m;
        Toolbar toolbar = e1Var.f2413a;
        if (c0214k == null) {
            e1Var.f2424m = new C0214k(toolbar.getContext());
        }
        C0214k c0214k2 = e1Var.f2424m;
        c0214k2.f2473e = xVar;
        m mVar = (m) menu;
        if (mVar == null && toolbar.f1068a == null) {
            return;
        }
        toolbar.f();
        m mVar2 = toolbar.f1068a.f1023p;
        if (mVar2 == mVar) {
            return;
        }
        if (mVar2 != null) {
            mVar2.r(toolbar.f1059L);
            mVar2.r(toolbar.f1060M);
        }
        if (toolbar.f1060M == null) {
            toolbar.f1060M = new Z0(toolbar);
        }
        c0214k2.f2484q = true;
        if (mVar != null) {
            mVar.b(c0214k2, toolbar.f1076j);
            mVar.b(toolbar.f1060M, toolbar.f1076j);
        } else {
            c0214k2.f(toolbar.f1076j, null);
            toolbar.f1060M.f(toolbar.f1076j, null);
            c0214k2.c();
            toolbar.f1060M.c();
        }
        toolbar.f1068a.setPopupTheme(toolbar.f1077k);
        toolbar.f1068a.setPresenter(c0214k2);
        toolbar.f1059L = c0214k2;
        toolbar.v();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        k();
        r0 r0VarC = r0.c(windowInsets, this);
        q0 q0Var = r0VarC.f86a;
        boolean zG = g(this.f1000d, new Rect(q0Var.g().f2850a, q0Var.g().f2851b, q0Var.g().f2852c, q0Var.g().f2853d), false);
        WeakHashMap weakHashMap = V.f20a;
        Rect rect = this.f1008m;
        K.b(this, r0VarC, rect);
        r0 r0VarH = q0Var.h(rect.left, rect.top, rect.right, rect.bottom);
        this.f1012q = r0VarH;
        boolean z2 = true;
        if (!this.f1013r.equals(r0VarH)) {
            this.f1013r = this.f1012q;
            zG = true;
        }
        Rect rect2 = this.f1009n;
        if (rect2.equals(rect)) {
            z2 = zG;
        } else {
            rect2.set(rect);
        }
        if (z2) {
            requestLayout();
        }
        return q0Var.a().f86a.c().f86a.b().b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        i(getContext());
        WeakHashMap weakHashMap = V.f20a;
        I.c(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                C0202e c0202e = (C0202e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i7 = ((ViewGroup.MarginLayoutParams) c0202e).leftMargin + paddingLeft;
                int i8 = ((ViewGroup.MarginLayoutParams) c0202e).topMargin + paddingTop;
                childAt.layout(i7, i8, measuredWidth + i7, measuredHeight + i8);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ab  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i2, int i3) {
        int measuredHeight;
        k();
        measureChildWithMargins(this.f1000d, i2, 0, i3, 0);
        C0202e c0202e = (C0202e) this.f1000d.getLayoutParams();
        int iMax = Math.max(0, this.f1000d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0202e).leftMargin + ((ViewGroup.MarginLayoutParams) c0202e).rightMargin);
        int iMax2 = Math.max(0, this.f1000d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0202e).topMargin + ((ViewGroup.MarginLayoutParams) c0202e).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f1000d.getMeasuredState());
        WeakHashMap weakHashMap = V.f20a;
        boolean z2 = (getWindowSystemUiVisibility() & 256) != 0;
        if (z2) {
            measuredHeight = this.f997a;
            if (this.h && this.f1000d.getTabContainer() != null) {
                measuredHeight += this.f997a;
            }
        } else {
            measuredHeight = this.f1000d.getVisibility() != 8 ? this.f1000d.getMeasuredHeight() : 0;
        }
        Rect rect = this.f1008m;
        Rect rect2 = this.f1010o;
        rect2.set(rect);
        this.f1014s = this.f1012q;
        if (this.f1003g || z2) {
            c cVarA = c.a(this.f1014s.f86a.g().f2850a, this.f1014s.f86a.g().f2851b + measuredHeight, this.f1014s.f86a.g().f2852c, this.f1014s.f86a.g().f2853d);
            r0 r0Var = this.f1014s;
            int i4 = Build.VERSION.SDK_INT;
            j0 i0Var = i4 >= 30 ? new i0(r0Var) : i4 >= 29 ? new h0(r0Var) : new f0(r0Var);
            i0Var.d(cVarA);
            this.f1014s = i0Var.b();
        } else {
            K.b(this.f996B, f993D, this.f1011p);
            if (!r9.equals(f994E)) {
                rect2.top += measuredHeight;
                rect2.bottom = rect2.bottom;
                this.f1014s = this.f1014s.f86a.h(0, measuredHeight, 0, 0);
            }
        }
        g(this.f999c, rect2, true);
        if (!this.f1015t.equals(this.f1014s)) {
            r0 r0Var2 = this.f1014s;
            this.f1015t = r0Var2;
            ContentFrameLayout contentFrameLayout = this.f999c;
            WindowInsets windowInsetsB = r0Var2.b();
            if (windowInsetsB != null) {
                WindowInsets windowInsetsA = I.a(contentFrameLayout, windowInsetsB);
                if (!windowInsetsA.equals(windowInsetsB)) {
                    r0.c(windowInsetsA, contentFrameLayout);
                }
            }
        }
        measureChildWithMargins(this.f999c, i2, 0, i3, 0);
        C0202e c0202e2 = (C0202e) this.f999c.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f999c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0202e2).leftMargin + ((ViewGroup.MarginLayoutParams) c0202e2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f999c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0202e2).topMargin + ((ViewGroup.MarginLayoutParams) c0202e2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f999c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i2, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i3, iCombineMeasuredStates2 << 16));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f2, float f3, boolean z2) {
        if (!this.f1004i || !z2) {
            return false;
        }
        this.f1017v.fling(0, 0, 0, (int) f3, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.f1017v.getFinalY() > this.f1000d.getHeight()) {
            h();
            this.f1021z.run();
        } else {
            h();
            this.f1020y.run();
        }
        this.f1005j = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f2, float f3) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i2, int i3, int[] iArr) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i2, int i3, int i4, int i5) {
        int i6 = this.f1006k + i3;
        this.f1006k = i6;
        setActionBarHideOffset(i6);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i2) {
        O o2;
        k kVar;
        this.f995A.f95a = i2;
        this.f1006k = getActionBarHideOffset();
        h();
        InterfaceC0200d interfaceC0200d = this.f1016u;
        if (interfaceC0200d == null || (kVar = (o2 = (O) interfaceC0200d).f1792s) == null) {
            return;
        }
        kVar.a();
        o2.f1792s = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i2) {
        if ((i2 & 2) == 0 || this.f1000d.getVisibility() != 0) {
            return false;
        }
        return this.f1004i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.f1004i || this.f1005j) {
            return;
        }
        if (this.f1006k <= this.f1000d.getHeight()) {
            h();
            postDelayed(this.f1020y, 600L);
        } else {
            h();
            postDelayed(this.f1021z, 600L);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i2) {
        super.onWindowSystemUiVisibilityChanged(i2);
        k();
        int i3 = this.f1007l ^ i2;
        this.f1007l = i2;
        boolean z2 = (i2 & 4) == 0;
        boolean z3 = (i2 & 256) != 0;
        InterfaceC0200d interfaceC0200d = this.f1016u;
        if (interfaceC0200d != null) {
            ((O) interfaceC0200d).f1788o = !z3;
            if (z2 || !z3) {
                O o2 = (O) interfaceC0200d;
                if (o2.f1789p) {
                    o2.f1789p = false;
                    o2.s(true);
                }
            } else {
                O o3 = (O) interfaceC0200d;
                if (!o3.f1789p) {
                    o3.f1789p = true;
                    o3.s(true);
                }
            }
        }
        if ((i3 & 256) == 0 || this.f1016u == null) {
            return;
        }
        WeakHashMap weakHashMap = V.f20a;
        I.c(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i2) {
        super.onWindowVisibilityChanged(i2);
        this.f998b = i2;
        InterfaceC0200d interfaceC0200d = this.f1016u;
        if (interfaceC0200d != null) {
            ((O) interfaceC0200d).f1787n = i2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setActionBarHideOffset(int i2) {
        h();
        this.f1000d.setTranslationY(-Math.max(0, Math.min(i2, this.f1000d.getHeight())));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setActionBarVisibilityCallback(InterfaceC0200d interfaceC0200d) {
        this.f1016u = interfaceC0200d;
        if (getWindowToken() != null) {
            ((O) this.f1016u).f1787n = this.f998b;
            int i2 = this.f1007l;
            if (i2 != 0) {
                onWindowSystemUiVisibilityChanged(i2);
                WeakHashMap weakHashMap = V.f20a;
                I.c(this);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setHasNonEmbeddedTabs(boolean z2) {
        this.h = z2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setHideOnContentScrollEnabled(boolean z2) {
        if (z2 != this.f1004i) {
            this.f1004i = z2;
            if (z2) {
                return;
            }
            h();
            setActionBarHideOffset(0);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setIcon(int i2) {
        k();
        e1 e1Var = (e1) this.f1001e;
        e1Var.f2416d = i2 != 0 ? AbstractC0052a.n(e1Var.f2413a.getContext(), i2) : null;
        e1Var.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setLogo(int i2) {
        k();
        e1 e1Var = (e1) this.f1001e;
        e1Var.f2417e = i2 != 0 ? AbstractC0052a.n(e1Var.f2413a.getContext(), i2) : null;
        e1Var.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setOverlayMode(boolean z2) {
        this.f1003g = z2;
    }

    public void setShowingForActionMode(boolean z2) {
    }

    public void setUiOptions(int i2) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.InterfaceC0217l0
    public void setWindowCallback(Window.Callback callback) {
        k();
        ((e1) this.f1001e).f2422k = callback;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.InterfaceC0217l0
    public void setWindowTitle(CharSequence charSequence) {
        k();
        e1 e1Var = (e1) this.f1001e;
        if (e1Var.f2419g) {
            return;
        }
        e1Var.h = charSequence;
        if ((e1Var.f2414b & 8) != 0) {
            Toolbar toolbar = e1Var.f2413a;
            toolbar.setTitle(charSequence);
            if (e1Var.f2419g) {
                V.i(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C0202e(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        k();
        e1 e1Var = (e1) this.f1001e;
        e1Var.f2416d = drawable;
        e1Var.c();
    }

    @Override // A.InterfaceC0020v
    public final void e(int i2, int i3, int i4, int[] iArr) {
    }
}
