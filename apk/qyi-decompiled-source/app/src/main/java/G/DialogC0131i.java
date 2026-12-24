package g;

import A.InterfaceC0012m;
import A.V;
import a.AbstractC0052a;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.AbstractC0075o;
import androidx.lifecycle.C0081v;
import androidx.lifecycle.EnumC0073m;
import androidx.lifecycle.InterfaceC0079t;
import com.qyi.app.R;
import i.AbstractC0162b;
import i.InterfaceC0161a;
import java.lang.reflect.InvocationTargetException;
import java.util.WeakHashMap;

/* renamed from: g.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class DialogC0131i extends Dialog implements DialogInterface, InterfaceC0134l, InterfaceC0079t, Q.g {

    /* renamed from: a, reason: collision with root package name */
    public C0081v f1835a;

    /* renamed from: b, reason: collision with root package name */
    public final Q.f f1836b;

    /* renamed from: c, reason: collision with root package name */
    public final androidx.activity.r f1837c;

    /* renamed from: d, reason: collision with root package name */
    public LayoutInflaterFactory2C0122C f1838d;

    /* renamed from: e, reason: collision with root package name */
    public final D f1839e;

    /* renamed from: f, reason: collision with root package name */
    public final C0130h f1840f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r2v4, types: [g.D] */
    public DialogC0131i(ContextThemeWrapper contextThemeWrapper, int i2) {
        int i3;
        int iH = h(contextThemeWrapper, i2);
        if (iH == 0) {
            TypedValue typedValue = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i3 = typedValue.resourceId;
        } else {
            i3 = iH;
        }
        super(contextThemeWrapper, i3);
        this.f1836b = new Q.f(this);
        this.f1837c = new androidx.activity.r(new androidx.activity.b(2, this));
        this.f1839e = new InterfaceC0012m() { // from class: g.D
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // A.InterfaceC0012m
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return this.f1739a.j(keyEvent);
            }
        };
        q qVarB = b();
        if (iH == 0) {
            TypedValue typedValue2 = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            iH = typedValue2.resourceId;
        }
        ((LayoutInflaterFactory2C0122C) qVarB).f1709T = iH;
        qVarB.d();
        this.f1840f = new C0130h(getContext(), this, getWindow());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(DialogC0131i dialogC0131i) {
        z0.i.e(dialogC0131i, "this$0");
        super.onBackPressed();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int h(Context context, int i2) {
        if (((i2 >>> 24) & 255) >= 1) {
            return i2;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        LayoutInflaterFactory2C0122C layoutInflaterFactory2C0122C = (LayoutInflaterFactory2C0122C) b();
        layoutInflaterFactory2C0122C.x();
        ((ViewGroup) layoutInflaterFactory2C0122C.f1690A.findViewById(android.R.id.content)).addView(view, layoutParams);
        layoutInflaterFactory2C0122C.f1725m.a(layoutInflaterFactory2C0122C.f1724l.getCallback());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final q b() {
        if (this.f1838d == null) {
            ExecutorC0137o executorC0137o = q.f1848a;
            this.f1838d = new LayoutInflaterFactory2C0122C(getContext(), getWindow(), this, this);
        }
        return this.f1838d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final C0081v c() {
        C0081v c0081v = this.f1835a;
        if (c0081v != null) {
            return c0081v;
        }
        C0081v c0081v2 = new C0081v(this);
        this.f1835a = c0081v2;
        return c0081v2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        View decorView = getWindow().getDecorView();
        z0.i.e(decorView, "<this>");
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        z0.i.e(decorView2, "<this>");
        decorView2.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View decorView3 = getWindow().getDecorView();
        z0.i.e(decorView3, "<this>");
        decorView3.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        b().e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return AbstractC0052a.i(this.f1839e, getWindow().getDecorView(), this, keyEvent);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            z0.i.d(onBackInvokedDispatcher, "onBackInvokedDispatcher");
            androidx.activity.r rVar = this.f1837c;
            rVar.getClass();
            rVar.f908e = onBackInvokedDispatcher;
            rVar.c();
        }
        this.f1836b.b(bundle);
        c().e(EnumC0073m.ON_CREATE);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(Bundle bundle) {
        b().a();
        e(bundle);
        b().d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Dialog
    public final View findViewById(int i2) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        LayoutInflaterFactory2C0122C layoutInflaterFactory2C0122C = (LayoutInflaterFactory2C0122C) b();
        layoutInflaterFactory2C0122C.x();
        return layoutInflaterFactory2C0122C.f1724l.findViewById(i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g() {
        c().e(EnumC0073m.ON_DESTROY);
        this.f1835a = null;
        super.onStop();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.lifecycle.InterfaceC0079t
    public final AbstractC0075o getLifecycle() {
        return c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // Q.g
    public final Q.e getSavedStateRegistry() {
        return this.f1836b.f639b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(CharSequence charSequence) {
        super.setTitle(charSequence);
        b().m(charSequence);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        b().b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean j(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.f1837c.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        int i2;
        ListAdapter listAdapter;
        View viewFindViewById;
        f(bundle);
        C0130h c0130h = this.f1840f;
        c0130h.f1813b.setContentView(c0130h.f1828r);
        Window window = c0130h.f1814c;
        View viewFindViewById2 = window.findViewById(R.id.parentPanel);
        View viewFindViewById3 = viewFindViewById2.findViewById(R.id.topPanel);
        View viewFindViewById4 = viewFindViewById2.findViewById(R.id.contentPanel);
        View viewFindViewById5 = viewFindViewById2.findViewById(R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById2.findViewById(R.id.customPanel);
        window.setFlags(131072, 131072);
        viewGroup.setVisibility(8);
        View viewFindViewById6 = viewGroup.findViewById(R.id.topPanel);
        View viewFindViewById7 = viewGroup.findViewById(R.id.contentPanel);
        View viewFindViewById8 = viewGroup.findViewById(R.id.buttonPanel);
        ViewGroup viewGroupA = C0130h.a(viewFindViewById6, viewFindViewById3);
        ViewGroup viewGroupA2 = C0130h.a(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupA3 = C0130h.a(viewFindViewById8, viewFindViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(R.id.scrollView);
        c0130h.f1819i = nestedScrollView;
        nestedScrollView.setFocusable(false);
        c0130h.f1819i.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroupA2.findViewById(android.R.id.message);
        c0130h.f1824n = textView;
        if (textView != null) {
            textView.setVisibility(8);
            c0130h.f1819i.removeView(c0130h.f1824n);
            if (c0130h.f1816e != null) {
                ViewGroup viewGroup2 = (ViewGroup) c0130h.f1819i.getParent();
                int iIndexOfChild = viewGroup2.indexOfChild(c0130h.f1819i);
                viewGroup2.removeViewAt(iIndexOfChild);
                viewGroup2.addView(c0130h.f1816e, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
            } else {
                viewGroupA2.setVisibility(8);
            }
        }
        Button button = (Button) viewGroupA3.findViewById(android.R.id.button1);
        c0130h.f1817f = button;
        ViewOnClickListenerC0125c viewOnClickListenerC0125c = c0130h.f1834x;
        button.setOnClickListener(viewOnClickListenerC0125c);
        if (TextUtils.isEmpty(null)) {
            c0130h.f1817f.setVisibility(8);
            i2 = 0;
        } else {
            c0130h.f1817f.setText((CharSequence) null);
            c0130h.f1817f.setVisibility(0);
            i2 = 1;
        }
        Button button2 = (Button) viewGroupA3.findViewById(android.R.id.button2);
        c0130h.f1818g = button2;
        button2.setOnClickListener(viewOnClickListenerC0125c);
        if (TextUtils.isEmpty(null)) {
            c0130h.f1818g.setVisibility(8);
        } else {
            c0130h.f1818g.setText((CharSequence) null);
            c0130h.f1818g.setVisibility(0);
            i2 |= 2;
        }
        Button button3 = (Button) viewGroupA3.findViewById(android.R.id.button3);
        c0130h.h = button3;
        button3.setOnClickListener(viewOnClickListenerC0125c);
        if (TextUtils.isEmpty(null)) {
            c0130h.h.setVisibility(8);
        } else {
            c0130h.h.setText((CharSequence) null);
            c0130h.h.setVisibility(0);
            i2 |= 4;
        }
        TypedValue typedValue = new TypedValue();
        c0130h.f1812a.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            if (i2 == 1) {
                Button button4 = c0130h.f1817f;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button4.getLayoutParams();
                layoutParams.gravity = 1;
                layoutParams.weight = 0.5f;
                button4.setLayoutParams(layoutParams);
            } else if (i2 == 2) {
                Button button5 = c0130h.f1818g;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button5.getLayoutParams();
                layoutParams2.gravity = 1;
                layoutParams2.weight = 0.5f;
                button5.setLayoutParams(layoutParams2);
            } else if (i2 == 4) {
                Button button6 = c0130h.h;
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button6.getLayoutParams();
                layoutParams3.gravity = 1;
                layoutParams3.weight = 0.5f;
                button6.setLayoutParams(layoutParams3);
            }
        }
        if (i2 == 0) {
            viewGroupA3.setVisibility(8);
        }
        if (c0130h.f1825o != null) {
            viewGroupA.addView(c0130h.f1825o, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(R.id.title_template).setVisibility(8);
        } else {
            c0130h.f1822l = (ImageView) window.findViewById(android.R.id.icon);
            if ((!TextUtils.isEmpty(c0130h.f1815d)) && c0130h.f1832v) {
                TextView textView2 = (TextView) window.findViewById(R.id.alertTitle);
                c0130h.f1823m = textView2;
                textView2.setText(c0130h.f1815d);
                int i3 = c0130h.f1820j;
                if (i3 != 0) {
                    c0130h.f1822l.setImageResource(i3);
                } else {
                    Drawable drawable = c0130h.f1821k;
                    if (drawable != null) {
                        c0130h.f1822l.setImageDrawable(drawable);
                    } else {
                        c0130h.f1823m.setPadding(c0130h.f1822l.getPaddingLeft(), c0130h.f1822l.getPaddingTop(), c0130h.f1822l.getPaddingRight(), c0130h.f1822l.getPaddingBottom());
                        c0130h.f1822l.setVisibility(8);
                    }
                }
            } else {
                window.findViewById(R.id.title_template).setVisibility(8);
                c0130h.f1822l.setVisibility(8);
                viewGroupA.setVisibility(8);
            }
        }
        boolean z2 = viewGroup.getVisibility() != 8;
        int i4 = (viewGroupA == null || viewGroupA.getVisibility() == 8) ? 0 : 1;
        boolean z3 = viewGroupA3.getVisibility() != 8;
        if (!z3 && (viewFindViewById = viewGroupA2.findViewById(R.id.textSpacerNoButtons)) != null) {
            viewFindViewById.setVisibility(0);
        }
        if (i4 != 0) {
            NestedScrollView nestedScrollView2 = c0130h.f1819i;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            View viewFindViewById9 = c0130h.f1816e != null ? viewGroupA.findViewById(R.id.titleDividerNoCustom) : null;
            if (viewFindViewById9 != null) {
                viewFindViewById9.setVisibility(0);
            }
        } else {
            View viewFindViewById10 = viewGroupA2.findViewById(R.id.textSpacerNoTitle);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        }
        AlertController$RecycleListView alertController$RecycleListView = c0130h.f1816e;
        if (alertController$RecycleListView instanceof AlertController$RecycleListView) {
            alertController$RecycleListView.getClass();
            if (!z3 || i4 == 0) {
                alertController$RecycleListView.setPadding(alertController$RecycleListView.getPaddingLeft(), i4 != 0 ? alertController$RecycleListView.getPaddingTop() : alertController$RecycleListView.f935a, alertController$RecycleListView.getPaddingRight(), z3 ? alertController$RecycleListView.getPaddingBottom() : alertController$RecycleListView.f936b);
            }
        }
        if (!z2) {
            View view = c0130h.f1816e;
            if (view == null) {
                view = c0130h.f1819i;
            }
            if (view != null) {
                int i5 = (z3 ? 2 : 0) | i4;
                View viewFindViewById11 = window.findViewById(R.id.scrollIndicatorUp);
                View viewFindViewById12 = window.findViewById(R.id.scrollIndicatorDown);
                WeakHashMap weakHashMap = V.f20a;
                A.L.d(view, i5, 3);
                if (viewFindViewById11 != null) {
                    viewGroupA2.removeView(viewFindViewById11);
                }
                if (viewFindViewById12 != null) {
                    viewGroupA2.removeView(viewFindViewById12);
                }
            }
        }
        AlertController$RecycleListView alertController$RecycleListView2 = c0130h.f1816e;
        if (alertController$RecycleListView2 == null || (listAdapter = c0130h.f1826p) == null) {
            return;
        }
        alertController$RecycleListView2.setAdapter(listAdapter);
        int i6 = c0130h.f1827q;
        if (i6 > -1) {
            alertController$RecycleListView2.setItemChecked(i6, true);
            alertController$RecycleListView2.setSelection(i6);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f1840f.f1819i;
        if (nestedScrollView == null || !nestedScrollView.j(keyEvent)) {
            return super.onKeyDown(i2, keyEvent);
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i2, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f1840f.f1819i;
        if (nestedScrollView == null || !nestedScrollView.j(keyEvent)) {
            return super.onKeyUp(i2, keyEvent);
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        z0.i.d(bundleOnSaveInstanceState, "super.onSaveInstanceState()");
        this.f1836b.c(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        c().e(EnumC0073m.ON_RESUME);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Dialog
    public final void onStop() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        g();
        LayoutInflaterFactory2C0122C layoutInflaterFactory2C0122C = (LayoutInflaterFactory2C0122C) b();
        layoutInflaterFactory2C0122C.B();
        AbstractC0123a abstractC0123a = layoutInflaterFactory2C0122C.f1727o;
        if (abstractC0123a != null) {
            abstractC0123a.m(false);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g.InterfaceC0134l
    public final AbstractC0162b onWindowStartingSupportActionMode(InterfaceC0161a interfaceC0161a) {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Dialog
    public final void setContentView(int i2) {
        d();
        b().h(i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Dialog
    public final void setTitle(int i2) {
        super.setTitle(i2);
        b().m(getContext().getString(i2));
    }

    @Override // android.app.Dialog
    public final void setContentView(View view) {
        d();
        b().i(view);
    }

    @Override // android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        i(charSequence);
        C0130h c0130h = this.f1840f;
        c0130h.f1815d = charSequence;
        TextView textView = c0130h.f1823m;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        d();
        b().k(view, layoutParams);
    }

    @Override // g.InterfaceC0134l
    public final void onSupportActionModeFinished(AbstractC0162b abstractC0162b) {
    }

    @Override // g.InterfaceC0134l
    public final void onSupportActionModeStarted(AbstractC0162b abstractC0162b) {
    }
}
