package k;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;

/* renamed from: k.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0235v {

    /* renamed from: b, reason: collision with root package name */
    public static final PorterDuff.Mode f2553b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c, reason: collision with root package name */
    public static C0235v f2554c;

    /* renamed from: a, reason: collision with root package name */
    public N0 f2555a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static synchronized C0235v a() {
        try {
            if (f2554c == null) {
                c();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2554c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static synchronized void c() {
        if (f2554c == null) {
            C0235v c0235v = new C0235v();
            f2554c = c0235v;
            c0235v.f2555a = N0.c();
            N0 n02 = f2554c.f2555a;
            C0233u c0233u = new C0233u();
            synchronized (n02) {
                n02.f2334e = c0233u;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void d(Drawable drawable, U0 u02, int[] iArr) {
        PorterDuff.Mode mode = N0.f2328f;
        int[] state = drawable.getState();
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z2 = u02.f2369d;
        if (!z2 && !u02.f2368c) {
            drawable.clearColorFilter();
            return;
        }
        PorterDuffColorFilter porterDuffColorFilterG = null;
        ColorStateList colorStateList = z2 ? u02.f2366a : null;
        PorterDuff.Mode mode2 = u02.f2368c ? u02.f2367b : N0.f2328f;
        if (colorStateList != null && mode2 != null) {
            porterDuffColorFilterG = N0.g(colorStateList.getColorForState(iArr, 0), mode2);
        }
        drawable.setColorFilter(porterDuffColorFilterG);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized Drawable b(Context context, int i2) {
        return this.f2555a.e(context, i2);
    }
}
