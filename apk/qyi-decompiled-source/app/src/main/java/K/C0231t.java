package k;

import a.AbstractC0052a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckedTextView;
import android.widget.CompoundButton;
import android.widget.TextView;
import f.AbstractC0113a;
import u.AbstractC0310a;

/* renamed from: k.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0231t {

    /* renamed from: a, reason: collision with root package name */
    public ColorStateList f2530a = null;

    /* renamed from: b, reason: collision with root package name */
    public PorterDuff.Mode f2531b = null;

    /* renamed from: c, reason: collision with root package name */
    public boolean f2532c = false;

    /* renamed from: d, reason: collision with root package name */
    public boolean f2533d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f2534e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f2535f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [k.E.<init>(android.content.Context, android.util.AttributeSet):void, k.r.<init>(android.content.Context, android.util.AttributeSet):void, k.s.<init>(android.content.Context, android.util.AttributeSet):void] */
    public /* synthetic */ C0231t(TextView textView) {
        this.f2535f = textView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void a() {
        CompoundButton compoundButton = (CompoundButton) this.f2535f;
        Drawable drawableA = F.d.a(compoundButton);
        if (drawableA != null) {
            if (this.f2532c || this.f2533d) {
                Drawable drawableMutate = drawableA.mutate();
                if (this.f2532c) {
                    AbstractC0310a.h(drawableMutate, this.f2530a);
                }
                if (this.f2533d) {
                    AbstractC0310a.i(drawableMutate, this.f2531b);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(drawableMutate);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void b() {
        CheckedTextView checkedTextView = (CheckedTextView) this.f2535f;
        Drawable checkMarkDrawable = checkedTextView.getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.f2532c || this.f2533d) {
                Drawable drawableMutate = checkMarkDrawable.mutate();
                if (this.f2532c) {
                    AbstractC0310a.h(drawableMutate, this.f2530a);
                }
                if (this.f2533d) {
                    AbstractC0310a.i(drawableMutate, this.f2531b);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(checkedTextView.getDrawableState());
                }
                checkedTextView.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void c(AttributeSet attributeSet, int i2) {
        int resourceId;
        int resourceId2;
        CompoundButton compoundButton = (CompoundButton) this.f2535f;
        Context context = compoundButton.getContext();
        int[] iArr = AbstractC0113a.f1644m;
        E.h hVarN = E.h.n(context, attributeSet, iArr, i2, 0);
        TypedArray typedArray = (TypedArray) hVarN.f128d;
        A.V.g(compoundButton, compoundButton.getContext(), iArr, attributeSet, (TypedArray) hVarN.f128d, i2);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(AbstractC0052a.n(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(AbstractC0052a.n(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                F.c.c(compoundButton, hVarN.i(2));
            }
            if (typedArray.hasValue(3)) {
                F.c.d(compoundButton, AbstractC0221n0.b(typedArray.getInt(3, -1), null));
            }
        } finally {
            hVarN.q();
        }
    }
}
