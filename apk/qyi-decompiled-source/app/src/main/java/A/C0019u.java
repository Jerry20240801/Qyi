package A;

import android.util.Log;
import android.view.View;
import android.view.ViewParent;

/* renamed from: A.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0019u {

    /* renamed from: a, reason: collision with root package name */
    public ViewParent f88a;

    /* renamed from: b, reason: collision with root package name */
    public ViewParent f89b;

    /* renamed from: c, reason: collision with root package name */
    public final View f90c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f91d;

    /* renamed from: e, reason: collision with root package name */
    public int[] f92e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0019u(View view) {
        this.f90c = view;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean a(float f2, float f3, boolean z2) {
        ViewParent viewParentE;
        if (!this.f91d || (viewParentE = e(0)) == null) {
            return false;
        }
        try {
            return Z.a(viewParentE, this.f90c, f2, f3, z2);
        } catch (AbstractMethodError e2) {
            Log.e("ViewParentCompat", "ViewParent " + viewParentE + " does not implement interface method onNestedFling", e2);
            return false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean b(float f2, float f3) {
        ViewParent viewParentE;
        if (!this.f91d || (viewParentE = e(0)) == null) {
            return false;
        }
        try {
            return Z.b(viewParentE, this.f90c, f2, f3);
        } catch (AbstractMethodError e2) {
            Log.e("ViewParentCompat", "ViewParent " + viewParentE + " does not implement interface method onNestedPreFling", e2);
            return false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(int i2, int i3, int i4, int[] iArr) {
        d(0, i2, 0, i3, null, i4, iArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean d(int i2, int i3, int i4, int i5, int[] iArr, int i6, int[] iArr2) {
        ViewParent viewParentE;
        int i7;
        int i8;
        int[] iArr3;
        if (!this.f91d || (viewParentE = e(i6)) == null) {
            return false;
        }
        if (i2 == 0 && i3 == 0 && i4 == 0 && i5 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        View view = this.f90c;
        if (iArr != null) {
            view.getLocationInWindow(iArr);
            i7 = iArr[0];
            i8 = iArr[1];
        } else {
            i7 = 0;
            i8 = 0;
        }
        if (iArr2 == null) {
            if (this.f92e == null) {
                this.f92e = new int[2];
            }
            int[] iArr4 = this.f92e;
            iArr4[0] = 0;
            iArr4[1] = 0;
            iArr3 = iArr4;
        } else {
            iArr3 = iArr2;
        }
        boolean z2 = viewParentE instanceof InterfaceC0021w;
        View view2 = this.f90c;
        if (z2) {
            ((InterfaceC0021w) viewParentE).b(view2, i2, i3, i4, i5, i6, iArr3);
        } else {
            iArr3[0] = iArr3[0] + i4;
            iArr3[1] = iArr3[1] + i5;
            if (viewParentE instanceof InterfaceC0020v) {
                ((InterfaceC0020v) viewParentE).c(view2, i2, i3, i4, i5, i6);
            } else if (i6 == 0) {
                try {
                    Z.d(viewParentE, view2, i2, i3, i4, i5);
                } catch (AbstractMethodError e2) {
                    Log.e("ViewParentCompat", "ViewParent " + viewParentE + " does not implement interface method onNestedScroll", e2);
                }
            }
        }
        if (iArr != null) {
            view.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i7;
            iArr[1] = iArr[1] - i8;
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ViewParent e(int i2) {
        if (i2 == 0) {
            return this.f88a;
        }
        if (i2 != 1) {
            return null;
        }
        return this.f89b;
    }
}
