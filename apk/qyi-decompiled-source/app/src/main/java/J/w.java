package j;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.qyi.app.R;

/* loaded from: classes.dex */
public class w {

    /* renamed from: a, reason: collision with root package name */
    public final Context f2248a;

    /* renamed from: b, reason: collision with root package name */
    public final m f2249b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f2250c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2251d;

    /* renamed from: e, reason: collision with root package name */
    public final int f2252e;

    /* renamed from: f, reason: collision with root package name */
    public View f2253f;
    public boolean h;

    /* renamed from: i, reason: collision with root package name */
    public x f2255i;

    /* renamed from: j, reason: collision with root package name */
    public u f2256j;

    /* renamed from: k, reason: collision with root package name */
    public PopupWindow.OnDismissListener f2257k;

    /* renamed from: g, reason: collision with root package name */
    public int f2254g = 8388611;

    /* renamed from: l, reason: collision with root package name */
    public final v f2258l = new v(this);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public w(int i2, int i3, Context context, View view, m mVar, boolean z2) {
        this.f2248a = context;
        this.f2249b = mVar;
        this.f2253f = view;
        this.f2250c = z2;
        this.f2251d = i2;
        this.f2252e = i3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final u a() {
        u d2;
        if (this.f2256j == null) {
            Context context = this.f2248a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width)) {
                d2 = new g(this.f2248a, this.f2253f, this.f2251d, this.f2252e, this.f2250c);
            } else {
                View view = this.f2253f;
                int i2 = this.f2252e;
                boolean z2 = this.f2250c;
                d2 = new D(this.f2251d, i2, this.f2248a, view, this.f2249b, z2);
            }
            d2.l(this.f2249b);
            d2.r(this.f2258l);
            d2.n(this.f2253f);
            d2.h(this.f2255i);
            d2.o(this.h);
            d2.p(this.f2254g);
            this.f2256j = d2;
        }
        return this.f2256j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean b() {
        u uVar = this.f2256j;
        return uVar != null && uVar.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void c() {
        this.f2256j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f2257k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(int i2, int i3, boolean z2, boolean z3) {
        u uVarA = a();
        uVarA.s(z3);
        if (z2) {
            if ((Gravity.getAbsoluteGravity(this.f2254g, this.f2253f.getLayoutDirection()) & 7) == 5) {
                i2 -= this.f2253f.getWidth();
            }
            uVarA.q(i2);
            uVarA.t(i3);
            int i4 = (int) ((this.f2248a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            uVarA.f2246a = new Rect(i2 - i4, i3 - i4, i2 + i4, i3 + i4);
        }
        uVarA.i();
    }
}
