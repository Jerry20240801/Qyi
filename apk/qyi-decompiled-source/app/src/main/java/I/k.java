package i;

import A.c0;
import A.d0;
import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: c, reason: collision with root package name */
    public Interpolator f2063c;

    /* renamed from: d, reason: collision with root package name */
    public d0 f2064d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f2065e;

    /* renamed from: b, reason: collision with root package name */
    public long f2062b = -1;

    /* renamed from: f, reason: collision with root package name */
    public final C0170j f2066f = new C0170j(this);

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f2061a = new ArrayList();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        if (this.f2065e) {
            Iterator it = this.f2061a.iterator();
            while (it.hasNext()) {
                ((c0) it.next()).b();
            }
            this.f2065e = false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        View view;
        if (this.f2065e) {
            return;
        }
        Iterator it = this.f2061a.iterator();
        while (it.hasNext()) {
            c0 c0Var = (c0) it.next();
            long j2 = this.f2062b;
            if (j2 >= 0) {
                c0Var.c(j2);
            }
            Interpolator interpolator = this.f2063c;
            if (interpolator != null && (view = (View) c0Var.f33a.get()) != null) {
                view.animate().setInterpolator(interpolator);
            }
            if (this.f2064d != null) {
                c0Var.d(this.f2066f);
            }
            View view2 = (View) c0Var.f33a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.f2065e = true;
    }
}
