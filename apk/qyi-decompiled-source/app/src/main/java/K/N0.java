package k;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import com.qyi.app.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import n.AbstractC0260d;
import n.C0261e;
import n.C0268l;
import r.AbstractC0295a;
import u.AbstractC0310a;

/* loaded from: classes.dex */
public final class N0 {

    /* renamed from: g, reason: collision with root package name */
    public static N0 f2329g;

    /* renamed from: a, reason: collision with root package name */
    public WeakHashMap f2330a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakHashMap f2331b = new WeakHashMap(0);

    /* renamed from: c, reason: collision with root package name */
    public TypedValue f2332c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f2333d;

    /* renamed from: e, reason: collision with root package name */
    public C0233u f2334e;

    /* renamed from: f, reason: collision with root package name */
    public static final PorterDuff.Mode f2328f = PorterDuff.Mode.SRC_IN;
    public static final M0 h = new M0(6);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static synchronized N0 c() {
        try {
            if (f2329g == null) {
                f2329g = new N0();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2329g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static synchronized PorterDuffColorFilter g(int i2, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        M0 m02 = h;
        m02.getClass();
        int i3 = (31 + i2) * 31;
        porterDuffColorFilter = (PorterDuffColorFilter) m02.a(Integer.valueOf(mode.hashCode() + i3));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i2, mode);
        }
        return porterDuffColorFilter;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void a(Context context, long j2, Drawable drawable) {
        int i2;
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                C0261e c0261e = (C0261e) this.f2331b.get(context);
                if (c0261e == null) {
                    c0261e = new C0261e();
                    c0261e.f2640a = false;
                    int i3 = 4;
                    while (true) {
                        i2 = 80;
                        if (i3 >= 32) {
                            break;
                        }
                        int i4 = (1 << i3) - 12;
                        if (80 <= i4) {
                            i2 = i4;
                            break;
                        }
                        i3++;
                    }
                    int i5 = i2 / 8;
                    c0261e.f2641b = new long[i5];
                    c0261e.f2642c = new Object[i5];
                    this.f2331b.put(context, c0261e);
                }
                c0261e.d(j2, new WeakReference(constantState));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Drawable b(Context context, int i2) throws Resources.NotFoundException {
        if (this.f2332c == null) {
            this.f2332c = new TypedValue();
        }
        TypedValue typedValue = this.f2332c;
        context.getResources().getValue(i2, typedValue, true);
        long j2 = (typedValue.assetCookie << 32) | typedValue.data;
        Drawable drawableD = d(context, j2);
        if (drawableD != null) {
            return drawableD;
        }
        LayerDrawable layerDrawableC = null;
        if (this.f2334e != null) {
            if (i2 == R.drawable.abc_cab_background_top_material) {
                layerDrawableC = new LayerDrawable(new Drawable[]{e(context, R.drawable.abc_cab_background_internal_bg), e(context, R.drawable.abc_cab_background_top_mtrl_alpha)});
            } else if (i2 == R.drawable.abc_ratingbar_material) {
                layerDrawableC = C0233u.c(this, context, R.dimen.abc_star_big);
            } else if (i2 == R.drawable.abc_ratingbar_indicator_material) {
                layerDrawableC = C0233u.c(this, context, R.dimen.abc_star_medium);
            } else if (i2 == R.drawable.abc_ratingbar_small_material) {
                layerDrawableC = C0233u.c(this, context, R.dimen.abc_star_small);
            }
        }
        if (layerDrawableC != null) {
            layerDrawableC.setChangingConfigurations(typedValue.changingConfigurations);
            a(context, j2, layerDrawableC);
        }
        return layerDrawableC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized Drawable d(Context context, long j2) {
        C0261e c0261e = (C0261e) this.f2331b.get(context);
        if (c0261e == null) {
            return null;
        }
        WeakReference weakReference = (WeakReference) c0261e.c(j2, null);
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            int iB = AbstractC0260d.b(c0261e.f2641b, c0261e.f2643d, j2);
            if (iB >= 0) {
                Object[] objArr = c0261e.f2642c;
                Object obj = objArr[iB];
                Object obj2 = C0261e.f2639e;
                if (obj != obj2) {
                    objArr[iB] = obj2;
                    c0261e.f2640a = true;
                }
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized Drawable e(Context context, int i2) {
        return f(context, i2, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c7 A[Catch: all -> 0x00d6, TryCatch #0 {, blocks: (B:3:0x0001, B:12:0x0026, B:14:0x002c, B:16:0x0032, B:18:0x0039, B:25:0x004e, B:23:0x004a, B:26:0x0053, B:30:0x006a, B:37:0x00a0, B:38:0x00c7, B:43:0x00d2, B:6:0x0006, B:8:0x0012, B:10:0x0016, B:50:0x00db, B:51:0x00e4), top: B:54:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized Drawable f(Context context, int i2, boolean z2) {
        Drawable drawableB;
        if (!this.f2333d) {
            this.f2333d = true;
            Drawable drawableE = e(context, R.drawable.abc_vector_test);
            if (drawableE == null || (!(drawableE instanceof W.a) && !"android.graphics.drawable.VectorDrawable".equals(drawableE.getClass().getName()))) {
                this.f2333d = false;
                throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
            }
        }
        drawableB = b(context, i2);
        if (drawableB == null) {
            drawableB = AbstractC0295a.b(context, i2);
        }
        if (drawableB != null) {
            ColorStateList colorStateListH = h(context, i2);
            PorterDuff.Mode mode = null;
            if (colorStateListH != null) {
                drawableB = drawableB.mutate();
                AbstractC0310a.h(drawableB, colorStateListH);
                if (this.f2334e != null && i2 == R.drawable.abc_switch_thumb_material) {
                    mode = PorterDuff.Mode.MULTIPLY;
                }
                if (mode != null) {
                    AbstractC0310a.i(drawableB, mode);
                }
            } else if (this.f2334e == null) {
                if (!i(context, i2, drawableB) && z2) {
                    drawableB = null;
                }
            } else if (i2 == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawableB;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                int iC = S0.c(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode2 = C0235v.f2553b;
                C0233u.e(drawableFindDrawableByLayerId, iC);
                C0233u.e(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), S0.c(context, R.attr.colorControlNormal));
                C0233u.e(layerDrawable.findDrawableByLayerId(android.R.id.progress), S0.c(context, R.attr.colorControlActivated));
            } else if (i2 == R.drawable.abc_ratingbar_material || i2 == R.drawable.abc_ratingbar_indicator_material || i2 == R.drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawableB;
                Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                int iB = S0.b(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode3 = C0235v.f2553b;
                C0233u.e(drawableFindDrawableByLayerId2, iB);
                C0233u.e(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), S0.c(context, R.attr.colorControlActivated));
                C0233u.e(layerDrawable2.findDrawableByLayerId(android.R.id.progress), S0.c(context, R.attr.colorControlActivated));
            }
        }
        if (drawableB != null) {
            AbstractC0221n0.a(drawableB);
        }
        return drawableB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized ColorStateList h(Context context, int i2) {
        ColorStateList colorStateList;
        C0268l c0268l;
        WeakHashMap weakHashMap = this.f2330a;
        ColorStateList colorStateListD = null;
        colorStateList = (weakHashMap == null || (c0268l = (C0268l) weakHashMap.get(context)) == null) ? null : (ColorStateList) c0268l.c(i2, null);
        if (colorStateList == null) {
            C0233u c0233u = this.f2334e;
            if (c0233u != null) {
                colorStateListD = c0233u.d(context, i2);
            }
            if (colorStateListD != null) {
                if (this.f2330a == null) {
                    this.f2330a = new WeakHashMap();
                }
                C0268l c0268l2 = (C0268l) this.f2330a.get(context);
                if (c0268l2 == null) {
                    c0268l2 = new C0268l();
                    this.f2330a.put(context, c0268l2);
                }
                c0268l2.a(i2, colorStateListD);
            }
            colorStateList = colorStateListD;
        }
        return colorStateList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Context context, int i2, Drawable drawable) {
        int i3;
        boolean z2;
        int iRound;
        PorterDuffColorFilter porterDuffColorFilterG;
        C0233u c0233u = this.f2334e;
        if (c0233u == null) {
            return false;
        }
        PorterDuff.Mode mode = C0235v.f2553b;
        if (C0233u.a(c0233u.f2547a, i2)) {
            i3 = R.attr.colorControlNormal;
        } else if (C0233u.a(c0233u.f2549c, i2)) {
            i3 = R.attr.colorControlActivated;
        } else {
            if (C0233u.a(c0233u.f2550d, i2)) {
                mode = PorterDuff.Mode.MULTIPLY;
            } else {
                if (i2 == R.drawable.abc_list_divider_mtrl_alpha) {
                    z2 = true;
                    iRound = Math.round(40.8f);
                    i3 = 16842800;
                    if (!z2) {
                        return false;
                    }
                    Drawable drawableMutate = drawable.mutate();
                    int iC = S0.c(context, i3);
                    synchronized (C0235v.class) {
                        porterDuffColorFilterG = g(iC, mode);
                    }
                    drawableMutate.setColorFilter(porterDuffColorFilterG);
                    if (iRound != -1) {
                        drawableMutate.setAlpha(iRound);
                    }
                    return true;
                }
                if (i2 != R.drawable.abc_dialog_material_background) {
                    i3 = 0;
                    z2 = false;
                    iRound = -1;
                    if (!z2) {
                    }
                }
            }
            i3 = 16842801;
        }
        z2 = true;
        iRound = -1;
        if (!z2) {
        }
    }
}
