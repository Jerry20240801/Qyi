package androidx.appcompat.widget;

import A.V;
import A.c0;
import a.AbstractC0052a;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.qyi.app.R;
import f.AbstractC0113a;
import g.ViewOnClickListenerC0125c;
import i.AbstractC0162b;
import j.InterfaceC0182A;
import j.m;
import k.C0194a;
import k.C0206g;
import k.C0214k;
import k.m1;

/* loaded from: classes.dex */
public class ActionBarContextView extends ViewGroup {

    /* renamed from: a, reason: collision with root package name */
    public final C0194a f973a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f974b;

    /* renamed from: c, reason: collision with root package name */
    public ActionMenuView f975c;

    /* renamed from: d, reason: collision with root package name */
    public C0214k f976d;

    /* renamed from: e, reason: collision with root package name */
    public int f977e;

    /* renamed from: f, reason: collision with root package name */
    public c0 f978f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f979g;
    public boolean h;

    /* renamed from: i, reason: collision with root package name */
    public CharSequence f980i;

    /* renamed from: j, reason: collision with root package name */
    public CharSequence f981j;

    /* renamed from: k, reason: collision with root package name */
    public View f982k;

    /* renamed from: l, reason: collision with root package name */
    public View f983l;

    /* renamed from: m, reason: collision with root package name */
    public View f984m;

    /* renamed from: n, reason: collision with root package name */
    public LinearLayout f985n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f986o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f987p;

    /* renamed from: q, reason: collision with root package name */
    public final int f988q;

    /* renamed from: r, reason: collision with root package name */
    public final int f989r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f990s;

