package j;

import A.C0003d;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.qyi.app.R;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import k.C0192C;
import k.C0232t0;
import k.I0;
import k.J0;
import k.L0;

/* loaded from: classes.dex */
public final class g extends u implements View.OnKeyListener, PopupWindow.OnDismissListener {

    /* renamed from: A, reason: collision with root package name */
    public boolean f2142A;

    /* renamed from: b, reason: collision with root package name */
    public final Context f2143b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2144c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2145d;

    /* renamed from: e, reason: collision with root package name */
    public final int f2146e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f2147f;

    /* renamed from: g, reason: collision with root package name */
    public final Handler f2148g;

    /* renamed from: j, reason: collision with root package name */
    public final ViewTreeObserverOnGlobalLayoutListenerC0186d f2150j;

    /* renamed from: k, reason: collision with root package name */
    public final ViewOnAttachStateChangeListenerC0187e f2151k;

    /* renamed from: o, reason: collision with root package name */
    public View f2155o;

    /* renamed from: p, reason: collision with root package name */
    public View f2156p;

    /* renamed from: q, reason: collision with root package name */
    public int f2157q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f2158r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f2159s;

    /* renamed from: t, reason: collision with root package name */
    public int f2160t;

    /* renamed from: u, reason: collision with root package name */
    public int f2161u;

    /* renamed from: w, reason: collision with root package name */
    public boolean f2163w;

    /* renamed from: x, reason: collision with root package name */
    public x f2164x;

    /* renamed from: y, reason: collision with root package name */
    public ViewTreeObserver f2165y;

    /* renamed from: z, reason: collision with root package name */
    public PopupWindow.OnDismissListener f2166z;
    public final ArrayList h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f2149i = new ArrayList();

    /* renamed from: l, reason: collision with root package name */
    public final C0003d f2152l = new C0003d(16, this);

    /* renamed from: m, reason: collision with root package name */
    public int f2153m = 0;

    /* renamed from: n, reason: collision with root package name */
    public int f2154n = 0;

