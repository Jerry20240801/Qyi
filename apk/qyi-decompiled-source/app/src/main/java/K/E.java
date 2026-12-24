package k;

import a.AbstractC0052a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import com.qyi.app.R;

/* loaded from: classes.dex */
public final class E extends RadioButton {

    /* renamed from: a, reason: collision with root package name */
    public final C0231t f2274a;

    /* renamed from: b, reason: collision with root package name */
    public final C0224p f2275b;

    /* renamed from: c, reason: collision with root package name */
    public final Z f2276c;

    /* renamed from: d, reason: collision with root package name */
    public C0241y f2277d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet, R.attr.radioButtonStyle);
        T0.a(context);
        S0.a(this, getContext());
        C0231t c0231t = new C0231t(this);
        this.f2274a = c0231t;
        c0231t.c(attributeSet, R.attr.radioButtonStyle);
        C0224p c0224p = new C0224p(this);
        this.f2275b = c0224p;
        c0224p.d(attributeSet, R.attr.radioButtonStyle);
        Z z2 = new Z(this);
        this.f2276c = z2;
        z2.f(attributeSet, R.attr.radioButtonStyle);
        getEmojiTextViewHelper().a(attributeSet, R.attr.radioButtonStyle);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private C0241y getEmojiTextViewHelper() {
        if (this.f2277d == null) {
            this.f2277d = new C0241y(this);
        }
        return this.f2277d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0224p c0224p = this.f2275b;
        if (c0224p != null) {
            c0224p.a();
        }
        Z z2 = this.f2276c;
        if (z2 != null) {
            z2.b();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ColorStateList getSupportBackgroundTintList() {
        C0224p c0224p = this.f2275b;
        if (c0224p != null) {
            return c0224p.b();
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0224p c0224p = this.f2275b;
        if (c0224p != null) {
            return c0224p.c();
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ColorStateList getSupportButtonTintList() {
        C0231t c0231t = this.f2274a;
        if (c0231t != null) {
            return c0231t.f2530a;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public PorterDuff.Mode getSupportButtonTintMode() {
        C0231t c0231t = this.f2274a;
        if (c0231t != null) {
            return c0231t.f2531b;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f2276c.d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f2276c.e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.TextView
    public void setAllCaps(boolean z2) {
        super.setAllCaps(z2);
        getEmojiTextViewHelper().b(z2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0224p c0224p = this.f2275b;
        if (c0224p != null) {
            c0224p.e();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        C0224p c0224p = this.f2275b;
        if (c0224p != null) {
            c0224p.f(i2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C0231t c0231t = this.f2274a;
        if (c0231t != null) {
            if (c0231t.f2534e) {
                c0231t.f2534e = false;
            } else {
                c0231t.f2534e = true;
                c0231t.a();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        Z z2 = this.f2276c;
        if (z2 != null) {
            z2.b();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        Z z2 = this.f2276c;
        if (z2 != null) {
            z2.b();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setEmojiCompatEnabled(boolean z2) {
        getEmojiTextViewHelper().c(z2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((AbstractC0052a) getEmojiTextViewHelper().f2574b.f35b).p(inputFilterArr));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0224p c0224p = this.f2275b;
        if (c0224p != null) {
            c0224p.h(colorStateList);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0224p c0224p = this.f2275b;
        if (c0224p != null) {
            c0224p.i(mode);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        C0231t c0231t = this.f2274a;
        if (c0231t != null) {
            c0231t.f2530a = colorStateList;
            c0231t.f2532c = true;
            c0231t.a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        C0231t c0231t = this.f2274a;
        if (c0231t != null) {
            c0231t.f2531b = mode;
            c0231t.f2533d = true;
            c0231t.a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        Z z2 = this.f2276c;
        z2.l(colorStateList);
        z2.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        Z z2 = this.f2276c;
        z2.m(mode);
        z2.b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i2) {
        setButtonDrawable(AbstractC0052a.n(getContext(), i2));
    }
}