    /* renamed from: t, reason: collision with root package name */
    public final int f991t;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        int resourceId;
        super(context, attributeSet, R.attr.actionModeStyle);
        this.f973a = new C0194a(this);
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.f974b = context;
        } else {
            this.f974b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0113a.f1636d, R.attr.actionModeStyle, 0);
        setBackground((!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes.getDrawable(0) : AbstractC0052a.n(context, resourceId));
        this.f988q = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.f989r = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        this.f977e = typedArrayObtainStyledAttributes.getLayoutDimension(3, 0);
        this.f991t = typedArrayObtainStyledAttributes.getResourceId(2, R.layout.abc_action_mode_close_item_material);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int f(View view, int i2, int i3) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE), i3);
        return Math.max(0, i2 - view.getMeasuredWidth());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int g(View view, int i2, int i3, int i4, boolean z2) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i5 = ((i4 - measuredHeight) / 2) + i3;
        if (z2) {
            view.layout(i2 - measuredWidth, i5, i2, measuredHeight + i5);
        } else {
            view.layout(i2, i5, i2 + measuredWidth, measuredHeight + i5);
        }
        return z2 ? -measuredWidth : measuredWidth;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(AbstractC0162b abstractC0162b) {
        View view = this.f982k;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.f991t, (ViewGroup) this, false);
            this.f982k = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.f982k);
        }
        View viewFindViewById = this.f982k.findViewById(R.id.action_mode_close_button);
        this.f983l = viewFindViewById;
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC0125c(1, abstractC0162b));
        m mVarC = abstractC0162b.c();
        C0214k c0214k = this.f976d;
        if (c0214k != null) {
            c0214k.e();
            C0206g c0206g = c0214k.f2487t;
            if (c0206g != null && c0206g.b()) {
                c0206g.f2256j.dismiss();
            }
        }
        C0214k c0214k2 = new C0214k(getContext());
        this.f976d = c0214k2;
        c0214k2.f2479l = true;
        c0214k2.f2480m = true;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        mVarC.b(this.f976d, this.f974b);
        C0214k c0214k3 = this.f976d;
        InterfaceC0182A interfaceC0182A = c0214k3.h;
        if (interfaceC0182A == null) {
            InterfaceC0182A interfaceC0182A2 = (InterfaceC0182A) c0214k3.f2472d.inflate(c0214k3.f2474f, (ViewGroup) this, false);
            c0214k3.h = interfaceC0182A2;
            interfaceC0182A2.a(c0214k3.f2471c);
            c0214k3.c();
        }
        InterfaceC0182A interfaceC0182A3 = c0214k3.h;
        if (interfaceC0182A != interfaceC0182A3) {
            ((ActionMenuView) interfaceC0182A3).setPresenter(c0214k3);
        }
        ActionMenuView actionMenuView = (ActionMenuView) interfaceC0182A3;
        this.f975c = actionMenuView;
        actionMenuView.setBackground(null);
        addView(this.f975c, layoutParams);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        if (this.f985n == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f985n = linearLayout;
            this.f986o = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.f987p = (TextView) this.f985n.findViewById(R.id.action_bar_subtitle);
            int i2 = this.f988q;
            if (i2 != 0) {
                this.f986o.setTextAppearance(getContext(), i2);
            }
            int i3 = this.f989r;
            if (i3 != 0) {
                this.f987p.setTextAppearance(getContext(), i3);
            }
        }
        this.f986o.setText(this.f980i);
        this.f987p.setText(this.f981j);
        boolean z2 = !TextUtils.isEmpty(this.f980i);
        boolean z3 = !TextUtils.isEmpty(this.f981j);
        this.f987p.setVisibility(z3 ? 0 : 8);
        this.f985n.setVisibility((z2 || z3) ? 0 : 8);
        if (this.f985n.getParent() == null) {
            addView(this.f985n);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e() {
        removeAllViews();
        this.f984m = null;
        this.f975c = null;
        this.f976d = null;
        View view = this.f983l;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int getAnimatedVisibility() {
        return this.f978f != null ? this.f973a.f2393b : getVisibility();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int getContentHeight() {
        return this.f977e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CharSequence getSubtitle() {
        return this.f981j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CharSequence getTitle() {
        return this.f980i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: setVisibility(I)V */
    @Override // android.view.View
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void setVisibility(int i2) {
        if (i2 != getVisibility()) {
            c0 c0Var = this.f978f;
            if (c0Var != null) {
                c0Var.b();
            }
            super.setVisibility(i2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final c0 i(int i2, long j2) {
        c0 c0Var = this.f978f;
        if (c0Var != null) {
            c0Var.b();
        }
        C0194a c0194a = this.f973a;
        if (i2 != 0) {
            c0 c0VarA = V.a(this);
            c0VarA.a(0.0f);
            c0VarA.c(j2);
            c0194a.f2394c.f978f = c0VarA;
            c0194a.f2393b = i2;
            c0VarA.d(c0194a);
            return c0VarA;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        c0 c0VarA2 = V.a(this);
        c0VarA2.a(1.0f);
        c0VarA2.c(j2);
        c0194a.f2394c.f978f = c0VarA2;
        c0194a.f2393b = i2;
        c0VarA2.d(c0194a);
        return c0VarA2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, AbstractC0113a.f1633a, R.attr.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(13, 0));
        typedArrayObtainStyledAttributes.recycle();
        C0214k c0214k = this.f976d;
        if (c0214k != null) {
            Configuration configuration2 = c0214k.f2470b.getResources().getConfiguration();
            int i2 = configuration2.screenWidthDp;
            int i3 = configuration2.screenHeightDp;
            c0214k.f2483p = (configuration2.smallestScreenWidthDp > 600 || i2 > 600 || (i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960)) ? 5 : (i2 >= 500 || (i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640)) ? 4 : i2 >= 360 ? 3 : 2;
            m mVar = c0214k.f2471c;
            if (mVar != null) {
                mVar.p(true);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0214k c0214k = this.f976d;
        if (c0214k != null) {
            c0214k.e();
            C0206g c0206g = this.f976d.f2487t;
            if (c0206g == null || !c0206g.b()) {
                return;
            }
            c0206g.f2256j.dismiss();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.h = false;
        }
        if (!this.h) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.h = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.h = false;
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        boolean z3 = m1.f2497a;
        boolean z4 = getLayoutDirection() == 1;
        int paddingRight = z4 ? (i4 - i2) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i5 - i3) - getPaddingTop()) - getPaddingBottom();
        View view = this.f982k;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f982k.getLayoutParams();
            int i6 = z4 ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i7 = z4 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int i8 = z4 ? paddingRight - i6 : paddingRight + i6;
            int iG = g(this.f982k, i8, paddingTop, paddingTop2, z4) + i8;
            paddingRight = z4 ? iG - i7 : iG + i7;
        }
        LinearLayout linearLayout = this.f985n;
        if (linearLayout != null && this.f984m == null && linearLayout.getVisibility() != 8) {
            paddingRight += g(this.f985n, paddingRight, paddingTop, paddingTop2, z4);
        }
        View view2 = this.f984m;
        if (view2 != null) {
            g(view2, paddingRight, paddingTop, paddingTop2, z4);
        }
        int paddingLeft = z4 ? getPaddingLeft() : (i4 - i2) - getPaddingRight();
        ActionMenuView actionMenuView = this.f975c;
        if (actionMenuView != null) {
            g(actionMenuView, paddingLeft, paddingTop, paddingTop2, !z4);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        if (View.MeasureSpec.getMode(i2) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
        }
        if (View.MeasureSpec.getMode(i3) == 0) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
        }
        int size = View.MeasureSpec.getSize(i2);
        int size2 = this.f977e;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i3);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingBottom;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.f982k;
        if (view != null) {
            int iF = f(view, paddingLeft, iMakeMeasureSpec);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f982k.getLayoutParams();
            paddingLeft = iF - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f975c;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = f(this.f975c, paddingLeft, iMakeMeasureSpec);
        }
        LinearLayout linearLayout = this.f985n;
        if (linearLayout != null && this.f984m == null) {
            if (this.f990s) {
                this.f985n.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f985n.getMeasuredWidth();
                boolean z2 = measuredWidth <= paddingLeft;
                if (z2) {
                    paddingLeft -= measuredWidth;
                }
                this.f985n.setVisibility(z2 ? 0 : 8);
            } else {
                paddingLeft = f(linearLayout, paddingLeft, iMakeMeasureSpec);
            }
        }
        View view2 = this.f984m;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i4 = layoutParams.width;
            int i5 = i4 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i4 >= 0) {
                paddingLeft = Math.min(i4, paddingLeft);
            }
            int i6 = layoutParams.height;
            int i7 = i6 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i6 >= 0) {
                iMin = Math.min(i6, iMin);
            }
            this.f984m.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i5), View.MeasureSpec.makeMeasureSpec(iMin, i7));
        }
        if (this.f977e > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            int measuredHeight = getChildAt(i9).getMeasuredHeight() + paddingBottom;
            if (measuredHeight > i8) {
                i8 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i8);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f979g = false;
        }
        if (!this.f979g) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f979g = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f979g = false;
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setContentHeight(int i2) {
        this.f977e = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f984m;
        if (view2 != null) {
            removeView(view2);
        }
        this.f984m = view;
        if (view != null && (linearLayout = this.f985n) != null) {
            removeView(linearLayout);
            this.f985n = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setSubtitle(CharSequence charSequence) {
        this.f981j = charSequence;
        d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setTitle(CharSequence charSequence) {
        this.f980i = charSequence;
        d();
        V.i(this, charSequence);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setTitleOptional(boolean z2) {
        if (z2 != this.f990s) {
            requestLayout();
        }
        this.f990s = z2;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
