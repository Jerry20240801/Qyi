package k;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import com.qyi.app.R;

/* loaded from: classes.dex */
public final class i1 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f2457a;

    /* renamed from: b, reason: collision with root package name */
    public final View f2458b;

    /* renamed from: c, reason: collision with root package name */
    public final TextView f2459c;

    /* renamed from: d, reason: collision with root package name */
    public final WindowManager.LayoutParams f2460d;

    /* renamed from: e, reason: collision with root package name */
    public final Rect f2461e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f2462f;

    /* renamed from: g, reason: collision with root package name */
    public final int[] f2463g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public i1(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f2460d = layoutParams;
        this.f2461e = new Rect();
        this.f2462f = new int[2];
        this.f2463g = new int[2];
        this.f2457a = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.abc_tooltip, (ViewGroup) null);
        this.f2458b = viewInflate;
        this.f2459c = (TextView) viewInflate.findViewById(R.id.message);
        layoutParams.setTitle(i1.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = R.style.Animation_AppCompat_Tooltip;
        layoutParams.flags = 24;
    }
}
