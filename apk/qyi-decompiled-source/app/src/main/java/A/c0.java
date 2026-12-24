package A;

import android.view.View;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f33a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public c0(View view) {
        this.f33a = new WeakReference(view);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(float f2) {
        View view = (View) this.f33a.get();
        if (view != null) {
            view.animate().alpha(f2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        View view = (View) this.f33a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(long j2) {
        View view = (View) this.f33a.get();
        if (view != null) {
            view.animate().setDuration(j2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(d0 d0Var) {
        View view = (View) this.f33a.get();
        if (view != null) {
            if (d0Var != null) {
                view.animate().setListener(new b0(d0Var, view));
            } else {
                view.animate().setListener(null);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(float f2) {
        View view = (View) this.f33a.get();
        if (view != null) {
            view.animate().translationY(f2);
        }
    }
}
