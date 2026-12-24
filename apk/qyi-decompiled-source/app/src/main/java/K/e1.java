package k;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;
import com.qyi.app.R;
import f.AbstractC0113a;

/* loaded from: classes.dex */
public final class e1 implements InterfaceC0219m0 {

    /* renamed from: a, reason: collision with root package name */
    public final Toolbar f2413a;

    /* renamed from: b, reason: collision with root package name */
    public int f2414b;

    /* renamed from: c, reason: collision with root package name */
    public final View f2415c;

    /* renamed from: d, reason: collision with root package name */
    public Drawable f2416d;

    /* renamed from: e, reason: collision with root package name */
    public Drawable f2417e;

    /* renamed from: f, reason: collision with root package name */
    public final Drawable f2418f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f2419g;
    public CharSequence h;

    /* renamed from: i, reason: collision with root package name */
    public final CharSequence f2420i;

    /* renamed from: j, reason: collision with root package name */
    public final CharSequence f2421j;

    /* renamed from: k, reason: collision with root package name */
    public Window.Callback f2422k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f2423l;

    /* renamed from: m, reason: collision with root package name */
    public C0214k f2424m;

    /* renamed from: n, reason: collision with root package name */
    public final int f2425n;

    /* renamed from: o, reason: collision with root package name */
    public final Drawable f2426o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public e1(Toolbar toolbar, boolean z2) {
        Drawable drawable;
        this.f2425n = 0;
        this.f2413a = toolbar;
        this.h = toolbar.getTitle();
        this.f2420i = toolbar.getSubtitle();
        this.f2419g = this.h != null;
        this.f2418f = toolbar.getNavigationIcon();
        E.h hVarN = E.h.n(toolbar.getContext(), null, AbstractC0113a.f1633a, R.attr.actionBarStyle, 0);
        int i2 = 15;
        this.f2426o = hVarN.j(15);
        if (z2) {
            TypedArray typedArray = (TypedArray) hVarN.f128d;
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                this.f2419g = true;
                this.h = text;
                if ((this.f2414b & 8) != 0) {
                    Toolbar toolbar2 = this.f2413a;
                    toolbar2.setTitle(text);
                    if (this.f2419g) {
                        A.V.i(toolbar2.getRootView(), text);
                    }
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                this.f2420i = text2;
                if ((this.f2414b & 8) != 0) {
                    toolbar.setSubtitle(text2);
                }
            }
            Drawable drawableJ = hVarN.j(20);
            if (drawableJ != null) {
                this.f2417e = drawableJ;
                c();
            }
            Drawable drawableJ2 = hVarN.j(17);
            if (drawableJ2 != null) {
                this.f2416d = drawableJ2;
                c();
            }
            if (this.f2418f == null && (drawable = this.f2426o) != null) {
                this.f2418f = drawable;
                int i3 = this.f2414b & 4;
                Toolbar toolbar3 = this.f2413a;
                if (i3 != 0) {
                    toolbar3.setNavigationIcon(drawable);
                } else {
                    toolbar3.setNavigationIcon((Drawable) null);
                }
            }
            a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View viewInflate = LayoutInflater.from(toolbar.getContext()).inflate(resourceId, (ViewGroup) toolbar, false);
                View view = this.f2415c;
                if (view != null && (this.f2414b & 16) != 0) {
                    toolbar.removeView(view);
                }
                this.f2415c = viewInflate;
                if (viewInflate != null && (this.f2414b & 16) != 0) {
                    toolbar.addView(viewInflate);
                }
                a(this.f2414b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = toolbar.getLayoutParams();
                layoutParams.height = layoutDimension;
                toolbar.setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                int iMax = Math.max(dimensionPixelOffset, 0);
                int iMax2 = Math.max(dimensionPixelOffset2, 0);
                toolbar.d();
                toolbar.f1086t.a(iMax, iMax2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = toolbar.getContext();
                toolbar.f1078l = resourceId2;
                C0201d0 c0201d0 = toolbar.f1069b;
                if (c0201d0 != null) {
                    c0201d0.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = toolbar.getContext();
                toolbar.f1079m = resourceId3;
                C0201d0 c0201d02 = toolbar.f1070c;
                if (c0201d02 != null) {
                    c0201d02.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                toolbar.setPopupTheme(resourceId4);
            }
        } else {
            if (toolbar.getNavigationIcon() != null) {
                this.f2426o = toolbar.getNavigationIcon();
            } else {
                i2 = 11;
            }
            this.f2414b = i2;
        }
        hVarN.q();
        if (R.string.abc_action_bar_up_description != this.f2425n) {
            this.f2425n = R.string.abc_action_bar_up_description;
            if (TextUtils.isEmpty(toolbar.getNavigationContentDescription())) {
                int i4 = this.f2425n;
                this.f2421j = i4 != 0 ? toolbar.getContext().getString(i4) : null;
                b();
            }
        }
        this.f2421j = toolbar.getNavigationContentDescription();
        toolbar.setNavigationOnClickListener(new d1(this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(int i2) {
        View view;
        int i3 = this.f2414b ^ i2;
        this.f2414b = i2;
        if (i3 != 0) {
            if ((i3 & 4) != 0) {
                if ((i2 & 4) != 0) {
                    b();
                }
                int i4 = this.f2414b & 4;
                Toolbar toolbar = this.f2413a;
                if (i4 != 0) {
                    Drawable drawable = this.f2418f;
                    if (drawable == null) {
                        drawable = this.f2426o;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            if ((i3 & 3) != 0) {
                c();
            }
            int i5 = i3 & 8;
            Toolbar toolbar2 = this.f2413a;
            if (i5 != 0) {
                if ((i2 & 8) != 0) {
                    toolbar2.setTitle(this.h);
                    toolbar2.setSubtitle(this.f2420i);
                } else {
                    toolbar2.setTitle((CharSequence) null);
                    toolbar2.setSubtitle((CharSequence) null);
                }
            }
            if ((i3 & 16) == 0 || (view = this.f2415c) == null) {
                return;
            }
            if ((i2 & 16) != 0) {
                toolbar2.addView(view);
            } else {
                toolbar2.removeView(view);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        if ((this.f2414b & 4) != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(this.f2421j);
            Toolbar toolbar = this.f2413a;
            if (zIsEmpty) {
                toolbar.setNavigationContentDescription(this.f2425n);
            } else {
                toolbar.setNavigationContentDescription(this.f2421j);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        Drawable drawable;
        int i2 = this.f2414b;
        if ((i2 & 2) == 0) {
            drawable = null;
        } else if ((i2 & 1) == 0 || (drawable = this.f2417e) == null) {
            drawable = this.f2416d;
        }
        this.f2413a.setLogo(drawable);
    }
}
