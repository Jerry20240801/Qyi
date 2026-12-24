package k;

import A.C0003d;
import android.content.Context;
import android.view.View;
import com.qyi.app.R;

/* renamed from: k.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0206g extends j.w {

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f2427m = 0;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C0214k f2428n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0206g(C0214k c0214k, Context context, j.m mVar, View view) {
        super(R.attr.actionOverflowMenuStyle, 0, context, view, mVar, true);
        this.f2428n = c0214k;
        this.f2254g = 8388613;
        C0003d c0003d = c0214k.f2490w;
        this.f2255i = c0003d;
        j.u uVar = this.f2256j;
        if (uVar != null) {
            uVar.h(c0003d);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.w
    public final void c() {
        switch (this.f2427m) {
            case 0:
                this.f2428n.f2487t = null;
                super.c();
                break;
            default:
                C0214k c0214k = this.f2428n;
                j.m mVar = c0214k.f2471c;
                if (mVar != null) {
                    mVar.c(true);
                }
                c0214k.f2486s = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0206g(C0214k c0214k, Context context, j.E e2, View view) {
        super(R.attr.actionOverflowMenuStyle, 0, context, view, e2, false);
        this.f2428n = c0214k;
        if (!e2.f2116A.f()) {
            View view2 = c0214k.f2476i;
            this.f2253f = view2 == null ? (View) c0214k.h : view2;
        }
        C0003d c0003d = c0214k.f2490w;
        this.f2255i = c0003d;
        j.u uVar = this.f2256j;
        if (uVar != null) {
            uVar.h(c0003d);
        }
    }
}
