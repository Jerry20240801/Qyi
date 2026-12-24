package g;

import A.InterfaceC0012m;
import A.V;
import A.c0;
import a.AbstractC0052a;
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.view.menu.ExpandedMenuView;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.lifecycle.C0081v;
import androidx.lifecycle.EnumC0074n;
import androidx.lifecycle.InterfaceC0079t;
import com.qyi.app.BuildConfig;
import f.AbstractC0113a;
import g0.C0149l;
import i.AbstractC0162b;
import i.C0164d;
import i.C0165e;
import i.C0169i;
import i.InterfaceC0161a;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;
import k.C0190A;
import k.C0191B;
import k.C0201d0;
import k.C0206g;
import k.C0213j0;
import k.C0214k;
import k.C0222o;
import k.C0226q;
import k.C0229s;
import k.C0235v;
import k.C0239x;
import k.C0243z;
import k.InterfaceC0217l0;
import k.T;
import k.e1;
import k.j1;
import k.m1;
import n.C0267k;
import q.AbstractC0293f;

/* renamed from: g.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class LayoutInflaterFactory2C0122C extends q implements j.k, LayoutInflater.Factory2 {

    /* renamed from: h0, reason: collision with root package name */
    public static final C0267k f1687h0 = new C0267k();

    /* renamed from: i0, reason: collision with root package name */
    public static final int[] f1688i0 = {R.attr.windowBackground};

    /* renamed from: j0, reason: collision with root package name */
    public static final boolean f1689j0 = !"robolectric".equals(Build.FINGERPRINT);

    /* renamed from: A, reason: collision with root package name */
    public ViewGroup f1690A;

    /* renamed from: B, reason: collision with root package name */
    public TextView f1691B;

    /* renamed from: C, reason: collision with root package name */
    public View f1692C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f1693D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f1694E;

    /* renamed from: F, reason: collision with root package name */
    public boolean f1695F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f1696G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f1697H;

    /* renamed from: I, reason: collision with root package name */
    public boolean f1698I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f1699J;

    /* renamed from: K, reason: collision with root package name */
    public boolean f1700K;

    /* renamed from: L, reason: collision with root package name */
    public C0121B[] f1701L;

    /* renamed from: M, reason: collision with root package name */
    public C0121B f1702M;

    /* renamed from: N, reason: collision with root package name */
    public boolean f1703N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f1704O;

    /* renamed from: P, reason: collision with root package name */
    public boolean f1705P;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f1706Q;

    /* renamed from: R, reason: collision with root package name */
    public Configuration f1707R;

    /* renamed from: S, reason: collision with root package name */
    public final int f1708S;

    /* renamed from: T, reason: collision with root package name */
    public int f1709T;

    /* renamed from: U, reason: collision with root package name */
    public int f1710U;
    public boolean V;

    /* renamed from: W, reason: collision with root package name */
    public y f1711W;

    /* renamed from: X, reason: collision with root package name */
    public y f1712X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f1713Y;

    /* renamed from: Z, reason: collision with root package name */
    public int f1714Z;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f1716b0;

    /* renamed from: c0, reason: collision with root package name */
    public Rect f1717c0;

    /* renamed from: d0, reason: collision with root package name */
    public Rect f1718d0;

    /* renamed from: e0, reason: collision with root package name */
    public F f1719e0;

    /* renamed from: f0, reason: collision with root package name */
    public OnBackInvokedDispatcher f1720f0;

    /* renamed from: g0, reason: collision with root package name */
    public OnBackInvokedCallback f1721g0;

    /* renamed from: j, reason: collision with root package name */
    public final Object f1722j;

    /* renamed from: k, reason: collision with root package name */
    public final Context f1723k;

    /* renamed from: l, reason: collision with root package name */
    public Window f1724l;

    /* renamed from: m, reason: collision with root package name */
    public x f1725m;

    /* renamed from: n, reason: collision with root package name */
    public final InterfaceC0134l f1726n;

    /* renamed from: o, reason: collision with root package name */
    public AbstractC0123a f1727o;

    /* renamed from: p, reason: collision with root package name */
    public C0169i f1728p;

    /* renamed from: q, reason: collision with root package name */
    public CharSequence f1729q;

    /* renamed from: r, reason: collision with root package name */
    public InterfaceC0217l0 f1730r;

    /* renamed from: s, reason: collision with root package name */
    public s f1731s;

    /* renamed from: t, reason: collision with root package name */
    public s f1732t;

    /* renamed from: u, reason: collision with root package name */
    public AbstractC0162b f1733u;

    /* renamed from: v, reason: collision with root package name */
    public ActionBarContextView f1734v;

    /* renamed from: w, reason: collision with root package name */
    public PopupWindow f1735w;

    /* renamed from: x, reason: collision with root package name */
    public r f1736x;

    /* renamed from: z, reason: collision with root package name */
    public boolean f1738z;

    /* renamed from: y, reason: collision with root package name */
    public c0 f1737y = null;

    /* renamed from: a0, reason: collision with root package name */
    public final r f1715a0 = new r(this, 0);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public LayoutInflaterFactory2C0122C(Context context, Window window, InterfaceC0134l interfaceC0134l, Object obj) {
        AbstractActivityC0133k abstractActivityC0133k;
        this.f1708S = -100;
        this.f1723k = context;
        this.f1726n = interfaceC0134l;
        this.f1722j = obj;
        if (obj instanceof Dialog) {
            while (context != null) {
                if (!(context instanceof AbstractActivityC0133k)) {
                    if (!(context instanceof ContextWrapper)) {
                        break;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                } else {
                    abstractActivityC0133k = (AbstractActivityC0133k) context;
                    break;
                }
            }
            abstractActivityC0133k = null;
            if (abstractActivityC0133k != null) {
                this.f1708S = ((LayoutInflaterFactory2C0122C) abstractActivityC0133k.getDelegate()).f1708S;
            }
        }
        if (this.f1708S == -100) {
            C0267k c0267k = f1687h0;
            Integer num = (Integer) c0267k.getOrDefault(this.f1722j.getClass().getName(), null);
            if (num != null) {
                this.f1708S = num.intValue();
                c0267k.remove(this.f1722j.getClass().getName());
            }
        }
        if (window != null) {
            p(window);
        }
        C0235v.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static w.f q(Context context) {
        w.f fVar;
        w.f fVar2;
        if (Build.VERSION.SDK_INT >= 33 || (fVar = q.f1850c) == null) {
            return null;
        }
        w.f fVarB = v.b(context.getApplicationContext().getResources().getConfiguration());
        w.g gVar = fVar.f2879a;
        if (gVar.f2880a.isEmpty()) {
            fVar2 = w.f.f2878b;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i2 = 0;
            while (i2 < fVarB.f2879a.f2880a.size() + gVar.f2880a.size()) {
                Locale locale = i2 < gVar.f2880a.size() ? gVar.f2880a.get(i2) : fVarB.f2879a.f2880a.get(i2 - gVar.f2880a.size());
                if (locale != null) {
                    linkedHashSet.add(locale);
                }
                i2++;
            }
            fVar2 = new w.f(new w.g(w.e.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]))));
        }
        return fVar2.f2879a.f2880a.isEmpty() ? fVarB : fVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Configuration u(Context context, int i2, w.f fVar, Configuration configuration, boolean z2) {
        int i3 = i2 != 1 ? i2 != 2 ? z2 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i3 | (configuration2.uiMode & (-49));
        if (fVar != null) {
            v.d(configuration2, fVar);
        }
        return configuration2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final C0121B A(int i2) {
        C0121B[] c0121bArr = this.f1701L;
        if (c0121bArr == null || c0121bArr.length <= i2) {
            C0121B[] c0121bArr2 = new C0121B[i2 + 1];
            if (c0121bArr != null) {
                System.arraycopy(c0121bArr, 0, c0121bArr2, 0, c0121bArr.length);
            }
            this.f1701L = c0121bArr2;
            c0121bArr = c0121bArr2;
        }
        C0121B c0121b = c0121bArr[i2];
        if (c0121b != null) {
            return c0121b;
        }
        C0121B c0121b2 = new C0121B();
        c0121b2.f1672a = i2;
        c0121b2.f1684n = false;
        c0121bArr[i2] = c0121b2;
        return c0121b2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void B() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        x();
        if (this.f1695F && this.f1727o == null) {
            Object obj = this.f1722j;
            if (obj instanceof Activity) {
                this.f1727o = new O((Activity) obj, this.f1696G);
            } else if (obj instanceof Dialog) {
                this.f1727o = new O((Dialog) obj);
            }
            AbstractC0123a abstractC0123a = this.f1727o;
            if (abstractC0123a != null) {
                abstractC0123a.l(this.f1716b0);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void C(int i2) {
        this.f1714Z = (1 << i2) | this.f1714Z;
        if (this.f1713Y) {
            return;
        }
        View decorView = this.f1724l.getDecorView();
        WeakHashMap weakHashMap = V.f20a;
        decorView.postOnAnimation(this.f1715a0);
        this.f1713Y = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int D(Context context, int i2) {
        if (i2 == -100) {
            return -1;
        }
        if (i2 != -1) {
            if (i2 == 0) {
                if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                return z(context).e();
            }
            if (i2 != 1 && i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                }
                if (this.f1712X == null) {
                    this.f1712X = new y(this, context);
                }
                return this.f1712X.e();
            }
        }
        return i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean E() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        boolean z2 = this.f1703N;
        this.f1703N = false;
        C0121B c0121bA = A(0);
        if (c0121bA.f1683m) {
            if (!z2) {
                t(c0121bA, true);
            }
            return true;
        }
        AbstractC0162b abstractC0162b = this.f1733u;
        if (abstractC0162b != null) {
            abstractC0162b.a();
            return true;
        }
        B();
        AbstractC0123a abstractC0123a = this.f1727o;
        return abstractC0123a != null && abstractC0123a.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0173, code lost:
    
        if (r3.f2174f.getCount() > 0) goto L88;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F(C0121B c0121b, KeyEvent keyEvent) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int i2;
        ViewGroup.LayoutParams layoutParams;
        if (c0121b.f1683m || this.f1706Q) {
            return;
        }
        int i3 = c0121b.f1672a;
        Context context = this.f1723k;
        if (i3 == 0 && (context.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callback = this.f1724l.getCallback();
        if (callback != null && !callback.onMenuOpened(i3, c0121b.h)) {
            t(c0121b, true);
            return;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null || !H(c0121b, keyEvent)) {
            return;
        }
        C0120A c0120a = c0121b.f1676e;
        if (c0120a != null && !c0121b.f1684n) {
            View view = c0121b.f1678g;
            if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                i2 = -1;
            }
            c0121b.f1682l = false;
            WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i2, -2, 0, 0, 1002, 8519680, -3);
            layoutParams2.gravity = c0121b.f1674c;
            layoutParams2.windowAnimations = c0121b.f1675d;
            windowManager.addView(c0121b.f1676e, layoutParams2);
            c0121b.f1683m = true;
            if (i3 != 0) {
                J();
                return;
            }
            return;
        }
        if (c0120a == null) {
            B();
            AbstractC0123a abstractC0123a = this.f1727o;
            Context contextE = abstractC0123a != null ? abstractC0123a.e() : null;
            if (contextE != null) {
                context = contextE;
            }
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            themeNewTheme.resolveAttribute(com.qyi.app.R.attr.actionBarPopupTheme, typedValue, true);
            int i4 = typedValue.resourceId;
            if (i4 != 0) {
                themeNewTheme.applyStyle(i4, true);
            }
            themeNewTheme.resolveAttribute(com.qyi.app.R.attr.panelMenuListTheme, typedValue, true);
            int i5 = typedValue.resourceId;
            if (i5 != 0) {
                themeNewTheme.applyStyle(i5, true);
            } else {
                themeNewTheme.applyStyle(com.qyi.app.R.style.Theme_AppCompat_CompactMenu, true);
            }
            C0164d c0164d = new C0164d(context, 0);
            c0164d.getTheme().setTo(themeNewTheme);
            c0121b.f1680j = c0164d;
            TypedArray typedArrayObtainStyledAttributes = c0164d.obtainStyledAttributes(AbstractC0113a.f1641j);
            c0121b.f1673b = typedArrayObtainStyledAttributes.getResourceId(86, 0);
            c0121b.f1675d = typedArrayObtainStyledAttributes.getResourceId(1, 0);
            typedArrayObtainStyledAttributes.recycle();
            c0121b.f1676e = new C0120A(this, c0121b.f1680j);
            c0121b.f1674c = 81;
        } else if (c0121b.f1684n && c0120a.getChildCount() > 0) {
            c0121b.f1676e.removeAllViews();
        }
        View view2 = c0121b.f1678g;
        if (view2 == null) {
            if (c0121b.h != null) {
                if (this.f1732t == null) {
                    this.f1732t = new s(this, 3);
                }
                s sVar = this.f1732t;
                if (c0121b.f1679i == null) {
                    j.i iVar = new j.i(c0121b.f1680j);
                    c0121b.f1679i = iVar;
                    iVar.f2173e = sVar;
                    j.m mVar = c0121b.h;
                    mVar.b(iVar, mVar.f2182a);
                }
                j.i iVar2 = c0121b.f1679i;
                C0120A c0120a2 = c0121b.f1676e;
                if (iVar2.f2172d == null) {
                    iVar2.f2172d = (ExpandedMenuView) iVar2.f2170b.inflate(com.qyi.app.R.layout.abc_expanded_menu_layout, (ViewGroup) c0120a2, false);
                    if (iVar2.f2174f == null) {
                        iVar2.f2174f = new j.h(iVar2);
                    }
                    iVar2.f2172d.setAdapter((ListAdapter) iVar2.f2174f);
                    iVar2.f2172d.setOnItemClickListener(iVar2);
                }
                ExpandedMenuView expandedMenuView = iVar2.f2172d;
                c0121b.f1677f = expandedMenuView;
                if (expandedMenuView != null) {
                }
            }
            c0121b.f1684n = true;
            return;
        }
        c0121b.f1677f = view2;
        if (c0121b.f1677f != null) {
            if (c0121b.f1678g == null) {
                j.i iVar3 = c0121b.f1679i;
                if (iVar3.f2174f == null) {
                    iVar3.f2174f = new j.h(iVar3);
                }
            }
            ViewGroup.LayoutParams layoutParams3 = c0121b.f1677f.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            c0121b.f1676e.setBackgroundResource(c0121b.f1673b);
            ViewParent parent = c0121b.f1677f.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(c0121b.f1677f);
            }
            c0121b.f1676e.addView(c0121b.f1677f, layoutParams3);
            if (!c0121b.f1677f.hasFocus()) {
                c0121b.f1677f.requestFocus();
            }
        }
        c0121b.f1684n = true;
        return;
        i2 = -2;
        c0121b.f1682l = false;
        WindowManager.LayoutParams layoutParams22 = new WindowManager.LayoutParams(i2, -2, 0, 0, 1002, 8519680, -3);
        layoutParams22.gravity = c0121b.f1674c;
        layoutParams22.windowAnimations = c0121b.f1675d;
        windowManager.addView(c0121b.f1676e, layoutParams22);
        c0121b.f1683m = true;
        if (i3 != 0) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean G(C0121B c0121b, int i2, KeyEvent keyEvent) {
        j.m mVar;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((c0121b.f1681k || H(c0121b, keyEvent)) && (mVar = c0121b.h) != null) {
            return mVar.performShortcut(i2, keyEvent, 1);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean H(C0121B c0121b, KeyEvent keyEvent) {
        InterfaceC0217l0 interfaceC0217l0;
        InterfaceC0217l0 interfaceC0217l02;
        Resources.Theme themeNewTheme;
        InterfaceC0217l0 interfaceC0217l03;
        InterfaceC0217l0 interfaceC0217l04;
        if (this.f1706Q) {
            return false;
        }
        if (c0121b.f1681k) {
            return true;
        }
        C0121B c0121b2 = this.f1702M;
        if (c0121b2 != null && c0121b2 != c0121b) {
            t(c0121b2, false);
        }
        Window.Callback callback = this.f1724l.getCallback();
        int i2 = c0121b.f1672a;
        if (callback != null) {
            c0121b.f1678g = callback.onCreatePanelView(i2);
        }
        boolean z2 = i2 == 0 || i2 == 108;
        if (z2 && (interfaceC0217l04 = this.f1730r) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC0217l04;
            actionBarOverlayLayout.k();
            ((e1) actionBarOverlayLayout.f1001e).f2423l = true;
        }
        if (c0121b.f1678g == null && (!z2 || !(this.f1727o instanceof J))) {
            j.m mVar = c0121b.h;
            if (mVar == null || c0121b.f1685o) {
                if (mVar == null) {
                    Context context = this.f1723k;
                    if ((i2 == 0 || i2 == 108) && this.f1730r != null) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme = context.getTheme();
                        theme.resolveAttribute(com.qyi.app.R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            themeNewTheme = context.getResources().newTheme();
                            themeNewTheme.setTo(theme);
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                            themeNewTheme.resolveAttribute(com.qyi.app.R.attr.actionBarWidgetTheme, typedValue, true);
                        } else {
                            theme.resolveAttribute(com.qyi.app.R.attr.actionBarWidgetTheme, typedValue, true);
                            themeNewTheme = null;
                        }
                        if (typedValue.resourceId != 0) {
                            if (themeNewTheme == null) {
                                themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                            }
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                        }
                        if (themeNewTheme != null) {
                            C0164d c0164d = new C0164d(context, 0);
                            c0164d.getTheme().setTo(themeNewTheme);
                            context = c0164d;
                        }
                    }
                    j.m mVar2 = new j.m(context);
                    mVar2.f2186e = this;
                    j.m mVar3 = c0121b.h;
                    if (mVar2 != mVar3) {
                        if (mVar3 != null) {
                            mVar3.r(c0121b.f1679i);
                        }
                        c0121b.h = mVar2;
                        j.i iVar = c0121b.f1679i;
                        if (iVar != null) {
                            mVar2.b(iVar, mVar2.f2182a);
                        }
                    }
                    if (c0121b.h == null) {
                        return false;
                    }
                }
                if (z2 && (interfaceC0217l02 = this.f1730r) != null) {
                    if (this.f1731s == null) {
                        this.f1731s = new s(this, 2);
                    }
                    ((ActionBarOverlayLayout) interfaceC0217l02).l(c0121b.h, this.f1731s);
                }
                c0121b.h.w();
                if (!callback.onCreatePanelMenu(i2, c0121b.h)) {
                    j.m mVar4 = c0121b.h;
                    if (mVar4 != null) {
                        if (mVar4 != null) {
                            mVar4.r(c0121b.f1679i);
                        }
                        c0121b.h = null;
                    }
                    if (z2 && (interfaceC0217l0 = this.f1730r) != null) {
                        ((ActionBarOverlayLayout) interfaceC0217l0).l(null, this.f1731s);
                    }
                    return false;
                }
                c0121b.f1685o = false;
            }
            c0121b.h.w();
            Bundle bundle = c0121b.f1686p;
            if (bundle != null) {
                c0121b.h.s(bundle);
                c0121b.f1686p = null;
            }
            if (!callback.onPreparePanel(0, c0121b.f1678g, c0121b.h)) {
                if (z2 && (interfaceC0217l03 = this.f1730r) != null) {
                    ((ActionBarOverlayLayout) interfaceC0217l03).l(null, this.f1731s);
                }
                c0121b.h.v();
                return false;
            }
            c0121b.h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
            c0121b.h.v();
        }
        c0121b.f1681k = true;
        c0121b.f1682l = false;
        this.f1702M = c0121b;
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void I() {
        if (this.f1738z) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void J() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z2 = false;
            if (this.f1720f0 != null && (A(0).f1683m || this.f1733u != null)) {
                z2 = true;
            }
            if (z2 && this.f1721g0 == null) {
                this.f1721g0 = w.b(this.f1720f0, this);
            } else {
                if (z2 || (onBackInvokedCallback = this.f1721g0) == null) {
                    return;
                }
                w.c(this.f1720f0, onBackInvokedCallback);
                this.f1721g0 = null;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g.q
    public final void a() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f1723k);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof LayoutInflaterFactory2C0122C) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g.q
    public final void b() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (this.f1727o != null) {
            B();
            if (this.f1727o.f()) {
                return;
            }
            C(0);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g.q
    public final void d() throws IllegalAccessException, NoSuchFieldException, PackageManager.NameNotFoundException, SecurityException, IllegalArgumentException {
        String strC;
        this.f1704O = true;
        o(false, true);
        y();
        Object obj = this.f1722j;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    strC = AbstractC0293f.c(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e2) {
                    throw new IllegalArgumentException(e2);
                }
            } catch (IllegalArgumentException unused) {
                strC = null;
            }
            if (strC != null) {
                AbstractC0123a abstractC0123a = this.f1727o;
                if (abstractC0123a == null) {
                    this.f1716b0 = true;
                } else {
                    abstractC0123a.l(true);
                }
            }
            synchronized (q.h) {
                q.f(this);
                q.f1854g.add(new WeakReference(this));
            }
        }
        this.f1707R = new Configuration(this.f1723k.getResources().getConfiguration());
        this.f1705P = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
    @Override // g.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e() {
        if (this.f1722j instanceof Activity) {
            synchronized (q.h) {
                q.f(this);
            }
        }
        if (this.f1713Y) {
            this.f1724l.getDecorView().removeCallbacks(this.f1715a0);
        }
        this.f1706Q = true;
        if (this.f1708S != -100) {
            Object obj = this.f1722j;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f1687h0.put(this.f1722j.getClass().getName(), Integer.valueOf(this.f1708S));
            } else {
                f1687h0.remove(this.f1722j.getClass().getName());
            }
        }
        AbstractC0123a abstractC0123a = this.f1727o;
        if (abstractC0123a != null) {
            abstractC0123a.h();
        }
        y yVar = this.f1711W;
        if (yVar != null) {
            yVar.c();
        }
        y yVar2 = this.f1712X;
        if (yVar2 != null) {
            yVar2.c();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g.q
    public final boolean g(int i2) {
        if (i2 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i2 = 108;
        } else if (i2 == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i2 = 109;
        }
        if (this.f1699J && i2 == 108) {
            return false;
        }
        if (this.f1695F && i2 == 1) {
            this.f1695F = false;
        }
        if (i2 == 1) {
            I();
            this.f1699J = true;
            return true;
        }
        if (i2 == 2) {
            I();
            this.f1693D = true;
            return true;
        }
        if (i2 == 5) {
            I();
            this.f1694E = true;
            return true;
        }
        if (i2 == 10) {
            I();
            this.f1697H = true;
            return true;
        }
        if (i2 == 108) {
            I();
            this.f1695F = true;
            return true;
        }
        if (i2 != 109) {
            return this.f1724l.requestFeature(i2);
        }
        I();
        this.f1696G = true;
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g.q
    public final void h(int i2) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        x();
        ViewGroup viewGroup = (ViewGroup) this.f1690A.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f1723k).inflate(i2, viewGroup);
        this.f1725m.a(this.f1724l.getCallback());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g.q
    public final void i(View view) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        x();
        ViewGroup viewGroup = (ViewGroup) this.f1690A.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f1725m.a(this.f1724l.getCallback());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        if (r6.i() != false) goto L20;
     */
    @Override // j.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(j.m mVar) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ActionMenuView actionMenuView;
        C0214k c0214k;
        InterfaceC0217l0 interfaceC0217l0 = this.f1730r;
        if (interfaceC0217l0 != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC0217l0;
            actionBarOverlayLayout.k();
            Toolbar toolbar = ((e1) actionBarOverlayLayout.f1001e).f2413a;
            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.f1068a) != null && actionMenuView.f1026s) {
                if (ViewConfiguration.get(this.f1723k).hasPermanentMenuKey()) {
                    ActionBarOverlayLayout actionBarOverlayLayout2 = (ActionBarOverlayLayout) this.f1730r;
                    actionBarOverlayLayout2.k();
                    ActionMenuView actionMenuView2 = ((e1) actionBarOverlayLayout2.f1001e).f2413a.f1068a;
                    if (actionMenuView2 != null) {
                        C0214k c0214k2 = actionMenuView2.f1027t;
                        if (c0214k2 != null) {
                            if (c0214k2.f2488u == null) {
                            }
                        }
                    }
                }
                Window.Callback callback = this.f1724l.getCallback();
                ActionBarOverlayLayout actionBarOverlayLayout3 = (ActionBarOverlayLayout) this.f1730r;
                actionBarOverlayLayout3.k();
                if (((e1) actionBarOverlayLayout3.f1001e).f2413a.o()) {
                    ActionBarOverlayLayout actionBarOverlayLayout4 = (ActionBarOverlayLayout) this.f1730r;
                    actionBarOverlayLayout4.k();
                    ActionMenuView actionMenuView3 = ((e1) actionBarOverlayLayout4.f1001e).f2413a.f1068a;
                    if (actionMenuView3 != null && (c0214k = actionMenuView3.f1027t) != null) {
                        c0214k.e();
                    }
                    if (this.f1706Q) {
                        return;
                    }
                    callback.onPanelClosed(108, A(0).h);
                    return;
                }
                if (callback == null || this.f1706Q) {
                    return;
                }
                if (this.f1713Y && (1 & this.f1714Z) != 0) {
                    View decorView = this.f1724l.getDecorView();
                    r rVar = this.f1715a0;
                    decorView.removeCallbacks(rVar);
                    rVar.run();
                }
                C0121B c0121bA = A(0);
                j.m mVar2 = c0121bA.h;
                if (mVar2 == null || c0121bA.f1685o || !callback.onPreparePanel(0, c0121bA.f1678g, mVar2)) {
                    return;
                }
                callback.onMenuOpened(108, c0121bA.h);
                ActionBarOverlayLayout actionBarOverlayLayout5 = (ActionBarOverlayLayout) this.f1730r;
                actionBarOverlayLayout5.k();
                ((e1) actionBarOverlayLayout5.f1001e).f2413a.u();
                return;
            }
        }
        C0121B c0121bA2 = A(0);
        c0121bA2.f1684n = true;
        t(c0121bA2, false);
        F(c0121bA2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g.q
    public final void k(View view, ViewGroup.LayoutParams layoutParams) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        x();
        ViewGroup viewGroup = (ViewGroup) this.f1690A.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f1725m.a(this.f1724l.getCallback());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.k
    public final boolean l(j.m mVar, MenuItem menuItem) {
        C0121B c0121b;
        Window.Callback callback = this.f1724l.getCallback();
        if (callback != null && !this.f1706Q) {
            j.m mVarK = mVar.k();
            C0121B[] c0121bArr = this.f1701L;
            int length = c0121bArr != null ? c0121bArr.length : 0;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    c0121b = c0121bArr[i2];
                    if (c0121b != null && c0121b.h == mVarK) {
                        break;
                    }
                    i2++;
                } else {
                    c0121b = null;
                    break;
                }
            }
            if (c0121b != null) {
                return callback.onMenuItemSelected(c0121b.f1672a, menuItem);
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g.q
    public final void m(CharSequence charSequence) {
        this.f1729q = charSequence;
        InterfaceC0217l0 interfaceC0217l0 = this.f1730r;
        if (interfaceC0217l0 != null) {
            interfaceC0217l0.setWindowTitle(charSequence);
            return;
        }
        AbstractC0123a abstractC0123a = this.f1727o;
        if (abstractC0123a != null) {
            abstractC0123a.n(charSequence);
            return;
        }
        TextView textView = this.f1691B;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004a  */
    @Override // g.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractC0162b n(InterfaceC0161a interfaceC0161a) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        AbstractC0162b abstractC0162bOnWindowStartingSupportActionMode;
        ViewGroup viewGroup;
        AbstractC0162b abstractC0162b;
        int i2 = 1;
        if (interfaceC0161a == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        AbstractC0162b abstractC0162b2 = this.f1733u;
        if (abstractC0162b2 != null) {
            abstractC0162b2.a();
        }
        C0149l c0149l = new C0149l(this, interfaceC0161a);
        B();
        AbstractC0123a abstractC0123a = this.f1727o;
        InterfaceC0134l interfaceC0134l = this.f1726n;
        if (abstractC0123a != null) {
            AbstractC0162b abstractC0162bO = abstractC0123a.o(c0149l);
            this.f1733u = abstractC0162bO;
            if (abstractC0162bO != null && interfaceC0134l != null) {
                interfaceC0134l.onSupportActionModeStarted(abstractC0162bO);
            }
        }
        if (this.f1733u == null) {
            c0 c0Var = this.f1737y;
            if (c0Var != null) {
                c0Var.b();
            }
            AbstractC0162b abstractC0162b3 = this.f1733u;
            if (abstractC0162b3 != null) {
                abstractC0162b3.a();
            }
            if (interfaceC0134l == null || this.f1706Q) {
                abstractC0162bOnWindowStartingSupportActionMode = null;
                if (abstractC0162bOnWindowStartingSupportActionMode == null) {
                    this.f1733u = abstractC0162bOnWindowStartingSupportActionMode;
                } else {
                    if (this.f1734v == null) {
                        boolean z2 = this.f1698I;
                        Context context = this.f1723k;
                        if (z2) {
                            TypedValue typedValue = new TypedValue();
                            Resources.Theme theme = context.getTheme();
                            theme.resolveAttribute(com.qyi.app.R.attr.actionBarTheme, typedValue, true);
                            if (typedValue.resourceId != 0) {
                                Resources.Theme themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                                C0164d c0164d = new C0164d(context, 0);
                                c0164d.getTheme().setTo(themeNewTheme);
                                context = c0164d;
                            }
                            this.f1734v = new ActionBarContextView(context, null);
                            PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, com.qyi.app.R.attr.actionModePopupWindowStyle);
                            this.f1735w = popupWindow;
                            F.n.d(popupWindow, 2);
                            this.f1735w.setContentView(this.f1734v);
                            this.f1735w.setWidth(-1);
                            context.getTheme().resolveAttribute(com.qyi.app.R.attr.actionBarSize, typedValue, true);
                            this.f1734v.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                            this.f1735w.setHeight(-2);
                            this.f1736x = new r(this, i2);
                        } else {
                            ViewStubCompat viewStubCompat = (ViewStubCompat) this.f1690A.findViewById(com.qyi.app.R.id.action_mode_bar_stub);
                            if (viewStubCompat != null) {
                                B();
                                AbstractC0123a abstractC0123a2 = this.f1727o;
                                Context contextE = abstractC0123a2 != null ? abstractC0123a2.e() : null;
                                if (contextE != null) {
                                    context = contextE;
                                }
                                viewStubCompat.setLayoutInflater(LayoutInflater.from(context));
                                this.f1734v = (ActionBarContextView) viewStubCompat.a();
                            }
                        }
                    }
                    if (this.f1734v != null) {
                        c0 c0Var2 = this.f1737y;
                        if (c0Var2 != null) {
                            c0Var2.b();
                        }
                        this.f1734v.e();
                        Context context2 = this.f1734v.getContext();
                        ActionBarContextView actionBarContextView = this.f1734v;
                        C0165e c0165e = new C0165e();
                        c0165e.f2011c = context2;
                        c0165e.f2012d = actionBarContextView;
                        c0165e.f2013e = c0149l;
                        j.m mVar = new j.m(actionBarContextView.getContext());
                        mVar.f2192l = 1;
                        c0165e.h = mVar;
                        mVar.f2186e = c0165e;
                        if (((InterfaceC0161a) c0149l.f1894a).c(c0165e, mVar)) {
                            c0165e.g();
                            this.f1734v.c(c0165e);
                            this.f1733u = c0165e;
                            if (this.f1738z && (viewGroup = this.f1690A) != null && viewGroup.isLaidOut()) {
                                this.f1734v.setAlpha(0.0f);
                                c0 c0VarA = V.a(this.f1734v);
                                c0VarA.a(1.0f);
                                this.f1737y = c0VarA;
                                c0VarA.d(new t(i2, this));
                            } else {
                                this.f1734v.setAlpha(1.0f);
                                this.f1734v.setVisibility(0);
                                if (this.f1734v.getParent() instanceof View) {
                                    View view = (View) this.f1734v.getParent();
                                    WeakHashMap weakHashMap = V.f20a;
                                    A.I.c(view);
                                }
                            }
                            if (this.f1735w != null) {
                                this.f1724l.getDecorView().post(this.f1736x);
                            }
                        } else {
                            this.f1733u = null;
                        }
                    }
                }
                abstractC0162b = this.f1733u;
                if (abstractC0162b != null && interfaceC0134l != null) {
                    interfaceC0134l.onSupportActionModeStarted(abstractC0162b);
                }
                J();
                this.f1733u = this.f1733u;
            } else {
                try {
                    abstractC0162bOnWindowStartingSupportActionMode = interfaceC0134l.onWindowStartingSupportActionMode(c0149l);
                } catch (AbstractMethodError unused) {
                }
                if (abstractC0162bOnWindowStartingSupportActionMode == null) {
                }
                abstractC0162b = this.f1733u;
                if (abstractC0162b != null) {
                    interfaceC0134l.onSupportActionModeStarted(abstractC0162b);
                }
                J();
                this.f1733u = this.f1733u;
            }
        }
        J();
        return this.f1733u;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v32, resolved type: android.app.Activity */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean o(boolean z2, boolean z3) throws IllegalAccessException, NoSuchFieldException, PackageManager.NameNotFoundException, SecurityException, IllegalArgumentException {
        int i2;
        boolean z4;
        boolean z5;
        boolean z6;
        Object obj;
        Object obj2;
        if (this.f1706Q) {
            return false;
        }
        int i3 = this.f1708S;
        if (i3 == -100) {
            i3 = q.f1849b;
        }
        int i4 = i3;
        Context context = this.f1723k;
        int iD = D(context, i4);
        int i5 = Build.VERSION.SDK_INT;
        LongSparseArray longSparseArray = null;
        w.f fVarQ = i5 < 33 ? q(context) : null;
        if (!z3 && fVarQ != null) {
            fVarQ = v.b(context.getResources().getConfiguration());
        }
        Configuration configurationU = u(context, iD, fVarQ, null, false);
        boolean z7 = this.V;
        Object obj3 = this.f1722j;
        if (z7 || !(obj3 instanceof Activity)) {
            this.V = true;
            i2 = this.f1710U;
        } else {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                i2 = 0;
            } else {
                try {
                    ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, obj3.getClass()), i5 >= 29 ? 269221888 : 786432);
                    if (activityInfo != null) {
                        this.f1710U = activityInfo.configChanges;
                    }
                } catch (PackageManager.NameNotFoundException e2) {
                    Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e2);
                    this.f1710U = 0;
                }
                this.V = true;
                i2 = this.f1710U;
            }
        }
        Configuration configuration = this.f1707R;
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        int i6 = configuration.uiMode & 48;
        int i7 = configurationU.uiMode & 48;
        w.f fVarB = v.b(configuration);
        w.f fVarB2 = fVarQ == null ? null : v.b(configurationU);
        int i8 = i6 != i7 ? 512 : 0;
        if (fVarB2 != null && !fVarB.equals(fVarB2)) {
            i8 |= 8196;
        }
        if (((~i2) & i8) != 0 && z2 && this.f1704O && ((f1689j0 || this.f1705P) && (obj3 instanceof Activity))) {
            Activity activity = (Activity) obj3;
            if (!activity.isChild()) {
                int i9 = Build.VERSION.SDK_INT;
                if (i9 >= 31 && (i8 & 8192) != 0) {
                    activity.getWindow().getDecorView().setLayoutDirection(configurationU.getLayoutDirection());
                }
                if (i9 >= 28) {
                    activity.recreate();
                } else {
                    new Handler(activity.getMainLooper()).post(new androidx.activity.b(8, activity));
                }
                z4 = true;
            }
        } else {
            z4 = false;
        }
        if (z4 || i8 == 0) {
            z5 = z4;
        } else {
            boolean z8 = (i2 & i8) == i8;
            Resources resources = context.getResources();
            Configuration configuration2 = new Configuration(resources.getConfiguration());
            configuration2.uiMode = (resources.getConfiguration().uiMode & (-49)) | i7;
            if (fVarB2 != null) {
                v.d(configuration2, fVarB2);
            }
            resources.updateConfiguration(configuration2, null);
            int i10 = Build.VERSION.SDK_INT;
            if (i10 < 26 && i10 < 28) {
                if (!AbstractC0052a.f823l) {
                    try {
                        Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                        AbstractC0052a.f822k = declaredField;
                        declaredField.setAccessible(true);
                    } catch (NoSuchFieldException e3) {
                        Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e3);
                    }
                    AbstractC0052a.f823l = true;
                }
                Field field = AbstractC0052a.f822k;
                if (field != null) {
                    try {
                        obj = field.get(resources);
                    } catch (IllegalAccessException e4) {
                        Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e4);
                        obj = null;
                    }
                    if (obj != null) {
                        if (!AbstractC0052a.f818f) {
                            try {
                                Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                                AbstractC0052a.f817e = declaredField2;
                                declaredField2.setAccessible(true);
                            } catch (NoSuchFieldException e5) {
                                Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e5);
                            }
                            AbstractC0052a.f818f = true;
                        }
                        Field field2 = AbstractC0052a.f817e;
                        if (field2 != null) {
                            try {
                                obj2 = field2.get(obj);
                            } catch (IllegalAccessException e6) {
                                Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e6);
                            }
                            if (obj2 != null) {
                                if (!AbstractC0052a.h) {
                                    try {
                                        AbstractC0052a.f819g = Class.forName("android.content.res.ThemedResourceCache");
                                    } catch (ClassNotFoundException e7) {
                                        Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e7);
                                    }
                                    AbstractC0052a.h = true;
                                }
                                Class cls = AbstractC0052a.f819g;
                                if (cls != null) {
                                    if (!AbstractC0052a.f821j) {
                                        try {
                                            Field declaredField3 = cls.getDeclaredField("mUnthemedEntries");
                                            AbstractC0052a.f820i = declaredField3;
                                            declaredField3.setAccessible(true);
                                        } catch (NoSuchFieldException e8) {
                                            Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e8);
                                        }
                                        AbstractC0052a.f821j = true;
                                    }
                                    Field field3 = AbstractC0052a.f820i;
                                    if (field3 != null) {
                                        try {
                                            longSparseArray = (LongSparseArray) field3.get(obj2);
                                        } catch (IllegalAccessException e9) {
                                            Log.e("ResourcesFlusher", "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e9);
                                        }
                                        if (longSparseArray != null) {
                                            longSparseArray.clear();
                                        }
                                    }
                                }
                            }
                        } else {
                            obj2 = null;
                            if (obj2 != null) {
                            }
                        }
                    }
                }
            }
            int i11 = this.f1709T;
            if (i11 != 0) {
                context.setTheme(i11);
                z6 = true;
                context.getTheme().applyStyle(this.f1709T, true);
            } else {
                z6 = true;
            }
            if (z8 && (obj3 instanceof Activity)) {
                Activity activity2 = (Activity) obj3;
                if (activity2 instanceof InterfaceC0079t) {
                    if (((C0081v) ((InterfaceC0079t) activity2).getLifecycle()).f1407c.compareTo(EnumC0074n.f1398d) >= 0) {
                        activity2.onConfigurationChanged(configuration2);
                    }
                } else if (this.f1705P && !this.f1706Q) {
                    activity2.onConfigurationChanged(configuration2);
                }
            }
            z5 = z6;
        }
        if (z5 && (obj3 instanceof AbstractActivityC0133k)) {
            if ((i8 & 512) != 0) {
                ((AbstractActivityC0133k) obj3).onNightModeChanged(iD);
            }
            if ((i8 & 4) != 0) {
                ((AbstractActivityC0133k) obj3).onLocalesChanged(fVarQ);
            }
        }
        if (fVarB2 != null) {
            v.c(v.b(context.getResources().getConfiguration()));
        }
        if (i4 == 0) {
            z(context).h();
        } else {
            y yVar = this.f1711W;
            if (yVar != null) {
                yVar.c();
            }
        }
        if (i4 == 3) {
            if (this.f1712X == null) {
                this.f1712X = new y(this, context);
            }
            this.f1712X.h();
        } else {
            y yVar2 = this.f1712X;
            if (yVar2 != null) {
                yVar2.c();
            }
        }
        return z5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v7, resolved type: android.content.res.TypedArray */
    /* JADX DEBUG: Multi-variable search result rejected for r0v9, resolved type: android.content.res.TypedArray */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009d  */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v3 */
    @Override // android.view.LayoutInflater.Factory2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View f2;
        int i2;
        String attributeValue = str;
        char c2 = 4;
        View view2 = null;
        if (this.f1719e0 == null) {
            int[] iArr = AbstractC0113a.f1641j;
            Context context2 = this.f1723k;
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(iArr);
            String string = typedArrayObtainStyledAttributes.getString(116);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                this.f1719e0 = new F();
            } else {
                try {
                    this.f1719e0 = (F) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.f1719e0 = new F();
                }
            }
        }
        F f3 = this.f1719e0;
        int i3 = j1.f2468a;
        f3.getClass();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC0113a.f1655x, 0, 0);
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes2.recycle();
        Context c0164d = (resourceId == 0 || ((context instanceof C0164d) && ((C0164d) context).f2006a == resourceId)) ? context : new C0164d(context, resourceId);
        str.getClass();
        switch (str.hashCode()) {
            case -1946472170:
                if (!attributeValue.equals("RatingBar")) {
                    c2 = 65535;
                    break;
                } else {
                    c2 = 0;
                    break;
                }
            case -1455429095:
                if (attributeValue.equals("CheckedTextView")) {
                    c2 = 1;
                    break;
                }
                break;
            case -1346021293:
                if (attributeValue.equals("MultiAutoCompleteTextView")) {
                    c2 = 2;
                    break;
                }
                break;
            case -938935918:
                if (attributeValue.equals("TextView")) {
                    c2 = 3;
                    break;
                }
                break;
            case -937446323:
                if (!attributeValue.equals("ImageButton")) {
                }
                break;
            case -658531749:
                if (attributeValue.equals("SeekBar")) {
                    c2 = 5;
                    break;
                }
                break;
            case -339785223:
                if (attributeValue.equals("Spinner")) {
                    c2 = 6;
                    break;
                }
                break;
            case 776382189:
                if (attributeValue.equals("RadioButton")) {
                    c2 = 7;
                    break;
                }
                break;
            case 799298502:
                if (attributeValue.equals("ToggleButton")) {
                    c2 = '\b';
                    break;
                }
                break;
            case 1125864064:
                if (attributeValue.equals("ImageView")) {
                    c2 = '\t';
                    break;
                }
                break;
            case 1413872058:
                if (attributeValue.equals("AutoCompleteTextView")) {
                    c2 = '\n';
                    break;
                }
                break;
            case 1601505219:
                if (attributeValue.equals("CheckBox")) {
                    c2 = 11;
                    break;
                }
                break;
            case 1666676343:
                if (attributeValue.equals("EditText")) {
                    c2 = '\f';
                    break;
                }
                break;
            case 2001146706:
                if (attributeValue.equals("Button")) {
                    c2 = '\r';
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                f2 = new k.F(c0164d, attributeSet);
                break;
            case 1:
                f2 = new C0229s(c0164d, attributeSet);
                break;
            case 2:
                f2 = new C0191B(c0164d, attributeSet);
                break;
            case 3:
                f2 = new C0201d0(c0164d, attributeSet);
                break;
            case 4:
                f2 = new C0243z(c0164d, attributeSet, com.qyi.app.R.attr.imageButtonStyle);
                break;
            case 5:
                f2 = new k.H(c0164d, attributeSet);
                break;
            case 6:
                f2 = new T(c0164d, attributeSet);
                break;
            case 7:
                f2 = new k.E(c0164d, attributeSet);
                break;
            case '\b':
                f2 = new C0213j0(c0164d, attributeSet);
                break;
            case '\t':
                f2 = new C0190A(c0164d, attributeSet, 0);
                break;
            case '\n':
                f2 = new C0222o(c0164d, attributeSet);
                break;
            case BuildConfig.VERSION_CODE /* 11 */:
                f2 = new k.r(c0164d, attributeSet);
                break;
            case '\f':
                f2 = new C0239x(c0164d, attributeSet);
                break;
            case '\r':
                f2 = new C0226q(c0164d, attributeSet);
                break;
            default:
                f2 = null;
                break;
        }
        if (f2 == null && context != c0164d) {
            Object[] objArr = f3.f1750a;
            if (attributeValue.equals("view")) {
                attributeValue = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = c0164d;
                objArr[1] = attributeSet;
                if (-1 == attributeValue.indexOf(46)) {
                    int i4 = 0;
                    while (true) {
                        String[] strArr = F.f1749g;
                        if (i4 < 3) {
                            View viewA = f3.a(c0164d, attributeValue, strArr[i4]);
                            if (viewA != null) {
                                objArr[0] = null;
                                objArr[1] = null;
                                view2 = viewA;
                            } else {
                                i4++;
                            }
                        }
                    }
                } else {
                    View viewA2 = f3.a(c0164d, attributeValue, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = viewA2;
                }
            } catch (Exception unused) {
            } finally {
                objArr[0] = null;
                objArr[1] = null;
            }
            f2 = view2;
        }
        if (f2 != null) {
            Context context3 = f2.getContext();
            if ((context3 instanceof ContextWrapper) && f2.hasOnClickListeners()) {
                TypedArray typedArrayObtainStyledAttributes3 = context3.obtainStyledAttributes(attributeSet, F.f1745c);
                String string2 = typedArrayObtainStyledAttributes3.getString(0);
                if (string2 != null) {
                    f2.setOnClickListener(new E(f2, string2));
                }
                typedArrayObtainStyledAttributes3.recycle();
            }
            if (Build.VERSION.SDK_INT <= 28) {
                TypedArray typedArrayObtainStyledAttributes4 = c0164d.obtainStyledAttributes(attributeSet, F.f1746d);
                if (typedArrayObtainStyledAttributes4.hasValue(0)) {
                    boolean z2 = typedArrayObtainStyledAttributes4.getBoolean(0, false);
                    WeakHashMap weakHashMap = V.f20a;
                    i2 = 0;
                    new A.F(com.qyi.app.R.id.tag_accessibility_heading, Boolean.class, 0, 28, 2).g(f2, Boolean.valueOf(z2));
                } else {
                    i2 = 0;
                }
                typedArrayObtainStyledAttributes4.recycle();
                TypedArray typedArrayObtainStyledAttributes5 = c0164d.obtainStyledAttributes(attributeSet, F.f1747e);
                if (typedArrayObtainStyledAttributes5.hasValue(i2)) {
                    V.i(f2, typedArrayObtainStyledAttributes5.getString(i2));
                }
                typedArrayObtainStyledAttributes5.recycle();
                TypedArray typedArrayObtainStyledAttributes6 = c0164d.obtainStyledAttributes(attributeSet, F.f1748f);
                if (typedArrayObtainStyledAttributes6.hasValue(i2)) {
                    boolean z3 = typedArrayObtainStyledAttributes6.getBoolean(i2, i2);
                    WeakHashMap weakHashMap2 = V.f20a;
                    new A.F(com.qyi.app.R.id.tag_screen_reader_focusable, Boolean.class, i2, 28, 0).g(f2, Boolean.valueOf(z3));
                }
                typedArrayObtainStyledAttributes6.recycle();
            }
        }
        return f2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p(Window window) {
        Drawable drawableF;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        int resourceId;
        if (this.f1724l != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof x) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        x xVar = new x(this, callback);
        this.f1725m = xVar;
        window.setCallback(xVar);
        int[] iArr = f1688i0;
        Context context = this.f1723k;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawableF = null;
        } else {
            C0235v c0235vA = C0235v.a();
            synchronized (c0235vA) {
                drawableF = c0235vA.f2555a.f(context, resourceId, true);
            }
        }
        if (drawableF != null) {
            window.setBackgroundDrawable(drawableF);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.f1724l = window;
        if (Build.VERSION.SDK_INT < 33 || (onBackInvokedDispatcher = this.f1720f0) != null) {
            return;
        }
        if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.f1721g0) != null) {
            w.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f1721g0 = null;
        }
        Object obj = this.f1722j;
        if (obj instanceof Activity) {
            Activity activity = (Activity) obj;
            if (activity.getWindow() != null) {
                this.f1720f0 = w.a(activity);
            } else {
                this.f1720f0 = null;
            }
        }
        J();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void r(int i2, C0121B c0121b, j.m mVar) {
        if (mVar == null) {
            if (c0121b == null && i2 >= 0) {
                C0121B[] c0121bArr = this.f1701L;
                if (i2 < c0121bArr.length) {
                    c0121b = c0121bArr[i2];
                }
            }
            if (c0121b != null) {
                mVar = c0121b.h;
            }
        }
        if ((c0121b == null || c0121b.f1683m) && !this.f1706Q) {
            x xVar = this.f1725m;
            Window.Callback callback = this.f1724l.getCallback();
            xVar.getClass();
            try {
                xVar.f1866e = true;
                callback.onPanelClosed(i2, mVar);
            } finally {
                xVar.f1866e = false;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void s(j.m mVar) {
        C0214k c0214k;
        if (this.f1700K) {
            return;
        }
        this.f1700K = true;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f1730r;
        actionBarOverlayLayout.k();
        ActionMenuView actionMenuView = ((e1) actionBarOverlayLayout.f1001e).f2413a.f1068a;
        if (actionMenuView != null && (c0214k = actionMenuView.f1027t) != null) {
            c0214k.e();
            C0206g c0206g = c0214k.f2487t;
            if (c0206g != null && c0206g.b()) {
                c0206g.f2256j.dismiss();
            }
        }
        Window.Callback callback = this.f1724l.getCallback();
        if (callback != null && !this.f1706Q) {
            callback.onPanelClosed(108, mVar);
        }
        this.f1700K = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void t(C0121B c0121b, boolean z2) {
        C0120A c0120a;
        InterfaceC0217l0 interfaceC0217l0;
        if (z2 && c0121b.f1672a == 0 && (interfaceC0217l0 = this.f1730r) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC0217l0;
            actionBarOverlayLayout.k();
            if (((e1) actionBarOverlayLayout.f1001e).f2413a.o()) {
                s(c0121b.h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.f1723k.getSystemService("window");
        if (windowManager != null && c0121b.f1683m && (c0120a = c0121b.f1676e) != null) {
            windowManager.removeView(c0120a);
            if (z2) {
                r(c0121b.f1672a, c0121b, null);
            }
        }
        c0121b.f1681k = false;
        c0121b.f1682l = false;
        c0121b.f1683m = false;
        c0121b.f1677f = null;
        c0121b.f1684n = true;
        if (this.f1702M == c0121b) {
            this.f1702M = null;
        }
        if (c0121b.f1672a == 0) {
            J();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean v(KeyEvent keyEvent) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        View decorView;
        boolean zU;
        boolean zH;
        ActionMenuView actionMenuView;
        C0214k c0214k;
        Object obj = this.f1722j;
        if (((obj instanceof InterfaceC0012m) || (obj instanceof DialogC0131i)) && (decorView = this.f1724l.getDecorView()) != null && AbstractC0052a.h(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82) {
            x xVar = this.f1725m;
            Window.Callback callback = this.f1724l.getCallback();
            xVar.getClass();
            try {
                xVar.f1865d = true;
                if (callback.dispatchKeyEvent(keyEvent)) {
                    return true;
                }
            } finally {
                xVar.f1865d = false;
            }
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getAction() == 0) {
            if (keyCode == 4) {
                this.f1703N = (keyEvent.getFlags() & 128) != 0;
            } else if (keyCode == 82) {
                if (keyEvent.getRepeatCount() != 0) {
                    return true;
                }
                C0121B c0121bA = A(0);
                if (c0121bA.f1683m) {
                    return true;
                }
                H(c0121bA, keyEvent);
                return true;
            }
        } else if (keyCode != 4) {
            if (keyCode == 82) {
                if (this.f1733u != null) {
                    return true;
                }
                C0121B c0121bA2 = A(0);
                InterfaceC0217l0 interfaceC0217l0 = this.f1730r;
                Context context = this.f1723k;
                if (interfaceC0217l0 != null) {
                    ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC0217l0;
                    actionBarOverlayLayout.k();
                    Toolbar toolbar = ((e1) actionBarOverlayLayout.f1001e).f2413a;
                    if (toolbar.getVisibility() != 0 || (actionMenuView = toolbar.f1068a) == null || !actionMenuView.f1026s || ViewConfiguration.get(context).hasPermanentMenuKey()) {
                        boolean z2 = c0121bA2.f1683m;
                        if (z2 || c0121bA2.f1682l) {
                            t(c0121bA2, true);
                            zU = z2;
                        } else {
                            if (c0121bA2.f1681k) {
                                if (c0121bA2.f1685o) {
                                    c0121bA2.f1681k = false;
                                    zH = H(c0121bA2, keyEvent);
                                } else {
                                    zH = true;
                                }
                                if (zH) {
                                    F(c0121bA2, keyEvent);
                                    zU = true;
                                }
                            }
                            zU = false;
                        }
                    } else {
                        ActionBarOverlayLayout actionBarOverlayLayout2 = (ActionBarOverlayLayout) this.f1730r;
                        actionBarOverlayLayout2.k();
                        if (((e1) actionBarOverlayLayout2.f1001e).f2413a.o()) {
                            ActionBarOverlayLayout actionBarOverlayLayout3 = (ActionBarOverlayLayout) this.f1730r;
                            actionBarOverlayLayout3.k();
                            ActionMenuView actionMenuView2 = ((e1) actionBarOverlayLayout3.f1001e).f2413a.f1068a;
                            if (actionMenuView2 != null && (c0214k = actionMenuView2.f1027t) != null && c0214k.e()) {
                                zU = true;
                            }
                        } else if (!this.f1706Q && H(c0121bA2, keyEvent)) {
                            ActionBarOverlayLayout actionBarOverlayLayout4 = (ActionBarOverlayLayout) this.f1730r;
                            actionBarOverlayLayout4.k();
                            zU = ((e1) actionBarOverlayLayout4.f1001e).f2413a.u();
                        }
                        zU = false;
                    }
                }
                if (!zU) {
                    return true;
                }
                AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                if (audioManager != null) {
                    audioManager.playSoundEffect(0);
                    return true;
                }
                Log.w("AppCompatDelegate", "Couldn't get audio manager");
                return true;
            }
        } else if (E()) {
            return true;
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void w(int i2) {
        C0121B c0121bA = A(i2);
        if (c0121bA.h != null) {
            Bundle bundle = new Bundle();
            c0121bA.h.t(bundle);
            if (bundle.size() > 0) {
                c0121bA.f1686p = bundle;
            }
            c0121bA.h.w();
            c0121bA.h.clear();
        }
        c0121bA.f1685o = true;
        c0121bA.f1684n = true;
        if ((i2 == 108 || i2 == 0) && this.f1730r != null) {
            C0121B c0121bA2 = A(0);
            c0121bA2.f1681k = false;
            H(c0121bA2, null);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void x() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ViewGroup viewGroup;
        int i2 = 1;
        int i3 = 0;
        if (this.f1738z) {
            return;
        }
        int[] iArr = AbstractC0113a.f1641j;
        Context context = this.f1723k;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(117)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(126, false)) {
            g(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(117, false)) {
            g(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(118, false)) {
            g(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(119, false)) {
            g(10);
        }
        this.f1698I = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        y();
        this.f1724l.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (this.f1699J) {
            viewGroup = this.f1697H ? (ViewGroup) layoutInflaterFrom.inflate(com.qyi.app.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(com.qyi.app.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.f1698I) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(com.qyi.app.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.f1696G = false;
            this.f1695F = false;
        } else if (this.f1695F) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(com.qyi.app.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new C0164d(context, typedValue.resourceId) : context).inflate(com.qyi.app.R.layout.abc_screen_toolbar, (ViewGroup) null);
            InterfaceC0217l0 interfaceC0217l0 = (InterfaceC0217l0) viewGroup.findViewById(com.qyi.app.R.id.decor_content_parent);
            this.f1730r = interfaceC0217l0;
            interfaceC0217l0.setWindowCallback(this.f1724l.getCallback());
            if (this.f1696G) {
                ((ActionBarOverlayLayout) this.f1730r).j(109);
            }
            if (this.f1693D) {
                ((ActionBarOverlayLayout) this.f1730r).j(2);
            }
            if (this.f1694E) {
                ((ActionBarOverlayLayout) this.f1730r).j(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f1695F + ", windowActionBarOverlay: " + this.f1696G + ", android:windowIsFloating: " + this.f1698I + ", windowActionModeOverlay: " + this.f1697H + ", windowNoTitle: " + this.f1699J + " }");
        }
        s sVar = new s(this, i3);
        WeakHashMap weakHashMap = V.f20a;
        A.K.u(viewGroup, sVar);
        if (this.f1730r == null) {
            this.f1691B = (TextView) viewGroup.findViewById(com.qyi.app.R.id.title);
        }
        boolean z2 = m1.f2497a;
        try {
            Method method = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(viewGroup, null);
        } catch (IllegalAccessException e2) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e2);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e3) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e3);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.qyi.app.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f1724l.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f1724l.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new s(this, i2));
        this.f1690A = viewGroup;
        Object obj = this.f1722j;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.f1729q;
        if (!TextUtils.isEmpty(title)) {
            InterfaceC0217l0 interfaceC0217l02 = this.f1730r;
            if (interfaceC0217l02 != null) {
                interfaceC0217l02.setWindowTitle(title);
            } else {
                AbstractC0123a abstractC0123a = this.f1727o;
                if (abstractC0123a != null) {
                    abstractC0123a.n(title);
                } else {
                    TextView textView = this.f1691B;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.f1690A.findViewById(R.id.content);
        View decorView = this.f1724l.getDecorView();
        contentFrameLayout2.f1044g.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        typedArrayObtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(122)) {
            typedArrayObtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(123)) {
            typedArrayObtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(120)) {
            typedArrayObtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(121)) {
            typedArrayObtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.f1738z = true;
        C0121B c0121bA = A(0);
        if (this.f1706Q || c0121bA.h != null) {
            return;
        }
        C(108);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void y() {
        if (this.f1724l == null) {
            Object obj = this.f1722j;
            if (obj instanceof Activity) {
                p(((Activity) obj).getWindow());
            }
        }
        if (this.f1724l == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final z z(Context context) {
        if (this.f1711W == null) {
            if (E.h.f126f == null) {
                Context applicationContext = context.getApplicationContext();
                LocationManager locationManager = (LocationManager) applicationContext.getSystemService("location");
                E.h hVar = new E.h();
                hVar.f129e = new L();
                hVar.f127c = applicationContext;
                hVar.f128d = locationManager;
                E.h.f126f = hVar;
            }
            this.f1711W = new y(this, E.h.f126f);
        }
        return this.f1711W;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
