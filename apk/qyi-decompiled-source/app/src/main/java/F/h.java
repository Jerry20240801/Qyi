package F;

import A.V;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class h implements View.OnTouchListener {

    /* renamed from: r, reason: collision with root package name */
    public static final int f146r = ViewConfiguration.getTapTimeout();

    /* renamed from: a, reason: collision with root package name */
    public final a f147a;

    /* renamed from: b, reason: collision with root package name */
    public final AccelerateInterpolator f148b;

    /* renamed from: c, reason: collision with root package name */
    public final View f149c;

    /* renamed from: d, reason: collision with root package name */
    public b f150d;

    /* renamed from: e, reason: collision with root package name */
    public final float[] f151e;

    /* renamed from: f, reason: collision with root package name */
    public final float[] f152f;

    /* renamed from: g, reason: collision with root package name */
    public final int f153g;
    public final int h;

    /* renamed from: i, reason: collision with root package name */
    public final float[] f154i;

    /* renamed from: j, reason: collision with root package name */
    public final float[] f155j;

    /* renamed from: k, reason: collision with root package name */
    public final float[] f156k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f157l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f158m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f159n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f160o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f161p;

    /* renamed from: q, reason: collision with root package name */
    public final ListView f162q;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public h(ListView listView) {
        a aVar = new a();
        aVar.f140e = Long.MIN_VALUE;
        aVar.f142g = -1L;
        aVar.f141f = 0L;
        this.f147a = aVar;
        this.f148b = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.f151e = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f152f = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.f154i = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.f155j = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f156k = fArr5;
        this.f149c = listView;
        float f2 = Resources.getSystem().getDisplayMetrics().density;
        float f3 = ((int) ((1575.0f * f2) + 0.5f)) / 1000.0f;
        fArr5[0] = f3;
        fArr5[1] = f3;
        float f4 = ((int) ((f2 * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f4;
        fArr4[1] = f4;
        this.f153g = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.h = f146r;
        aVar.f136a = 500;
        aVar.f137b = 500;
        this.f162q = listView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static float b(float f2, float f3, float f4) {
        return f2 > f4 ? f4 : f2 < f3 ? f3 : f2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float a(int i2, float f2, float f3, float f4) {
        float fB;
        float interpolation;
        float fB2 = b(this.f151e[i2] * f3, 0.0f, this.f152f[i2]);
        float fC = c(f3 - f2, fB2) - c(f2, fB2);
        AccelerateInterpolator accelerateInterpolator = this.f148b;
        if (fC < 0.0f) {
            interpolation = -accelerateInterpolator.getInterpolation(-fC);
        } else {
            if (fC <= 0.0f) {
                fB = 0.0f;
                if (fB != 0.0f) {
                    return 0.0f;
                }
                float f5 = this.f154i[i2];
                float f6 = this.f155j[i2];
                float f7 = this.f156k[i2];
                float f8 = f5 * f4;
                return fB > 0.0f ? b(fB * f8, f6, f7) : -b((-fB) * f8, f6, f7);
            }
            interpolation = accelerateInterpolator.getInterpolation(fC);
        }
        fB = b(interpolation, -1.0f, 1.0f);
        if (fB != 0.0f) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final float c(float f2, float f3) {
        if (f3 == 0.0f) {
            return 0.0f;
        }
        int i2 = this.f153g;
        if (i2 == 0 || i2 == 1) {
            if (f2 < f3) {
                if (f2 >= 0.0f) {
                    return 1.0f - (f2 / f3);
                }
                if (this.f160o && i2 == 1) {
                    return 1.0f;
                }
            }
        } else if (i2 == 2 && f2 < 0.0f) {
            return f2 / (-f3);
        }
        return 0.0f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        int i2 = 0;
        if (this.f158m) {
            this.f160o = false;
            return;
        }
        a aVar = this.f147a;
        aVar.getClass();
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i3 = (int) (jCurrentAnimationTimeMillis - aVar.f140e);
        int i4 = aVar.f137b;
        if (i3 > i4) {
            i2 = i4;
        } else if (i3 >= 0) {
            i2 = i3;
        }
        aVar.f143i = i2;
        aVar.h = aVar.a(jCurrentAnimationTimeMillis);
        aVar.f142g = jCurrentAnimationTimeMillis;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean e() {
        ListView listView;
        int count;
        a aVar = this.f147a;
        float f2 = aVar.f139d;
        int iAbs = (int) (f2 / Math.abs(f2));
        Math.abs(aVar.f138c);
        if (iAbs == 0 || (count = (listView = this.f162q).getCount()) == 0) {
            return false;
        }
        int childCount = listView.getChildCount();
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int i2 = firstVisiblePosition + childCount;
        if (iAbs > 0) {
            if (i2 >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight()) {
                return false;
            }
        } else {
            if (iAbs >= 0) {
                return false;
            }
            if (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i2;
        int i3 = 0;
        if (!this.f161p) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                d();
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                }
            }
            return false;
        }
        this.f159n = true;
        this.f157l = false;
        float x2 = motionEvent.getX();
        float width = view.getWidth();
        View view2 = this.f149c;
        float fA = a(0, x2, width, view2.getWidth());
        float fA2 = a(1, motionEvent.getY(), view.getHeight(), view2.getHeight());
        a aVar = this.f147a;
        aVar.f138c = fA;
        aVar.f139d = fA2;
        if (!this.f160o && e()) {
            if (this.f150d == null) {
                this.f150d = new b(i3, this);
            }
            this.f160o = true;
            this.f158m = true;
            if (this.f157l || (i2 = this.h) <= 0) {
                this.f150d.run();
            } else {
                b bVar = this.f150d;
                long j2 = i2;
                WeakHashMap weakHashMap = V.f20a;
                view2.postOnAnimationDelayed(bVar, j2);
            }
            this.f157l = true;
        }
        return false;
    }
}
