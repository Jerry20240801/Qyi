package k;

import a.AbstractC0052a;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import f.AbstractC0113a;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public abstract class G0 implements j.C {

    /* renamed from: A, reason: collision with root package name */
    public static final Method f2281A;

    /* renamed from: z, reason: collision with root package name */
    public static final Method f2282z;

    /* renamed from: a, reason: collision with root package name */
    public final Context f2283a;

    /* renamed from: b, reason: collision with root package name */
    public ListAdapter f2284b;

    /* renamed from: c, reason: collision with root package name */
    public C0232t0 f2285c;

    /* renamed from: f, reason: collision with root package name */
    public int f2288f;

    /* renamed from: g, reason: collision with root package name */
    public int f2289g;

    /* renamed from: i, reason: collision with root package name */
    public boolean f2290i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f2291j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f2292k;

    /* renamed from: n, reason: collision with root package name */
    public D0 f2295n;

    /* renamed from: o, reason: collision with root package name */
    public View f2296o;

    /* renamed from: p, reason: collision with root package name */
    public AdapterView.OnItemClickListener f2297p;

    /* renamed from: u, reason: collision with root package name */
    public final Handler f2302u;

    /* renamed from: w, reason: collision with root package name */
    public Rect f2304w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f2305x;

    /* renamed from: y, reason: collision with root package name */
    public final C0192C f2306y;

    /* renamed from: d, reason: collision with root package name */
    public final int f2286d = -2;

    /* renamed from: e, reason: collision with root package name */
    public int f2287e = -2;
    public final int h = 1002;

    /* renamed from: l, reason: collision with root package name */
    public int f2293l = 0;

    /* renamed from: m, reason: collision with root package name */
    public final int f2294m = Integer.MAX_VALUE;

    /* renamed from: q, reason: collision with root package name */
    public final C0 f2298q = new C0(this, 1);

    /* renamed from: r, reason: collision with root package name */
    public final F0 f2299r = new F0(this);

    /* renamed from: s, reason: collision with root package name */
    public final E0 f2300s = new E0(this);

    /* renamed from: t, reason: collision with root package name */
    public final C0 f2301t = new C0(this, 0);

    /* renamed from: v, reason: collision with root package name */
    public final Rect f2303v = new Rect();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                f2282z = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                f2281A = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public G0(Context context, AttributeSet attributeSet, int i2, int i3) {
        int resourceId;
        this.f2283a = context;
        this.f2302u = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0113a.f1646o, i2, i3);
        this.f2288f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f2289g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f2290i = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        C0192C c0192c = new C0192C(context, attributeSet, i2, i3);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC0113a.f1650s, i2, i3);
        if (typedArrayObtainStyledAttributes2.hasValue(2)) {
            F.n.c(c0192c, typedArrayObtainStyledAttributes2.getBoolean(2, false));
        }
        c0192c.setBackgroundDrawable((!typedArrayObtainStyledAttributes2.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes2.getDrawable(0) : AbstractC0052a.n(context, resourceId));
        typedArrayObtainStyledAttributes2.recycle();
        this.f2306y = c0192c;
        c0192c.setInputMethodMode(1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.C
    public final boolean b() {
        return this.f2306y.isShowing();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(int i2) {
        this.f2288f = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int d() {
        return this.f2288f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.C
    public final void dismiss() {
        C0192C c0192c = this.f2306y;
        c0192c.dismiss();
        c0192c.setContentView(null);
        this.f2285c = null;
        this.f2302u.removeCallbacks(this.f2298q);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.C
    public final C0232t0 e() {
        return this.f2285c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.C
    public final void i() {
        int i2;
        int paddingBottom;
        C0232t0 c0232t0;
        C0232t0 c0232t02 = this.f2285c;
        C0192C c0192c = this.f2306y;
        Context context = this.f2283a;
        if (c0232t02 == null) {
            C0232t0 c0232t0Q = q(context, !this.f2305x);
            this.f2285c = c0232t0Q;
            c0232t0Q.setAdapter(this.f2284b);
            this.f2285c.setOnItemClickListener(this.f2297p);
            this.f2285c.setFocusable(true);
            this.f2285c.setFocusableInTouchMode(true);
            this.f2285c.setOnItemSelectedListener(new C0244z0(this));
            this.f2285c.setOnScrollListener(this.f2300s);
            c0192c.setContentView(this.f2285c);
        }
        Drawable background = c0192c.getBackground();
        Rect rect = this.f2303v;
        if (background != null) {
            background.getPadding(rect);
            int i3 = rect.top;
            i2 = rect.bottom + i3;
            if (!this.f2290i) {
                this.f2289g = -i3;
            }
        } else {
            rect.setEmpty();
            i2 = 0;
        }
        int iA = A0.a(c0192c, this.f2296o, this.f2289g, c0192c.getInputMethodMode() == 2);
        int i4 = this.f2286d;
        if (i4 == -1) {
            paddingBottom = iA + i2;
        } else {
            int i5 = this.f2287e;
            int iA2 = this.f2285c.a(i5 != -2 ? i5 != -1 ? View.MeasureSpec.makeMeasureSpec(i5, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE), iA);
            paddingBottom = iA2 + (iA2 > 0 ? this.f2285c.getPaddingBottom() + this.f2285c.getPaddingTop() + i2 : 0);
        }
        boolean z2 = this.f2306y.getInputMethodMode() == 2;
        F.n.d(c0192c, this.h);
        if (c0192c.isShowing()) {
            if (this.f2296o.isAttachedToWindow()) {
                int width = this.f2287e;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.f2296o.getWidth();
                }
                if (i4 == -1) {
                    i4 = z2 ? paddingBottom : -1;
                    if (z2) {
                        c0192c.setWidth(this.f2287e == -1 ? -1 : 0);
                        c0192c.setHeight(0);
                    } else {
                        c0192c.setWidth(this.f2287e == -1 ? -1 : 0);
                        c0192c.setHeight(-1);
                    }
                } else if (i4 == -2) {
                    i4 = paddingBottom;
                }
                c0192c.setOutsideTouchable(true);
                View view = this.f2296o;
                int i6 = this.f2288f;
                int i7 = this.f2289g;
                if (width < 0) {
                    width = -1;
                }
                c0192c.update(view, i6, i7, width, i4 < 0 ? -1 : i4);
                return;
            }
            return;
        }
        int width2 = this.f2287e;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.f2296o.getWidth();
        }
        if (i4 == -1) {
            i4 = -1;
        } else if (i4 == -2) {
            i4 = paddingBottom;
        }
        c0192c.setWidth(width2);
        c0192c.setHeight(i4);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f2282z;
            if (method != null) {
                try {
                    method.invoke(c0192c, Boolean.TRUE);
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            B0.b(c0192c, true);
        }
        c0192c.setOutsideTouchable(true);
        c0192c.setTouchInterceptor(this.f2299r);
        if (this.f2292k) {
            F.n.c(c0192c, this.f2291j);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = f2281A;
            if (method2 != null) {
                try {
                    method2.invoke(c0192c, this.f2304w);
                } catch (Exception e2) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e2);
                }
            }
        } else {
            B0.a(c0192c, this.f2304w);
        }
        c0192c.showAsDropDown(this.f2296o, this.f2288f, this.f2289g, this.f2293l);
        this.f2285c.setSelection(-1);
        if ((!this.f2305x || this.f2285c.isInTouchMode()) && (c0232t0 = this.f2285c) != null) {
            c0232t0.setListSelectionHidden(true);
            c0232t0.requestLayout();
        }
        if (this.f2305x) {
            return;
        }
        this.f2302u.post(this.f2301t);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int j() {
        if (this.f2290i) {
            return this.f2289g;
        }
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l(Drawable drawable) {
        this.f2306y.setBackgroundDrawable(drawable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m(int i2) {
        this.f2289g = i2;
        this.f2290i = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Drawable n() {
        return this.f2306y.getBackground();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void o(ListAdapter listAdapter) {
        D0 d02 = this.f2295n;
        if (d02 == null) {
            this.f2295n = new D0(this);
        } else {
            ListAdapter listAdapter2 = this.f2284b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(d02);
            }
        }
        this.f2284b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f2295n);
        }
        C0232t0 c0232t0 = this.f2285c;
        if (c0232t0 != null) {
            c0232t0.setAdapter(this.f2284b);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0232t0 q(Context context, boolean z2) {
        return new C0232t0(context, z2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void r(int i2) {
        Drawable background = this.f2306y.getBackground();
        if (background == null) {
            this.f2287e = i2;
            return;
        }
        Rect rect = this.f2303v;
        background.getPadding(rect);
        this.f2287e = rect.left + rect.right + i2;
    }
}
