package k;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import i.InterfaceC0163c;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class Z0 implements j.y {

    /* renamed from: a, reason: collision with root package name */
    public j.m f2389a;

    /* renamed from: b, reason: collision with root package name */
    public j.o f2390b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Toolbar f2391c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Z0(Toolbar toolbar) {
        this.f2391c = toolbar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.y
    public final void c() {
        if (this.f2390b != null) {
            j.m mVar = this.f2389a;
            if (mVar != null) {
                int size = mVar.f2187f.size();
                for (int i2 = 0; i2 < size; i2++) {
                    if (this.f2389a.getItem(i2) == this.f2390b) {
                        return;
                    }
                }
            }
            d(this.f2390b);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.y
    public final boolean d(j.o oVar) {
        Toolbar toolbar = this.f2391c;
        KeyEvent.Callback callback = toolbar.f1075i;
        if (callback instanceof InterfaceC0163c) {
            ((j.q) ((InterfaceC0163c) callback)).f2239a.onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.f1075i);
        toolbar.removeView(toolbar.h);
        toolbar.f1075i = null;
        ArrayList arrayList = toolbar.f1052E;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.f2390b = null;
        toolbar.requestLayout();
        oVar.f2210C = false;
        oVar.f2223n.p(false);
        toolbar.v();
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.y
    public final void f(Context context, j.m mVar) {
        j.o oVar;
        j.m mVar2 = this.f2389a;
        if (mVar2 != null && (oVar = this.f2390b) != null) {
            mVar2.d(oVar);
        }
        this.f2389a = mVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.y
    public final boolean g() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.y
    public final boolean j(j.E e2) {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.y
    public final boolean k(j.o oVar) {
        Toolbar toolbar = this.f2391c;
        toolbar.c();
        ViewParent parent = toolbar.h.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.h);
            }
            toolbar.addView(toolbar.h);
        }
        View actionView = oVar.getActionView();
        toolbar.f1075i = actionView;
        this.f2390b = oVar;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.f1075i);
            }
            a1 a1VarH = Toolbar.h();
            a1VarH.f2395a = (toolbar.f1080n & 112) | 8388611;
            a1VarH.f2396b = 2;
            toolbar.f1075i.setLayoutParams(a1VarH);
            toolbar.addView(toolbar.f1075i);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((a1) childAt.getLayoutParams()).f2396b != 2 && childAt != toolbar.f1068a) {
                toolbar.removeViewAt(childCount);
                toolbar.f1052E.add(childAt);
            }
        }
        toolbar.requestLayout();
        oVar.f2210C = true;
        oVar.f2223n.p(false);
        KeyEvent.Callback callback = toolbar.f1075i;
        if (callback instanceof InterfaceC0163c) {
            ((j.q) ((InterfaceC0163c) callback)).f2239a.onActionViewExpanded();
        }
        toolbar.v();
        return true;
    }

    @Override // j.y
    public final void a(j.m mVar, boolean z2) {
    }
}
