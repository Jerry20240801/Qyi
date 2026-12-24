package k;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import android.widget.SpinnerAdapter;
import com.qyi.app.R;
import j.ViewTreeObserverOnGlobalLayoutListenerC0186d;

/* loaded from: classes.dex */
public final class P extends G0 implements S {

    /* renamed from: B, reason: collision with root package name */
    public CharSequence f2337B;

    /* renamed from: C, reason: collision with root package name */
    public ListAdapter f2338C;

    /* renamed from: D, reason: collision with root package name */
    public final Rect f2339D;

    /* renamed from: E, reason: collision with root package name */
    public int f2340E;

    /* renamed from: F, reason: collision with root package name */
    public final /* synthetic */ T f2341F;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(T t2, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle, 0);
        this.f2341F = t2;
        this.f2339D = new Rect();
        this.f2296o = t2;
        this.f2305x = true;
        this.f2306y.setFocusable(true);
        this.f2297p = new N(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.S
    public final CharSequence a() {
        return this.f2337B;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.S
    public final void g(int i2, int i3) {
        ViewTreeObserver viewTreeObserver;
        C0192C c0192c = this.f2306y;
        boolean zIsShowing = c0192c.isShowing();
        s();
        this.f2306y.setInputMethodMode(2);
        i();
        C0232t0 c0232t0 = this.f2285c;
        c0232t0.setChoiceMode(1);
        c0232t0.setTextDirection(i2);
        c0232t0.setTextAlignment(i3);
        T t2 = this.f2341F;
        int selectedItemPosition = t2.getSelectedItemPosition();
        C0232t0 c0232t02 = this.f2285c;
        if (c0192c.isShowing() && c0232t02 != null) {
            c0232t02.setListSelectionHidden(false);
            c0232t02.setSelection(selectedItemPosition);
            if (c0232t02.getChoiceMode() != 0) {
                c0232t02.setItemChecked(selectedItemPosition, true);
            }
        }
        if (zIsShowing || (viewTreeObserver = t2.getViewTreeObserver()) == null) {
            return;
        }
        ViewTreeObserverOnGlobalLayoutListenerC0186d viewTreeObserverOnGlobalLayoutListenerC0186d = new ViewTreeObserverOnGlobalLayoutListenerC0186d(3, this);
        viewTreeObserver.addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC0186d);
        this.f2306y.setOnDismissListener(new O(this, viewTreeObserverOnGlobalLayoutListenerC0186d));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.S
    public final void h(CharSequence charSequence) {
        this.f2337B = charSequence;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.G0, k.S
    public final void o(ListAdapter listAdapter) {
        super.o(listAdapter);
        this.f2338C = listAdapter;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.S
    public final void p(int i2) {
        this.f2340E = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void s() {
        int i2;
        C0192C c0192c = this.f2306y;
        Drawable background = c0192c.getBackground();
        T t2 = this.f2341F;
        if (background != null) {
            background.getPadding(t2.h);
            boolean z2 = m1.f2497a;
            int layoutDirection = t2.getLayoutDirection();
            Rect rect = t2.h;
            i2 = layoutDirection == 1 ? rect.right : -rect.left;
        } else {
            Rect rect2 = t2.h;
            rect2.right = 0;
            rect2.left = 0;
            i2 = 0;
        }
        int paddingLeft = t2.getPaddingLeft();
        int paddingRight = t2.getPaddingRight();
        int width = t2.getWidth();
        int i3 = t2.f2364g;
        if (i3 == -2) {
            int iA = t2.a((SpinnerAdapter) this.f2338C, c0192c.getBackground());
            int i4 = t2.getContext().getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = t2.h;
            int i5 = (i4 - rect3.left) - rect3.right;
            if (iA > i5) {
                iA = i5;
            }
            r(Math.max(iA, (width - paddingLeft) - paddingRight));
        } else if (i3 == -1) {
            r((width - paddingLeft) - paddingRight);
        } else {
            r(i3);
        }
        boolean z3 = m1.f2497a;
        this.f2288f = t2.getLayoutDirection() == 1 ? (((width - paddingRight) - this.f2287e) - this.f2340E) + i2 : paddingLeft + this.f2340E + i2;
    }
}
