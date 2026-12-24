package k;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import f.AbstractC0113a;
import java.util.WeakHashMap;

/* renamed from: k.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0224p {

    /* renamed from: a, reason: collision with root package name */
    public final View f2506a;

    /* renamed from: d, reason: collision with root package name */
    public U0 f2509d;

    /* renamed from: e, reason: collision with root package name */
    public U0 f2510e;

    /* renamed from: f, reason: collision with root package name */
    public U0 f2511f;

    /* renamed from: c, reason: collision with root package name */
    public int f2508c = -1;

    /* renamed from: b, reason: collision with root package name */
    public final C0235v f2507b = C0235v.a();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0224p(View view) {
        this.f2506a = view;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        View view = this.f2506a;
        Drawable background = view.getBackground();
        if (background != null) {
            if (this.f2509d != null) {
                if (this.f2511f == null) {
                    this.f2511f = new U0();
                }
                U0 u02 = this.f2511f;
                u02.f2366a = null;
                u02.f2369d = false;
                u02.f2367b = null;
                u02.f2368c = false;
                WeakHashMap weakHashMap = A.V.f20a;
                ColorStateList colorStateListG = A.K.g(view);
                if (colorStateListG != null) {
                    u02.f2369d = true;
                    u02.f2366a = colorStateListG;
                }
                PorterDuff.Mode modeH = A.K.h(view);
                if (modeH != null) {
                    u02.f2368c = true;
                    u02.f2367b = modeH;
                }
                if (u02.f2369d || u02.f2368c) {
                    C0235v.d(background, u02, view.getDrawableState());
                    return;
                }
            }
            U0 u03 = this.f2510e;
            if (u03 != null) {
                C0235v.d(background, u03, view.getDrawableState());
                return;
            }
            U0 u04 = this.f2509d;
            if (u04 != null) {
                C0235v.d(background, u04, view.getDrawableState());
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ColorStateList b() {
        U0 u02 = this.f2510e;
        if (u02 != null) {
            return u02.f2366a;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final PorterDuff.Mode c() {
        U0 u02 = this.f2510e;
        if (u02 != null) {
            return u02.f2367b;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(AttributeSet attributeSet, int i2) {
        ColorStateList colorStateListH;
        View view = this.f2506a;
        Context context = view.getContext();
        int[] iArr = AbstractC0113a.f1656y;
        E.h hVarN = E.h.n(context, attributeSet, iArr, i2, 0);
        TypedArray typedArray = (TypedArray) hVarN.f128d;
        View view2 = this.f2506a;
        A.V.g(view2, view2.getContext(), iArr, attributeSet, (TypedArray) hVarN.f128d, i2);
        try {
            if (typedArray.hasValue(0)) {
                this.f2508c = typedArray.getResourceId(0, -1);
                C0235v c0235v = this.f2507b;
                Context context2 = view.getContext();
                int i3 = this.f2508c;
                synchronized (c0235v) {
                    colorStateListH = c0235v.f2555a.h(context2, i3);
                }
                if (colorStateListH != null) {
                    g(colorStateListH);
                }
            }
            if (typedArray.hasValue(1)) {
                A.K.q(view, hVarN.i(1));
            }
            if (typedArray.hasValue(2)) {
                A.K.r(view, AbstractC0221n0.b(typedArray.getInt(2, -1), null));
            }
        } finally {
            hVarN.q();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e() {
        this.f2508c = -1;
        g(null);
        a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(int i2) {
        ColorStateList colorStateListH;
        this.f2508c = i2;
        C0235v c0235v = this.f2507b;
        if (c0235v != null) {
            Context context = this.f2506a.getContext();
            synchronized (c0235v) {
                colorStateListH = c0235v.f2555a.h(context, i2);
            }
        } else {
            colorStateListH = null;
        }
        g(colorStateListH);
        a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f2509d == null) {
                this.f2509d = new U0();
            }
            U0 u02 = this.f2509d;
            u02.f2366a = colorStateList;
            u02.f2369d = true;
        } else {
            this.f2509d = null;
        }
        a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(ColorStateList colorStateList) {
        if (this.f2510e == null) {
            this.f2510e = new U0();
        }
        U0 u02 = this.f2510e;
        u02.f2366a = colorStateList;
        u02.f2369d = true;
        a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(PorterDuff.Mode mode) {
        if (this.f2510e == null) {
            this.f2510e = new U0();
        }
        U0 u02 = this.f2510e;
        u02.f2367b = mode;
        u02.f2368c = true;
        a();
    }
}
