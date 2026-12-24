package androidx.fragment.app;

import A.I;
import A.V;
import A.r0;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.qyi.app.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class j extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f1250a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f1251b;

    /* renamed from: c, reason: collision with root package name */
    public View.OnApplyWindowInsetsListener f1252c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f1253d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context, AttributeSet attributeSet, t tVar) {
        super(context, attributeSet);
        z0.i.e(context, "context");
        z0.i.e(attributeSet, "attrs");
        z0.i.e(tVar, "fm");
        this.f1250a = new ArrayList();
        this.f1251b = new ArrayList();
        this.f1253d = true;
        String classAttribute = attributeSet.getClassAttribute();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, J.a.f345b, 0, 0);
        classAttribute = classAttribute == null ? typedArrayObtainStyledAttributes.getString(0) : classAttribute;
        String string = typedArrayObtainStyledAttributes.getString(1);
        typedArrayObtainStyledAttributes.recycle();
        int id = getId();
        tVar.h();
        if (classAttribute == null) {
            Iterator it = tVar.f1275c.b().iterator();
            if (it.hasNext()) {
                I0.a.d(it.next());
                throw null;
            }
            return;
        }
        if (id != -1) {
            context.getClassLoader();
            tVar.f1291t.a(classAttribute);
            z0.i.d(null, "fm.fragmentFactory.insta…ontext.classLoader, name)");
            throw null;
        }
        throw new IllegalStateException("FragmentContainerView must have an android:id to add Fragment " + classAttribute + (string != null ? " with tag ".concat(string) : ""));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(View view) {
        if (this.f1251b.contains(view)) {
            this.f1250a.add(view);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        z0.i.e(view, "child");
        view.getTag(R.id.fragment_container_view_tag);
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.").toString());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        r0 r0VarC;
        z0.i.e(windowInsets, "insets");
        r0 r0VarC2 = r0.c(windowInsets, null);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.f1252c;
        if (onApplyWindowInsetsListener != null) {
            WindowInsets windowInsetsOnApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            z0.i.d(windowInsetsOnApplyWindowInsets, "onApplyWindowInsetsListe…lyWindowInsets(v, insets)");
            r0VarC = r0.c(windowInsetsOnApplyWindowInsets, null);
        } else {
            WeakHashMap weakHashMap = V.f20a;
            WindowInsets windowInsetsB = r0VarC2.b();
            if (windowInsetsB != null) {
                WindowInsets windowInsetsB2 = I.b(this, windowInsetsB);
                if (!windowInsetsB2.equals(windowInsetsB)) {
                    r0VarC2 = r0.c(windowInsetsB2, this);
                }
            }
            r0VarC = r0VarC2;
        }
        if (!r0VarC.f86a.i()) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                WeakHashMap weakHashMap2 = V.f20a;
                WindowInsets windowInsetsB3 = r0VarC.b();
                if (windowInsetsB3 != null) {
                    WindowInsets windowInsetsA = I.a(childAt, windowInsetsB3);
                    if (!windowInsetsA.equals(windowInsetsB3)) {
                        r0.c(windowInsetsA, childAt);
                    }
                }
            }
        }
        return windowInsets;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        z0.i.e(canvas, "canvas");
        if (this.f1253d) {
            Iterator it = this.f1250a.iterator();
            while (it.hasNext()) {
                super.drawChild(canvas, (View) it.next(), getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j2) {
        z0.i.e(canvas, "canvas");
        z0.i.e(view, "child");
        if (this.f1253d) {
            ArrayList arrayList = this.f1250a;
            if ((!arrayList.isEmpty()) && arrayList.contains(view)) {
                return false;
            }
        }
        return super.drawChild(canvas, view, j2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final void endViewTransition(View view) {
        z0.i.e(view, "view");
        this.f1251b.remove(view);
        if (this.f1250a.remove(view)) {
            this.f1253d = true;
        }
        super.endViewTransition(view);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final <F extends d> F getFragment() {
        i iVar;
        View view = this;
        while (view != null) {
            view.getTag(R.id.fragment_container_view_tag);
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        Context context = getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                iVar = null;
                break;
            }
            if (context instanceof i) {
                iVar = (i) context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (iVar != null) {
            t supportFragmentManager = iVar.getSupportFragmentManager();
            getId();
            supportFragmentManager.h();
            return null;
        }
        throw new IllegalStateException("View " + this + " is not within a subclass of FragmentActivity.");
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        z0.i.e(windowInsets, "insets");
        return windowInsets;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:3:0x0006 */
    @Override // android.view.ViewGroup
    public final void removeAllViewsInLayout() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                super.removeAllViewsInLayout();
                return;
            } else {
                View childAt = getChildAt(childCount);
                z0.i.d(childAt, "view");
                a(childAt);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        z0.i.e(view, "view");
        a(view);
        super.removeView(view);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final void removeViewAt(int i2) {
        View childAt = getChildAt(i2);
        z0.i.d(childAt, "view");
        a(childAt);
        super.removeViewAt(i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final void removeViewInLayout(View view) {
        z0.i.e(view, "view");
        a(view);
        super.removeViewInLayout(view);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final void removeViews(int i2, int i3) {
        int i4 = i2 + i3;
        for (int i5 = i2; i5 < i4; i5++) {
            View childAt = getChildAt(i5);
            z0.i.d(childAt, "view");
            a(childAt);
        }
        super.removeViews(i2, i3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final void removeViewsInLayout(int i2, int i3) {
        int i4 = i2 + i3;
        for (int i5 = i2; i5 < i4; i5++) {
            View childAt = getChildAt(i5);
            z0.i.d(childAt, "view");
            a(childAt);
        }
        super.removeViewsInLayout(i2, i3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setDrawDisappearingViewsLast(boolean z2) {
        this.f1253d = z2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        z0.i.e(onApplyWindowInsetsListener, "listener");
        this.f1252c = onApplyWindowInsetsListener;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final void startViewTransition(View view) {
        z0.i.e(view, "view");
        if (view.getParent() == this) {
            this.f1251b.add(view);
        }
        super.startViewTransition(view);
    }
}
