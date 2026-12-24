package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.qyi.app.R;
import f.AbstractC0113a;
import k.C0196b;
import k.Q0;

/* loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    public boolean f965a;

    /* renamed from: b, reason: collision with root package name */
    public View f966b;

    /* renamed from: c, reason: collision with root package name */
    public View f967c;

    /* renamed from: d, reason: collision with root package name */
    public Drawable f968d;

    /* renamed from: e, reason: collision with root package name */
    public Drawable f969e;

    /* renamed from: f, reason: collision with root package name */
    public Drawable f970f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f971g;
    public boolean h;

    /* renamed from: i, reason: collision with root package name */
    public final int f972i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new C0196b(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0113a.f1633a);
        boolean z2 = false;
        this.f968d = typedArrayObtainStyledAttributes.getDrawable(0);
        this.f969e = typedArrayObtainStyledAttributes.getDrawable(2);
        this.f972i = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == R.id.split_action_bar) {
            this.f971g = true;
            this.f970f = typedArrayObtainStyledAttributes.getDrawable(1);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f971g ? !(this.f968d != null || this.f969e != null) : this.f970f == null) {
            z2 = true;
        }
        setWillNotDraw(z2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f968d;
        if (drawable != null && drawable.isStateful()) {
            this.f968d.setState(getDrawableState());
        }
        Drawable drawable2 = this.f969e;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f969e.setState(getDrawableState());
        }
        Drawable drawable3 = this.f970f;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f970f.setState(getDrawableState());
    }

    public View getTabContainer() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f968d;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f969e;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f970f;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f966b = findViewById(R.id.action_bar);
        this.f967c = findViewById(R.id.action_context_bar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f965a || super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        super.onLayout(z2, i2, i3, i4, i5);
        boolean z3 = true;
        if (this.f971g) {
            Drawable drawable = this.f970f;
            if (drawable != null) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z3 = false;
            }
        } else {
            if (this.f968d == null) {
                z3 = false;
            } else if (this.f966b.getVisibility() == 0) {
                this.f968d.setBounds(this.f966b.getLeft(), this.f966b.getTop(), this.f966b.getRight(), this.f966b.getBottom());
            } else {
                View view = this.f967c;
                if (view == null || view.getVisibility() != 0) {
                    this.f968d.setBounds(0, 0, 0, 0);
                } else {
                    this.f968d.setBounds(this.f967c.getLeft(), this.f967c.getTop(), this.f967c.getRight(), this.f967c.getBottom());
                }
            }
            this.h = false;
        }
        if (z3) {
            invalidate();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        int i4;
        if (this.f966b == null && View.MeasureSpec.getMode(i3) == Integer.MIN_VALUE && (i4 = this.f972i) >= 0) {
            i3 = View.MeasureSpec.makeMeasureSpec(Math.min(i4, View.MeasureSpec.getSize(i3)), Integer.MIN_VALUE);
        }
        super.onMeasure(i2, i3);
        if (this.f966b == null) {
            return;
        }
        View.MeasureSpec.getMode(i3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f968d;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f968d);
        }
        this.f968d = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f966b;
            if (view != null) {
                this.f968d.setBounds(view.getLeft(), this.f966b.getTop(), this.f966b.getRight(), this.f966b.getBottom());
            }
        }
        boolean z2 = false;
        if (!this.f971g ? !(this.f968d != null || this.f969e != null) : this.f970f == null) {
            z2 = true;
        }
        setWillNotDraw(z2);
        invalidate();
        invalidateOutline();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f970f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f970f);
        }
        this.f970f = drawable;
        boolean z2 = this.f971g;
        boolean z3 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z2 && (drawable2 = this.f970f) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z2 ? !(this.f968d != null || this.f969e != null) : this.f970f == null) {
            z3 = true;
        }
        setWillNotDraw(z3);
        invalidate();
        invalidateOutline();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2 = this.f969e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f969e);
        }
        this.f969e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.h && this.f969e != null) {
                throw null;
            }
        }
        boolean z2 = false;
        if (!this.f971g ? !(this.f968d != null || this.f969e != null) : this.f970f == null) {
            z2 = true;
        }
        setWillNotDraw(z2);
        invalidate();
        invalidateOutline();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setTransitioning(boolean z2) {
        this.f965a = z2;
        setDescendantFocusability(z2 ? 393216 : 262144);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        boolean z2 = i2 == 0;
        Drawable drawable = this.f968d;
        if (drawable != null) {
            drawable.setVisible(z2, false);
        }
        Drawable drawable2 = this.f969e;
        if (drawable2 != null) {
            drawable2.setVisible(z2, false);
        }
        Drawable drawable3 = this.f970f;
        if (drawable3 != null) {
            drawable3.setVisible(z2, false);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.f968d;
        boolean z2 = this.f971g;
        return (drawable == drawable2 && !z2) || (drawable == this.f969e && this.h) || ((drawable == this.f970f && z2) || super.verifyDrawable(drawable));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i2) {
        if (i2 != 0) {
            return super.startActionModeForChild(view, callback, i2);
        }
        return null;
    }

    public void setTabContainer(Q0 q02) {
    }
}
