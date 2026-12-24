package g;

import A.C0003d;
import A.V;
import A.c0;
import android.R;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import f.AbstractC0113a;
import g0.C0149l;
import i.AbstractC0162b;
import i.C0170j;
import i.InterfaceC0161a;
import java.util.ArrayList;
import java.util.WeakHashMap;
import k.InterfaceC0200d;
import k.InterfaceC0219m0;
import k.Z0;
import k.e1;

/* loaded from: classes.dex */
public final class O extends AbstractC0123a implements InterfaceC0200d {

    /* renamed from: y, reason: collision with root package name */
    public static final AccelerateInterpolator f1773y = new AccelerateInterpolator();

    /* renamed from: z, reason: collision with root package name */
    public static final DecelerateInterpolator f1774z = new DecelerateInterpolator();

    /* renamed from: a, reason: collision with root package name */
    public Context f1775a;

    /* renamed from: b, reason: collision with root package name */
    public Context f1776b;

    /* renamed from: c, reason: collision with root package name */
    public ActionBarOverlayLayout f1777c;

    /* renamed from: d, reason: collision with root package name */
    public ActionBarContainer f1778d;

    /* renamed from: e, reason: collision with root package name */
    public InterfaceC0219m0 f1779e;

    /* renamed from: f, reason: collision with root package name */
    public ActionBarContextView f1780f;

    /* renamed from: g, reason: collision with root package name */
    public final View f1781g;
    public boolean h;

    /* renamed from: i, reason: collision with root package name */
    public N f1782i;

    /* renamed from: j, reason: collision with root package name */
    public N f1783j;

    /* renamed from: k, reason: collision with root package name */
    public InterfaceC0161a f1784k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f1785l;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f1786m;

    /* renamed from: n, reason: collision with root package name */
    public int f1787n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f1788o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f1789p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f1790q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f1791r;

    /* renamed from: s, reason: collision with root package name */
    public i.k f1792s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f1793t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f1794u;

    /* renamed from: v, reason: collision with root package name */
    public final M f1795v;

    /* renamed from: w, reason: collision with root package name */
    public final M f1796w;

