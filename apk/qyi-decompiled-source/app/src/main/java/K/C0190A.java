package k;

import a.AbstractC0052a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* renamed from: k.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0190A extends ImageView {

    /* renamed from: a, reason: collision with root package name */
    public final C0224p f2260a;

    /* renamed from: b, reason: collision with root package name */
    public final N.l f2261b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f2262c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0190A(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        T0.a(context);
        this.f2262c = false;
        S0.a(this, getContext());
        C0224p c0224p = new C0224p(this);
        this.f2260a = c0224p;
        c0224p.d(attributeSet, i2);
        N.l lVar = new N.l(this);
        this.f2261b = lVar;
        lVar.c(attributeSet, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0224p c0224p = this.f2260a;
        if (c0224p != null) {
            c0224p.a();
        }
        N.l lVar = this.f2261b;
        if (lVar != null) {
            lVar.a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ColorStateList getSupportBackgroundTintList() {
        C0224p c0224p = this.f2260a;
        if (c0224p != null) {
            return c0224p.b();
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0224p c0224p = this.f2260a;
        if (c0224p != null) {
            return c0224p.c();
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ColorStateList getSupportImageTintList() {
        U0 u02;
        N.l lVar = this.f2261b;
        if (lVar == null || (u02 = (U0) lVar.f549c) == null) {
            return null;
        }
        return u02.f2366a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public PorterDuff.Mode getSupportImageTintMode() {
        U0 u02;
        N.l lVar = this.f2261b;
        if (lVar == null || (u02 = (U0) lVar.f549c) == null) {
            return null;
        }
        return u02.f2367b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return ((((ImageView) this.f2261b.f548b).getBackground() instanceof RippleDrawable) ^ true) && super.hasOverlappingRendering();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0224p c0224p = this.f2260a;
        if (c0224p != null) {
            c0224p.e();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        C0224p c0224p = this.f2260a;
        if (c0224p != null) {
            c0224p.f(i2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        N.l lVar = this.f2261b;
        if (lVar != null) {
            lVar.a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        N.l lVar = this.f2261b;
        if (lVar != null && drawable != null && !this.f2262c) {
            lVar.f547a = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (lVar != null) {
            lVar.a();
            if (this.f2262c) {
                return;
            }
            ImageView imageView = (ImageView) lVar.f548b;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(lVar.f547a);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.ImageView
    public void setImageLevel(int i2) {
        super.setImageLevel(i2);
        this.f2262c = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.ImageView
    public void setImageResource(int i2) {
        N.l lVar = this.f2261b;
        if (lVar != null) {
            ImageView imageView = (ImageView) lVar.f548b;
            if (i2 != 0) {
                Drawable drawableN = AbstractC0052a.n(imageView.getContext(), i2);
                if (drawableN != null) {
                    AbstractC0221n0.a(drawableN);
                }
                imageView.setImageDrawable(drawableN);
            } else {
                imageView.setImageDrawable(null);
            }
            lVar.a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        N.l lVar = this.f2261b;
        if (lVar != null) {
            lVar.a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0224p c0224p = this.f2260a;
        if (c0224p != null) {
            c0224p.h(colorStateList);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0224p c0224p = this.f2260a;
        if (c0224p != null) {
            c0224p.i(mode);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setSupportImageTintList(ColorStateList colorStateList) {
        N.l lVar = this.f2261b;
        if (lVar != null) {
            if (((U0) lVar.f549c) == null) {
                lVar.f549c = new U0();
            }
            U0 u02 = (U0) lVar.f549c;
            u02.f2366a = colorStateList;
            u02.f2369d = true;
            lVar.a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        N.l lVar = this.f2261b;
        if (lVar != null) {
            if (((U0) lVar.f549c) == null) {
                lVar.f549c = new U0();
            }
            U0 u02 = (U0) lVar.f549c;
            u02.f2367b = mode;
            u02.f2368c = true;
            lVar.a();
        }
    }
}
