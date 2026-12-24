package k;

import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class V {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2370a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2371b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WeakReference f2372c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Z f2373d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public V(Z z2, int i2, int i3, WeakReference weakReference) {
        this.f2373d = z2;
        this.f2370a = i2;
        this.f2371b = i3;
        this.f2372c = weakReference;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        new Handler(Looper.getMainLooper()).post(new androidx.activity.b(9, this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(Typeface typeface) {
        int i2;
        if (Build.VERSION.SDK_INT >= 28 && (i2 = this.f2370a) != -1) {
            typeface = Y.a(typeface, i2, (this.f2371b & 2) != 0);
        }
        Z z2 = this.f2373d;
        if (z2.f2388m) {
            z2.f2387l = typeface;
            TextView textView = (TextView) this.f2372c.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new a0.j(textView, typeface, z2.f2385j, 4));
                } else {
                    textView.setTypeface(typeface, z2.f2385j);
                }
            }
        }
    }
}
