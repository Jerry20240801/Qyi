package k;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes.dex */
public final class F0 implements View.OnTouchListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ G0 f2280a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public F0(G0 g02) {
        this.f2280a = g02;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        C0192C c0192c;
        int action = motionEvent.getAction();
        int x2 = (int) motionEvent.getX();
        int y2 = (int) motionEvent.getY();
        G0 g02 = this.f2280a;
        if (action == 0 && (c0192c = g02.f2306y) != null && c0192c.isShowing() && x2 >= 0 && x2 < g02.f2306y.getWidth() && y2 >= 0 && y2 < g02.f2306y.getHeight()) {
            g02.f2302u.postDelayed(g02.f2298q, 250L);
            return false;
        }
        if (action != 1) {
            return false;
        }
        g02.f2302u.removeCallbacks(g02.f2298q);
        return false;
    }
}
