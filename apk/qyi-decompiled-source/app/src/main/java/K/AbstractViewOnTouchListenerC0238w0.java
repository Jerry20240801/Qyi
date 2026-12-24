package k;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* renamed from: k.w0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractViewOnTouchListenerC0238w0 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final float f2559a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2560b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2561c;

    /* renamed from: d, reason: collision with root package name */
    public final View f2562d;

    /* renamed from: e, reason: collision with root package name */
    public RunnableC0236v0 f2563e;

    /* renamed from: f, reason: collision with root package name */
    public RunnableC0236v0 f2564f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f2565g;
    public int h;

    /* renamed from: i, reason: collision with root package name */
    public final int[] f2566i = new int[2];

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AbstractViewOnTouchListenerC0238w0(View view) {
        this.f2562d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f2559a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f2560b = tapTimeout;
        this.f2561c = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        RunnableC0236v0 runnableC0236v0 = this.f2564f;
        View view = this.f2562d;
        if (runnableC0236v0 != null) {
            view.removeCallbacks(runnableC0236v0);
        }
        RunnableC0236v0 runnableC0236v02 = this.f2563e;
        if (runnableC0236v02 != null) {
            view.removeCallbacks(runnableC0236v02);
        }
    }

    public abstract j.C b();

    public abstract boolean c();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean d() {
        j.C cB = b();
        if (cB == null || !cB.b()) {
            return true;
        }
        cB.dismiss();
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0100  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) throws IllegalAccessException, IllegalArgumentException {
        boolean z2;
        C0232t0 c0232t0E;
        boolean z3 = this.f2565g;
        View view2 = this.f2562d;
        if (z3) {
            j.C cB = b();
            if (cB == null || !cB.b() || (c0232t0E = cB.e()) == null || !c0232t0E.isShown()) {
                z2 = !d();
            } else {
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                int[] iArr = this.f2566i;
                view2.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(iArr[0], iArr[1]);
                c0232t0E.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(-iArr[0], -iArr[1]);
                boolean zB = c0232t0E.b(motionEventObtainNoHistory, this.h);
                motionEventObtainNoHistory.recycle();
                int actionMasked = motionEvent.getActionMasked();
                boolean z4 = (actionMasked == 1 || actionMasked == 3) ? false : true;
                if (!zB || !z4) {
                }
            }
        } else if (view2.isEnabled()) {
            int actionMasked2 = motionEvent.getActionMasked();
            if (actionMasked2 == 0) {
                this.h = motionEvent.getPointerId(0);
                if (this.f2563e == null) {
                    this.f2563e = new RunnableC0236v0(this, 0);
                }
                view2.postDelayed(this.f2563e, this.f2560b);
                if (this.f2564f == null) {
                    this.f2564f = new RunnableC0236v0(this, 1);
                }
                view2.postDelayed(this.f2564f, this.f2561c);
            } else if (actionMasked2 == 1) {
                a();
            } else if (actionMasked2 == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.h);
                if (iFindPointerIndex >= 0) {
                    float x2 = motionEvent.getX(iFindPointerIndex);
                    float y2 = motionEvent.getY(iFindPointerIndex);
                    float f2 = this.f2559a;
                    float f3 = -f2;
                    if (x2 < f3 || y2 < f3 || x2 >= (view2.getRight() - view2.getLeft()) + f2 || y2 >= (view2.getBottom() - view2.getTop()) + f2) {
                        a();
                        view2.getParent().requestDisallowInterceptTouchEvent(true);
                        if (c()) {
                            z2 = true;
                        }
                        if (z2) {
                            long jUptimeMillis = SystemClock.uptimeMillis();
                            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                            view2.onTouchEvent(motionEventObtain);
                            motionEventObtain.recycle();
                        }
                    }
                }
            } else if (actionMasked2 == 3) {
            }
            z2 = false;
            if (z2) {
            }
        } else {
            z2 = false;
            if (z2) {
            }
        }
        this.f2565g = z2;
        return z2 || z3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f2565g = false;
        this.h = -1;
        RunnableC0236v0 runnableC0236v0 = this.f2563e;
        if (runnableC0236v0 != null) {
            this.f2562d.removeCallbacks(runnableC0236v0);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
