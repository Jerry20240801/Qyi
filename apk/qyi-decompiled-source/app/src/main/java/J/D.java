package j;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.qyi.app.R;
import k.C0232t0;
import k.L0;

/* loaded from: classes.dex */
public final class D extends u implements PopupWindow.OnDismissListener, View.OnKeyListener {

    /* renamed from: b, reason: collision with root package name */
    public final Context f2097b;

    /* renamed from: c, reason: collision with root package name */
    public final m f2098c;

    /* renamed from: d, reason: collision with root package name */
    public final j f2099d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f2100e;

    /* renamed from: f, reason: collision with root package name */
    public final int f2101f;

    /* renamed from: g, reason: collision with root package name */
    public final int f2102g;
    public final int h;

    /* renamed from: i, reason: collision with root package name */
    public final L0 f2103i;

    /* renamed from: j, reason: collision with root package name */
    public final ViewTreeObserverOnGlobalLayoutListenerC0186d f2104j;

    /* renamed from: k, reason: collision with root package name */
    public final ViewOnAttachStateChangeListenerC0187e f2105k;

    /* renamed from: l, reason: collision with root package name */
    public PopupWindow.OnDismissListener f2106l;

    /* renamed from: m, reason: collision with root package name */
    public View f2107m;

    /* renamed from: n, reason: collision with root package name */
    public View f2108n;

    /* renamed from: o, reason: collision with root package name */
    public x f2109o;

    /* renamed from: p, reason: collision with root package name */
    public ViewTreeObserver f2110p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f2111q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f2112r;

    /* renamed from: s, reason: collision with root package name */
    public int f2113s;

    /* renamed from: t, reason: collision with root package name */
    public int f2114t = 0;

    /* renamed from: u, reason: collision with root package name */
    public boolean f2115u;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public D(int i2, int i3, Context context, View view, m mVar, boolean z2) {
        int i4 = 1;
        this.f2104j = new ViewTreeObserverOnGlobalLayoutListenerC0186d(i4, this);
        this.f2105k = new ViewOnAttachStateChangeListenerC0187e(this, i4);
        this.f2097b = context;
        this.f2098c = mVar;
        this.f2100e = z2;
        this.f2099d = new j(mVar, LayoutInflater.from(context), z2, R.layout.abc_popup_menu_item_layout);
        this.f2102g = i2;
        this.h = i3;
        Resources resources = context.getResources();
        this.f2101f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f2107m = view;
        this.f2103i = new L0(context, null, i2, i3);
        mVar.b(this, context);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.y
    public final void a(m mVar, boolean z2) {
        if (mVar != this.f2098c) {
            return;
        }
        dismiss();
        x xVar = this.f2109o;
        if (xVar != null) {
            xVar.a(mVar, z2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.C
    public final boolean b() {
        return !this.f2111q && this.f2103i.f2306y.isShowing();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.y
    public final void c() {
        this.f2112r = false;
        j jVar = this.f2099d;
        if (jVar != null) {
            jVar.notifyDataSetChanged();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.C
    public final void dismiss() {
        if (b()) {
            this.f2103i.dismiss();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.C
    public final C0232t0 e() {
        return this.f2103i.f2285c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.y
    public final boolean g() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.y
    public final void h(x xVar) {
        this.f2109o = xVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.C
    public final void i() {
        View view;
        if (b()) {
            return;
        }
        if (this.f2111q || (view = this.f2107m) == null) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
        this.f2108n = view;
        L0 l02 = this.f2103i;
        l02.f2306y.setOnDismissListener(this);
        l02.f2297p = this;
        l02.f2305x = true;
        l02.f2306y.setFocusable(true);
        View view2 = this.f2108n;
        boolean z2 = this.f2110p == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f2110p = viewTreeObserver;
        if (z2) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f2104j);
        }
        view2.addOnAttachStateChangeListener(this.f2105k);
        l02.f2296o = view2;
        l02.f2293l = this.f2114t;
        boolean z3 = this.f2112r;
        Context context = this.f2097b;
        j jVar = this.f2099d;
        if (!z3) {
            this.f2113s = u.m(jVar, context, this.f2101f);
            this.f2112r = true;
        }
        l02.r(this.f2113s);
        l02.f2306y.setInputMethodMode(2);
        Rect rect = this.f2246a;
        l02.f2304w = rect != null ? new Rect(rect) : null;
        l02.i();
        C0232t0 c0232t0 = l02.f2285c;
        c0232t0.setOnKeyListener(this);
        if (this.f2115u) {
            m mVar = this.f2098c;
            if (mVar.f2193m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) c0232t0, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(mVar.f2193m);
                }
                frameLayout.setEnabled(false);
                c0232t0.addHeaderView(frameLayout, null, false);
            }
        }
        l02.o(jVar);
        l02.i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.y
    public final boolean j(E e2) {
        if (e2.hasVisibleItems()) {
            View view = this.f2108n;
            w wVar = new w(this.f2102g, this.h, this.f2097b, view, e2, this.f2100e);
            x xVar = this.f2109o;
            wVar.f2255i = xVar;
            u uVar = wVar.f2256j;
            if (uVar != null) {
                uVar.h(xVar);
            }
            boolean zU = u.u(e2);
            wVar.h = zU;
            u uVar2 = wVar.f2256j;
            if (uVar2 != null) {
                uVar2.o(zU);
            }
            wVar.f2257k = this.f2106l;
            this.f2106l = null;
            this.f2098c.c(false);
            L0 l02 = this.f2103i;
            int width = l02.f2288f;
            int iJ = l02.j();
            if ((Gravity.getAbsoluteGravity(this.f2114t, this.f2107m.getLayoutDirection()) & 7) == 5) {
                width += this.f2107m.getWidth();
            }
            if (!wVar.b()) {
                if (wVar.f2253f != null) {
                    wVar.d(width, iJ, true, true);
                }
            }
            x xVar2 = this.f2109o;
            if (xVar2 != null) {
                xVar2.c(e2);
            }
            return true;
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.u
    public final void n(View view) {
        this.f2107m = view;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.u
    public final void o(boolean z2) {
        this.f2099d.f2177c = z2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f2111q = true;
        this.f2098c.c(true);
        ViewTreeObserver viewTreeObserver = this.f2110p;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f2110p = this.f2108n.getViewTreeObserver();
            }
            this.f2110p.removeGlobalOnLayoutListener(this.f2104j);
            this.f2110p = null;
        }
        this.f2108n.removeOnAttachStateChangeListener(this.f2105k);
        PopupWindow.OnDismissListener onDismissListener = this.f2106l;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i2 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.u
    public final void p(int i2) {
        this.f2114t = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.u
    public final void q(int i2) {
        this.f2103i.f2288f = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.u
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.f2106l = onDismissListener;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.u
    public final void s(boolean z2) {
        this.f2115u = z2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.u
    public final void t(int i2) {
        this.f2103i.m(i2);
    }

    @Override // j.u
    public final void l(m mVar) {
    }
}