    /* renamed from: x, reason: collision with root package name */
    public final C0003d f1797x;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public O(Activity activity, boolean z2) {
        new ArrayList();
        this.f1786m = new ArrayList();
        this.f1787n = 0;
        this.f1788o = true;
        this.f1791r = true;
        this.f1795v = new M(this, 0);
        this.f1796w = new M(this, 1);
        this.f1797x = new C0003d(15, this);
        View decorView = activity.getWindow().getDecorView();
        q(decorView);
        if (z2) {
            return;
        }
        this.f1781g = decorView.findViewById(R.id.content);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g.AbstractC0123a
    public final boolean b() {
        Z0 z02;
        InterfaceC0219m0 interfaceC0219m0 = this.f1779e;
        if (interfaceC0219m0 == null || (z02 = ((e1) interfaceC0219m0).f2413a.f1060M) == null || z02.f2390b == null) {
            return false;
        }
        Z0 z03 = ((e1) interfaceC0219m0).f2413a.f1060M;
        j.o oVar = z03 == null ? null : z03.f2390b;
        if (oVar == null) {
            return true;
        }
        oVar.collapseActionView();
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g.AbstractC0123a
    public final void c(boolean z2) {
        if (z2 == this.f1785l) {
            return;
        }
        this.f1785l = z2;
        ArrayList arrayList = this.f1786m;
        if (arrayList.size() <= 0) {
            return;
        }
        I0.a.d(arrayList.get(0));
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g.AbstractC0123a
    public final int d() {
        return ((e1) this.f1779e).f2414b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g.AbstractC0123a
    public final Context e() {
        if (this.f1776b == null) {
            TypedValue typedValue = new TypedValue();
            this.f1775a.getTheme().resolveAttribute(com.qyi.app.R.attr.actionBarWidgetTheme, typedValue, true);
            int i2 = typedValue.resourceId;
            if (i2 != 0) {
                this.f1776b = new ContextThemeWrapper(this.f1775a, i2);
            } else {
                this.f1776b = this.f1775a;
            }
        }
        return this.f1776b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g.AbstractC0123a
    public final void g() {
        r(this.f1775a.getResources().getBoolean(com.qyi.app.R.bool.abc_action_bar_embed_tabs));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g.AbstractC0123a
    public final boolean i(int i2, KeyEvent keyEvent) {
        j.m mVar;
        N n2 = this.f1782i;
        if (n2 == null || (mVar = n2.f1769d) == null) {
            return false;
        }
        mVar.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return mVar.performShortcut(i2, keyEvent, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g.AbstractC0123a
    public final void l(boolean z2) {
        if (this.h) {
            return;
        }
        int i2 = z2 ? 4 : 0;
        e1 e1Var = (e1) this.f1779e;
        int i3 = e1Var.f2414b;
        this.h = true;
        e1Var.a((i2 & 4) | (i3 & (-5)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g.AbstractC0123a
    public final void m(boolean z2) {
        i.k kVar;
        this.f1793t = z2;
        if (z2 || (kVar = this.f1792s) == null) {
            return;
        }
        kVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g.AbstractC0123a
    public final void n(CharSequence charSequence) {
        e1 e1Var = (e1) this.f1779e;
        if (e1Var.f2419g) {
            return;
        }
        e1Var.h = charSequence;
        if ((e1Var.f2414b & 8) != 0) {
            Toolbar toolbar = e1Var.f2413a;
            toolbar.setTitle(charSequence);
            if (e1Var.f2419g) {
                V.i(toolbar.getRootView(), charSequence);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g.AbstractC0123a
    public final AbstractC0162b o(C0149l c0149l) {
        N n2 = this.f1782i;
        if (n2 != null) {
            n2.a();
        }
        this.f1777c.setHideOnContentScrollEnabled(false);
        this.f1780f.e();
        N n3 = new N(this, this.f1780f.getContext(), c0149l);
        j.m mVar = n3.f1769d;
        mVar.w();
        try {
            if (!n3.f1770e.c(n3, mVar)) {
                return null;
            }
            this.f1782i = n3;
            n3.g();
            this.f1780f.c(n3);
            p(true);
            return n3;
        } finally {
            mVar.v();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void p(boolean z2) {
        c0 c0VarI;
        c0 c0VarI2;
        if (z2) {
            if (!this.f1790q) {
                this.f1790q = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.f1777c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                s(false);
            }
        } else if (this.f1790q) {
            this.f1790q = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f1777c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            s(false);
        }
        if (!this.f1778d.isLaidOut()) {
            if (z2) {
                ((e1) this.f1779e).f2413a.setVisibility(4);
                this.f1780f.setVisibility(0);
                return;
            } else {
                ((e1) this.f1779e).f2413a.setVisibility(0);
                this.f1780f.setVisibility(8);
                return;
            }
        }
        if (z2) {
            e1 e1Var = (e1) this.f1779e;
            c0VarI = V.a(e1Var.f2413a);
            c0VarI.a(0.0f);
            c0VarI.c(100L);
            c0VarI.d(new C0170j(e1Var, 4));
            c0VarI2 = this.f1780f.i(0, 200L);
        } else {
            e1 e1Var2 = (e1) this.f1779e;
            c0 c0VarA = V.a(e1Var2.f2413a);
            c0VarA.a(1.0f);
            c0VarA.c(200L);
            c0VarA.d(new C0170j(e1Var2, 0));
            c0VarI = this.f1780f.i(8, 100L);
            c0VarI2 = c0VarA;
        }
        i.k kVar = new i.k();
        ArrayList arrayList = kVar.f2061a;
        arrayList.add(c0VarI);
        View view = (View) c0VarI.f33a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) c0VarI2.f33a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(c0VarI2);
        kVar.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void q(View view) {
        InterfaceC0219m0 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(com.qyi.app.R.id.decor_content_parent);
        this.f1777c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(com.qyi.app.R.id.action_bar);
        if (callbackFindViewById instanceof InterfaceC0219m0) {
            wrapper = (InterfaceC0219m0) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById != null ? callbackFindViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) callbackFindViewById).getWrapper();
        }
        this.f1779e = wrapper;
        this.f1780f = (ActionBarContextView) view.findViewById(com.qyi.app.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(com.qyi.app.R.id.action_bar_container);
        this.f1778d = actionBarContainer;
        InterfaceC0219m0 interfaceC0219m0 = this.f1779e;
        if (interfaceC0219m0 == null || this.f1780f == null || actionBarContainer == null) {
            throw new IllegalStateException(O.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
        }
        Context context = ((e1) interfaceC0219m0).f2413a.getContext();
        this.f1775a = context;
        if ((((e1) this.f1779e).f2414b & 4) != 0) {
            this.h = true;
        }
        int i2 = context.getApplicationInfo().targetSdkVersion;
        this.f1779e.getClass();
        r(context.getResources().getBoolean(com.qyi.app.R.bool.abc_action_bar_embed_tabs));
        TypedArray typedArrayObtainStyledAttributes = this.f1775a.obtainStyledAttributes(null, AbstractC0113a.f1633a, com.qyi.app.R.attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f1777c;
            if (!actionBarOverlayLayout2.f1003g) {
                throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
            this.f1794u = true;
            actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.f1778d;
            WeakHashMap weakHashMap = V.f20a;
            A.K.s(actionBarContainer2, dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void r(boolean z2) {
        if (z2) {
            this.f1778d.setTabContainer(null);
            ((e1) this.f1779e).getClass();
        } else {
            ((e1) this.f1779e).getClass();
            this.f1778d.setTabContainer(null);
        }
        this.f1779e.getClass();
        ((e1) this.f1779e).f2413a.setCollapsible(false);
        this.f1777c.setHasNonEmbeddedTabs(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void s(boolean z2) {
        boolean z3 = this.f1790q || !this.f1789p;
        View view = this.f1781g;
        final C0003d c0003d = this.f1797x;
        if (!z3) {
            if (this.f1791r) {
                this.f1791r = false;
                i.k kVar = this.f1792s;
                if (kVar != null) {
                    kVar.a();
                }
                int i2 = this.f1787n;
                M m2 = this.f1795v;
                if (i2 != 0 || (!this.f1793t && !z2)) {
                    m2.a();
                    return;
                }
                this.f1778d.setAlpha(1.0f);
                this.f1778d.setTransitioning(true);
                i.k kVar2 = new i.k();
                float f2 = -this.f1778d.getHeight();
                if (z2) {
                    this.f1778d.getLocationInWindow(new int[]{0, 0});
                    f2 -= r12[1];
                }
                c0 c0VarA = V.a(this.f1778d);
                c0VarA.e(f2);
                final View view2 = (View) c0VarA.f33a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(c0003d != null ? new ValueAnimator.AnimatorUpdateListener(view2) { // from class: A.a0
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            ((View) ((g.O) this.f27a.f35b).f1778d.getParent()).invalidate();
                        }
                    } : null);
                }
                boolean z4 = kVar2.f2065e;
                ArrayList arrayList = kVar2.f2061a;
                if (!z4) {
                    arrayList.add(c0VarA);
                }
                if (this.f1788o && view != null) {
                    c0 c0VarA2 = V.a(view);
                    c0VarA2.e(f2);
                    if (!kVar2.f2065e) {
                        arrayList.add(c0VarA2);
                    }
                }
                AccelerateInterpolator accelerateInterpolator = f1773y;
                boolean z5 = kVar2.f2065e;
                if (!z5) {
                    kVar2.f2063c = accelerateInterpolator;
                }
                if (!z5) {
                    kVar2.f2062b = 250L;
                }
                if (!z5) {
                    kVar2.f2064d = m2;
                }
                this.f1792s = kVar2;
                kVar2.b();
                return;
            }
            return;
        }
        if (this.f1791r) {
            return;
        }
        this.f1791r = true;
        i.k kVar3 = this.f1792s;
        if (kVar3 != null) {
            kVar3.a();
        }
        this.f1778d.setVisibility(0);
        int i3 = this.f1787n;
        M m3 = this.f1796w;
        if (i3 == 0 && (this.f1793t || z2)) {
            this.f1778d.setTranslationY(0.0f);
            float f3 = -this.f1778d.getHeight();
            if (z2) {
                this.f1778d.getLocationInWindow(new int[]{0, 0});
                f3 -= r12[1];
            }
            this.f1778d.setTranslationY(f3);
            i.k kVar4 = new i.k();
            c0 c0VarA3 = V.a(this.f1778d);
            c0VarA3.e(0.0f);
            final View view3 = (View) c0VarA3.f33a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(c0003d != null ? new ValueAnimator.AnimatorUpdateListener(view3) { // from class: A.a0
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        ((View) ((g.O) this.f27a.f35b).f1778d.getParent()).invalidate();
                    }
                } : null);
            }
            boolean z6 = kVar4.f2065e;
            ArrayList arrayList2 = kVar4.f2061a;
            if (!z6) {
                arrayList2.add(c0VarA3);
            }
            if (this.f1788o && view != null) {
                view.setTranslationY(f3);
                c0 c0VarA4 = V.a(view);
                c0VarA4.e(0.0f);
                if (!kVar4.f2065e) {
                    arrayList2.add(c0VarA4);
                }
            }
            DecelerateInterpolator decelerateInterpolator = f1774z;
            boolean z7 = kVar4.f2065e;
            if (!z7) {
                kVar4.f2063c = decelerateInterpolator;
            }
            if (!z7) {
                kVar4.f2062b = 250L;
            }
            if (!z7) {
                kVar4.f2064d = m3;
            }
            this.f1792s = kVar4;
            kVar4.b();
        } else {
            this.f1778d.setAlpha(1.0f);
            this.f1778d.setTranslationY(0.0f);
            if (this.f1788o && view != null) {
                view.setTranslationY(0.0f);
            }
            m3.a();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f1777c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = V.f20a;
            A.I.c(actionBarOverlayLayout);
        }
    }

    public O(Dialog dialog) {
        new ArrayList();
        this.f1786m = new ArrayList();
        this.f1787n = 0;
        this.f1788o = true;
        this.f1791r = true;
        this.f1795v = new M(this, 0);
        this.f1796w = new M(this, 1);
        this.f1797x = new C0003d(15, this);
        q(dialog.getWindow().getDecorView());
    }
}