    /* renamed from: v, reason: collision with root package name */
    public boolean f2162v = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public g(Context context, View view, int i2, int i3, boolean z2) {
        int i4 = 0;
        this.f2150j = new ViewTreeObserverOnGlobalLayoutListenerC0186d(i4, this);
        this.f2151k = new ViewOnAttachStateChangeListenerC0187e(this, i4);
        this.f2143b = context;
        this.f2155o = view;
        this.f2145d = i2;
        this.f2146e = i3;
        this.f2147f = z2;
        this.f2157q = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.f2144c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f2148g = new Handler();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.y
    public final void a(m mVar, boolean z2) {
        ArrayList arrayList = this.f2149i;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (mVar == ((f) arrayList.get(i2)).f2140b) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0) {
            return;
        }
        int i3 = i2 + 1;
        if (i3 < arrayList.size()) {
            ((f) arrayList.get(i3)).f2140b.c(false);
        }
        f fVar = (f) arrayList.remove(i2);
        fVar.f2140b.r(this);
        boolean z3 = this.f2142A;
        L0 l02 = fVar.f2139a;
        if (z3) {
            I0.b(l02.f2306y, null);
            l02.f2306y.setAnimationStyle(0);
        }
        l02.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.f2157q = ((f) arrayList.get(size2 - 1)).f2141c;
        } else {
            this.f2157q = this.f2155o.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z2) {
                ((f) arrayList.get(0)).f2140b.c(false);
                return;
            }
            return;
        }
        dismiss();
        x xVar = this.f2164x;
        if (xVar != null) {
            xVar.a(mVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.f2165y;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f2165y.removeGlobalOnLayoutListener(this.f2150j);
            }
            this.f2165y = null;
        }
        this.f2156p.removeOnAttachStateChangeListener(this.f2151k);
        this.f2166z.onDismiss();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.C
    public final boolean b() {
        ArrayList arrayList = this.f2149i;
        return arrayList.size() > 0 && ((f) arrayList.get(0)).f2139a.f2306y.isShowing();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:9:0x0029 */
    @Override // j.y
    public final void c() {
        Iterator it = this.f2149i.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((f) it.next()).f2139a.f2285c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((j) adapter).notifyDataSetChanged();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.C
    public final void dismiss() {
        ArrayList arrayList = this.f2149i;
        int size = arrayList.size();
        if (size > 0) {
            f[] fVarArr = (f[]) arrayList.toArray(new f[size]);
            for (int i2 = size - 1; i2 >= 0; i2--) {
                f fVar = fVarArr[i2];
                if (fVar.f2139a.f2306y.isShowing()) {
                    fVar.f2139a.dismiss();
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.C
    public final C0232t0 e() {
        ArrayList arrayList = this.f2149i;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((f) arrayList.get(arrayList.size() - 1)).f2139a.f2285c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.y
    public final boolean g() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.y
    public final void h(x xVar) {
        this.f2164x = xVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.C
    public final void i() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (b()) {
            return;
        }
        ArrayList arrayList = this.h;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            v((m) it.next());
        }
        arrayList.clear();
        View view = this.f2155o;
        this.f2156p = view;
        if (view != null) {
            boolean z2 = this.f2165y == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f2165y = viewTreeObserver;
            if (z2) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f2150j);
            }
            this.f2156p.addOnAttachStateChangeListener(this.f2151k);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.y
    public final boolean j(E e2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Iterator it = this.f2149i.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            if (e2 == fVar.f2140b) {
                fVar.f2139a.f2285c.requestFocus();
                return true;
            }
        }
        if (!e2.hasVisibleItems()) {
            return false;
        }
        l(e2);
        x xVar = this.f2164x;
        if (xVar != null) {
            xVar.c(e2);
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.u
    public final void l(m mVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        mVar.b(this, this.f2143b);
        if (b()) {
            v(mVar);
        } else {
            this.h.add(mVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.u
    public final void n(View view) {
        if (this.f2155o != view) {
            this.f2155o = view;
            this.f2154n = Gravity.getAbsoluteGravity(this.f2153m, view.getLayoutDirection());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.u
    public final void o(boolean z2) {
        this.f2162v = z2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        f fVar;
        ArrayList arrayList = this.f2149i;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                fVar = null;
                break;
            }
            fVar = (f) arrayList.get(i2);
            if (!fVar.f2139a.f2306y.isShowing()) {
                break;
            } else {
                i2++;
            }
        }
        if (fVar != null) {
            fVar.f2140b.c(false);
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
        if (this.f2153m != i2) {
            this.f2153m = i2;
            this.f2154n = Gravity.getAbsoluteGravity(i2, this.f2155o.getLayoutDirection());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.u
    public final void q(int i2) {
        this.f2158r = true;
        this.f2160t = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.u
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.f2166z = onDismissListener;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.u
    public final void s(boolean z2) {
        this.f2163w = z2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.u
    public final void t(int i2) {
        this.f2159s = true;
        this.f2161u = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(m mVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        f fVar;
        View childAt;
        int i2;
        int i3;
        int i4;
        int width;
        MenuItem item;
        j jVar;
        int headersCount;
        int firstVisiblePosition;
        Context context = this.f2143b;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        j jVar2 = new j(mVar, layoutInflaterFrom, this.f2147f, R.layout.abc_cascading_menu_item_layout);
        if (!b() && this.f2162v) {
            jVar2.f2177c = true;
        } else if (b()) {
            jVar2.f2177c = u.u(mVar);
        }
        int iM = u.m(jVar2, context, this.f2144c);
        L0 l02 = new L0(context, null, this.f2145d, this.f2146e);
        l02.f2324B = this.f2152l;
        l02.f2297p = this;
        l02.f2306y.setOnDismissListener(this);
        l02.f2296o = this.f2155o;
        l02.f2293l = this.f2154n;
        l02.f2305x = true;
        l02.f2306y.setFocusable(true);
        l02.f2306y.setInputMethodMode(2);
        l02.o(jVar2);
        l02.r(iM);
        l02.f2293l = this.f2154n;
        ArrayList arrayList = this.f2149i;
        if (arrayList.size() > 0) {
            fVar = (f) arrayList.get(arrayList.size() - 1);
            m mVar2 = fVar.f2140b;
            int size = mVar2.f2187f.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    item = null;
                    break;
                }
                item = mVar2.getItem(i5);
                if (item.hasSubMenu() && mVar == item.getSubMenu()) {
                    break;
                } else {
                    i5++;
                }
            }
            if (item == null) {
                childAt = null;
            } else {
                C0232t0 c0232t0 = fVar.f2139a.f2285c;
                ListAdapter adapter = c0232t0.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    jVar = (j) headerViewListAdapter.getWrappedAdapter();
                } else {
                    jVar = (j) adapter;
                    headersCount = 0;
                }
                int count = jVar.getCount();
                int i6 = 0;
                while (true) {
                    if (i6 >= count) {
                        i6 = -1;
                        break;
                    } else if (item == jVar.getItem(i6)) {
                        break;
                    } else {
                        i6++;
                    }
                }
                if (i6 != -1 && (firstVisiblePosition = (i6 + headersCount) - c0232t0.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < c0232t0.getChildCount()) {
                    childAt = c0232t0.getChildAt(firstVisiblePosition);
                }
            }
            if (childAt == null) {
                int i7 = Build.VERSION.SDK_INT;
                C0192C c0192c = l02.f2306y;
                if (i7 <= 28) {
                    Method method = L0.f2323C;
                    if (method != null) {
                        try {
                            method.invoke(c0192c, Boolean.FALSE);
                        } catch (Exception unused) {
                            Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                        }
                    }
                } else {
                    J0.a(c0192c, false);
                }
                I0.a(l02.f2306y, null);
                C0232t0 c0232t02 = ((f) arrayList.get(arrayList.size() - 1)).f2139a.f2285c;
                int[] iArr = new int[2];
                c0232t02.getLocationOnScreen(iArr);
                Rect rect = new Rect();
                this.f2156p.getWindowVisibleDisplayFrame(rect);
                if (this.f2157q == 1) {
                    i2 = (c0232t02.getWidth() + iArr[0]) + iM > rect.right ? 0 : 1;
                } else if (iArr[0] - iM < 0) {
                }
                boolean z2 = i2 == 1;
                this.f2157q = i2;
                if (Build.VERSION.SDK_INT >= 26) {
                    l02.f2296o = childAt;
                    i4 = 0;
                    i3 = 0;
                } else {
                    int[] iArr2 = new int[2];
                    this.f2155o.getLocationOnScreen(iArr2);
                    int[] iArr3 = new int[2];
                    childAt.getLocationOnScreen(iArr3);
                    if ((this.f2154n & 7) == 5) {
                        iArr2[0] = this.f2155o.getWidth() + iArr2[0];
                        iArr3[0] = childAt.getWidth() + iArr3[0];
                    }
                    i3 = iArr3[0] - iArr2[0];
                    i4 = iArr3[1] - iArr2[1];
                }
                if ((this.f2154n & 5) != 5) {
                    width = z2 ? i3 + childAt.getWidth() : i3 - iM;
                    l02.f2288f = width;
                    l02.f2292k = true;
                    l02.f2291j = true;
                    l02.m(i4);
                } else if (z2) {
                    width = i3 + iM;
                    l02.f2288f = width;
                    l02.f2292k = true;
                    l02.f2291j = true;
                    l02.m(i4);
                } else {
                    iM = childAt.getWidth();
                    l02.f2288f = width;
                    l02.f2292k = true;
                    l02.f2291j = true;
                    l02.m(i4);
                }
            } else {
                if (this.f2158r) {
                    l02.f2288f = this.f2160t;
                }
                if (this.f2159s) {
                    l02.m(this.f2161u);
                }
                Rect rect2 = this.f2246a;
                l02.f2304w = rect2 != null ? new Rect(rect2) : null;
            }
            arrayList.add(new f(l02, mVar, this.f2157q));
            l02.i();
            C0232t0 c0232t03 = l02.f2285c;
            c0232t03.setOnKeyListener(this);
            if (fVar == null || !this.f2163w || mVar.f2193m == null) {
                return;
            }
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) c0232t03, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(mVar.f2193m);
            c0232t03.addHeaderView(frameLayout, null, false);
            l02.i();
            return;
        }
        fVar = null;
        childAt = null;
        if (childAt == null) {
        }
        arrayList.add(new f(l02, mVar, this.f2157q));
        l02.i();
        C0232t0 c0232t032 = l02.f2285c;
        c0232t032.setOnKeyListener(this);
        if (fVar == null) {
        }
    }
}
