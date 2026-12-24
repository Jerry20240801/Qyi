package k;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* renamed from: k.v0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0236v0 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2556b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractViewOnTouchListenerC0238w0 f2557c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ RunnableC0236v0(AbstractViewOnTouchListenerC0238w0 abstractViewOnTouchListenerC0238w0, int i2) {
        this.f2556b = i2;
        this.f2557c = abstractViewOnTouchListenerC0238w0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2556b) {
            case 0:
                ViewParent parent = this.f2557c.f2562d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    break;
                }
                break;
            default:
                AbstractViewOnTouchListenerC0238w0 abstractViewOnTouchListenerC0238w0 = this.f2557c;
                abstractViewOnTouchListenerC0238w0.a();
                View view = abstractViewOnTouchListenerC0238w0.f2562d;
                if (view.isEnabled() && !view.isLongClickable() && abstractViewOnTouchListenerC0238w0.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    abstractViewOnTouchListenerC0238w0.f2565g = true;
                    break;
                }
                break;
        }
    }
}
