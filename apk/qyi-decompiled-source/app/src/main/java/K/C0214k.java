package k;

import A.C0003d;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import com.qyi.app.R;
import j.InterfaceC0182A;
import java.util.ArrayList;

/* renamed from: k.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0214k implements j.y {

    /* renamed from: a, reason: collision with root package name */
    public final Context f2469a;

    /* renamed from: b, reason: collision with root package name */
    public Context f2470b;

    /* renamed from: c, reason: collision with root package name */
    public j.m f2471c;

    /* renamed from: d, reason: collision with root package name */
    public final LayoutInflater f2472d;

    /* renamed from: e, reason: collision with root package name */
    public j.x f2473e;
    public InterfaceC0182A h;

    /* renamed from: i, reason: collision with root package name */
    public C0212j f2476i;

    /* renamed from: j, reason: collision with root package name */
    public Drawable f2477j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f2478k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f2479l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2480m;

    /* renamed from: n, reason: collision with root package name */
    public int f2481n;

    /* renamed from: o, reason: collision with root package name */
    public int f2482o;

    /* renamed from: p, reason: collision with root package name */
    public int f2483p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f2484q;

    /* renamed from: s, reason: collision with root package name */
    public C0206g f2486s;

    /* renamed from: t, reason: collision with root package name */
    public C0206g f2487t;

    /* renamed from: u, reason: collision with root package name */
    public RunnableC0210i f2488u;

    /* renamed from: v, reason: collision with root package name */
    public C0208h f2489v;

    /* renamed from: f, reason: collision with root package name */
    public final int f2474f = R.layout.abc_action_menu_layout;

    /* renamed from: g, reason: collision with root package name */
    public final int f2475g = R.layout.abc_action_menu_item_layout;

    /* renamed from: r, reason: collision with root package name */
    public final SparseBooleanArray f2485r = new SparseBooleanArray();

    /* renamed from: w, reason: collision with root package name */
    public final C0003d f2490w = new C0003d(18, this);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0214k(Context context) {
        this.f2469a = context;
        this.f2472d = LayoutInflater.from(context);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.y
    public final void a(j.m mVar, boolean z2) {
        e();
        C0206g c0206g = this.f2487t;
        if (c0206g != null && c0206g.b()) {
            c0206g.f2256j.dismiss();
        }
        j.x xVar = this.f2473e;
        if (xVar != null) {
            xVar.a(mVar, z2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v4, types: [j.z] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    public final View b(j.o oVar, View view, ViewGroup viewGroup) {
        View actionView = oVar.getActionView();
        if (actionView == null || oVar.e()) {
            ActionMenuItemView actionMenuItemView = view instanceof j.z ? (j.z) view : (j.z) this.f2472d.inflate(this.f2475g, viewGroup, false);
            actionMenuItemView.c(oVar);
            ActionMenuItemView actionMenuItemView2 = actionMenuItemView;
            actionMenuItemView2.setItemInvoker((ActionMenuView) this.h);
            if (this.f2489v == null) {
                this.f2489v = new C0208h(this);
            }
            actionMenuItemView2.setPopupCallback(this.f2489v);
            actionView = actionMenuItemView;
        }
        actionView.setVisibility(oVar.f2210C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof C0218m)) {
            actionView.setLayoutParams(ActionMenuView.j(layoutParams));
        }
        return actionView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v1, resolved type: android.view.View */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // j.y
    public final void c() {
        int i2;
        ViewGroup viewGroup = (ViewGroup) this.h;
        ArrayList arrayList = null;
        boolean z2 = false;
        if (viewGroup != null) {
            j.m mVar = this.f2471c;
            if (mVar != null) {
                mVar.i();
                ArrayList arrayListL = this.f2471c.l();
                int size = arrayListL.size();
                i2 = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    j.o oVar = (j.o) arrayListL.get(i3);
                    if (oVar.f()) {
                        View childAt = viewGroup.getChildAt(i2);
                        j.o itemData = childAt instanceof j.z ? ((j.z) childAt).getItemData() : null;
                        View viewB = b(oVar, childAt, viewGroup);
                        if (oVar != itemData) {
                            viewB.setPressed(false);
                            viewB.jumpDrawablesToCurrentState();
                        }
                        if (viewB != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) viewB.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(viewB);
                            }
                            ((ViewGroup) this.h).addView(viewB, i2);
                        }
                        i2++;
                    }
                }
            } else {
                i2 = 0;
            }
            while (i2 < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i2) == this.f2476i) {
                    i2++;
                } else {
                    viewGroup.removeViewAt(i2);
                }
            }
        }
        ((View) this.h).requestLayout();
        j.m mVar2 = this.f2471c;
        if (mVar2 != null) {
            mVar2.i();
            ArrayList arrayList2 = mVar2.f2189i;
            int size2 = arrayList2.size();
            for (int i4 = 0; i4 < size2; i4++) {
                j.p pVar = ((j.o) arrayList2.get(i4)).f2208A;
            }
        }
        j.m mVar3 = this.f2471c;
        if (mVar3 != null) {
            mVar3.i();
            arrayList = mVar3.f2190j;
        }
        if (this.f2479l && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z2 = !((j.o) arrayList.get(0)).f2210C;
            } else if (size3 > 0) {
                z2 = true;
            }
        }
        if (z2) {
            if (this.f2476i == null) {
                this.f2476i = new C0212j(this, this.f2469a);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.f2476i.getParent();
            if (viewGroup3 != this.h) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.f2476i);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.h;
                C0212j c0212j = this.f2476i;
                actionMenuView.getClass();
                C0218m c0218mI = ActionMenuView.i();
                c0218mI.f2491a = true;
                actionMenuView.addView(c0212j, c0218mI);
            }
        } else {
            C0212j c0212j2 = this.f2476i;
            if (c0212j2 != null) {
                Object parent = c0212j2.getParent();
                Object obj = this.h;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f2476i);
                }
            }
        }
        ((ActionMenuView) this.h).setOverflowReserved(this.f2479l);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.y
    public final boolean d(j.o oVar) {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean e() {
        Object obj;
        RunnableC0210i runnableC0210i = this.f2488u;
        if (runnableC0210i != null && (obj = this.h) != null) {
            ((View) obj).removeCallbacks(runnableC0210i);
            this.f2488u = null;
            return true;
        }
        C0206g c0206g = this.f2486s;
        if (c0206g == null) {
            return false;
        }
        if (c0206g.b()) {
            c0206g.f2256j.dismiss();
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.y
    public final void f(Context context, j.m mVar) {
        this.f2470b = context;
        LayoutInflater.from(context);
        this.f2471c = mVar;
        Resources resources = context.getResources();
        if (!this.f2480m) {
            this.f2479l = true;
        }
        int i2 = 2;
        this.f2481n = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i3 = configuration.screenWidthDp;
        int i4 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i3 > 600 || ((i3 > 960 && i4 > 720) || (i3 > 720 && i4 > 960))) {
            i2 = 5;
        } else if (i3 >= 500 || ((i3 > 640 && i4 > 480) || (i3 > 480 && i4 > 640))) {
            i2 = 4;
        } else if (i3 >= 360) {
            i2 = 3;
        }
        this.f2483p = i2;
        int measuredWidth = this.f2481n;
        if (this.f2479l) {
            if (this.f2476i == null) {
                C0212j c0212j = new C0212j(this, this.f2469a);
                this.f2476i = c0212j;
                if (this.f2478k) {
                    c0212j.setImageDrawable(this.f2477j);
                    this.f2477j = null;
                    this.f2478k = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f2476i.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f2476i.getMeasuredWidth();
        } else {
            this.f2476i = null;
        }
        this.f2482o = measuredWidth;
        float f2 = resources.getDisplayMetrics().density;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.y
    public final boolean g() {
        int size;
        ArrayList arrayListL;
        int i2;
        boolean z2;
        j.m mVar = this.f2471c;
        if (mVar != null) {
            arrayListL = mVar.l();
            size = arrayListL.size();
        } else {
            size = 0;
            arrayListL = null;
        }
        int i3 = this.f2483p;
        int i4 = this.f2482o;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) this.h;
        int i5 = 0;
        boolean z3 = false;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i2 = 2;
            z2 = true;
            if (i5 >= size) {
                break;
            }
            j.o oVar = (j.o) arrayListL.get(i5);
            int i8 = oVar.f2234y;
            if ((i8 & 2) == 2) {
                i6++;
            } else if ((i8 & 1) == 1) {
                i7++;
            } else {
                z3 = true;
            }
            if (this.f2484q && oVar.f2210C) {
                i3 = 0;
            }
            i5++;
        }
        if (this.f2479l && (z3 || i7 + i6 > i3)) {
            i3--;
        }
        int i9 = i3 - i6;
        SparseBooleanArray sparseBooleanArray = this.f2485r;
        sparseBooleanArray.clear();
        int i10 = 0;
        int i11 = 0;
        while (i10 < size) {
            j.o oVar2 = (j.o) arrayListL.get(i10);
            int i12 = oVar2.f2234y;
            boolean z4 = (i12 & 2) == i2 ? z2 : false;
            int i13 = oVar2.f2212b;
            if (z4) {
                View viewB = b(oVar2, null, viewGroup);
                viewB.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewB.getMeasuredWidth();
                i4 -= measuredWidth;
                if (i11 == 0) {
                    i11 = measuredWidth;
                }
                if (i13 != 0) {
                    sparseBooleanArray.put(i13, z2);
                }
                oVar2.g(z2);
            } else if ((i12 & 1) == z2) {
                boolean z5 = sparseBooleanArray.get(i13);
                boolean z6 = ((i9 > 0 || z5) && i4 > 0) ? z2 : false;
                if (z6) {
                    View viewB2 = b(oVar2, null, viewGroup);
                    viewB2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    int measuredWidth2 = viewB2.getMeasuredWidth();
                    i4 -= measuredWidth2;
                    if (i11 == 0) {
                        i11 = measuredWidth2;
                    }
                    z6 &= i4 + i11 > 0;
                }
                if (z6 && i13 != 0) {
                    sparseBooleanArray.put(i13, true);
                } else if (z5) {
                    sparseBooleanArray.put(i13, false);
                    for (int i14 = 0; i14 < i10; i14++) {
                        j.o oVar3 = (j.o) arrayListL.get(i14);
                        if (oVar3.f2212b == i13) {
                            if (oVar3.f()) {
                                i9++;
                            }
                            oVar3.g(false);
                        }
                    }
                }
                if (z6) {
                    i9--;
                }
                oVar2.g(z6);
            } else {
                oVar2.g(false);
                i10++;
                i2 = 2;
                z2 = true;
            }
            i10++;
            i2 = 2;
            z2 = true;
        }
        return z2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.y
    public final void h(j.x xVar) {
        this.f2473e = xVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean i() {
        C0206g c0206g = this.f2486s;
        return c0206g != null && c0206g.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v1, resolved type: android.view.View */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // j.y
    public final boolean j(j.E e2) {
        boolean z2;
        if (!e2.hasVisibleItems()) {
            return false;
        }
        j.E e3 = e2;
        while (true) {
            j.m mVar = e3.f2117z;
            if (mVar == this.f2471c) {
                break;
            }
            e3 = (j.E) mVar;
        }
        ViewGroup viewGroup = (ViewGroup) this.h;
        View view = null;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 >= childCount) {
                    break;
                }
                View childAt = viewGroup.getChildAt(i2);
                if ((childAt instanceof j.z) && ((j.z) childAt).getItemData() == e3.f2116A) {
                    view = childAt;
                    break;
                }
                i2++;
            }
        }
        if (view == null) {
            return false;
        }
        e2.f2116A.getClass();
        int size = e2.f2187f.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                z2 = false;
                break;
            }
            MenuItem item = e2.getItem(i3);
            if (item.isVisible() && item.getIcon() != null) {
                z2 = true;
                break;
            }
            i3++;
        }
        C0206g c0206g = new C0206g(this, this.f2470b, e2, view);
        this.f2487t = c0206g;
        c0206g.h = z2;
        j.u uVar = c0206g.f2256j;
        if (uVar != null) {
            uVar.o(z2);
        }
        C0206g c0206g2 = this.f2487t;
        if (!c0206g2.b()) {
            if (c0206g2.f2253f == null) {
                throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
            }
            c0206g2.d(0, 0, false, false);
        }
        j.x xVar = this.f2473e;
        if (xVar != null) {
            xVar.c(e2);
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.y
    public final boolean k(j.o oVar) {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean l() {
        j.m mVar;
        if (!this.f2479l || i() || (mVar = this.f2471c) == null || this.h == null || this.f2488u != null) {
            return false;
        }
        mVar.i();
        if (mVar.f2190j.isEmpty()) {
            return false;
        }
        RunnableC0210i runnableC0210i = new RunnableC0210i(this, new C0206g(this, this.f2470b, this.f2471c, this.f2476i));
        this.f2488u = runnableC0210i;
        ((View) this.h).post(runnableC0210i);
        return true;
    }
}
