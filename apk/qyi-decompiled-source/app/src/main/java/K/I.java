package k;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.qyi.app.R;
import f.AbstractC0113a;
import u.AbstractC0310a;
import u.AbstractC0311b;

/* loaded from: classes.dex */
public final class I extends C0193D {

    /* renamed from: e, reason: collision with root package name */
    public final SeekBar f2308e;

    /* renamed from: f, reason: collision with root package name */
    public Drawable f2309f;

    /* renamed from: g, reason: collision with root package name */
    public ColorStateList f2310g;
    public PorterDuff.Mode h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f2311i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f2312j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public I(SeekBar seekBar) {
        super(seekBar);
        this.f2310g = null;
        this.h = null;
        this.f2311i = false;
        this.f2312j = false;
        this.f2308e = seekBar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.C0193D
    public final void b(AttributeSet attributeSet, int i2) {
        super.b(attributeSet, R.attr.seekBarStyle);
        SeekBar seekBar = this.f2308e;
        Context context = seekBar.getContext();
        int[] iArr = AbstractC0113a.f1639g;
        E.h hVarN = E.h.n(context, attributeSet, iArr, R.attr.seekBarStyle, 0);
        A.V.g(seekBar, seekBar.getContext(), iArr, attributeSet, (TypedArray) hVarN.f128d, R.attr.seekBarStyle);
        Drawable drawableK = hVarN.k(0);
        if (drawableK != null) {
            seekBar.setThumb(drawableK);
        }
        Drawable drawableJ = hVarN.j(1);
        Drawable drawable = this.f2309f;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.f2309f = drawableJ;
        if (drawableJ != null) {
            drawableJ.setCallback(seekBar);
            AbstractC0311b.b(drawableJ, seekBar.getLayoutDirection());
            if (drawableJ.isStateful()) {
                drawableJ.setState(seekBar.getDrawableState());
            }
            f();
        }
        seekBar.invalidate();
        TypedArray typedArray = (TypedArray) hVarN.f128d;
        if (typedArray.hasValue(3)) {
            this.h = AbstractC0221n0.b(typedArray.getInt(3, -1), this.h);
            this.f2312j = true;
        }
        if (typedArray.hasValue(2)) {
            this.f2310g = hVarN.i(2);
            this.f2311i = true;
        }
        hVarN.q();
        f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f() {
        Drawable drawable = this.f2309f;
        if (drawable != null) {
            if (this.f2311i || this.f2312j) {
                Drawable drawableMutate = drawable.mutate();
                this.f2309f = drawableMutate;
                if (this.f2311i) {
                    AbstractC0310a.h(drawableMutate, this.f2310g);
                }
                if (this.f2312j) {
                    AbstractC0310a.i(this.f2309f, this.h);
                }
                if (this.f2309f.isStateful()) {
                    this.f2309f.setState(this.f2308e.getDrawableState());
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(Canvas canvas) {
        if (this.f2309f != null) {
            int max = this.f2308e.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f2309f.getIntrinsicWidth();
                int intrinsicHeight = this.f2309f.getIntrinsicHeight();
                int i2 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i3 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f2309f.setBounds(-i2, -i3, i2, i3);
                float width = ((r0.getWidth() - r0.getPaddingLeft()) - r0.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(r0.getPaddingLeft(), r0.getHeight() / 2);
                for (int i4 = 0; i4 <= max; i4++) {
                    this.f2309f.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }
}
