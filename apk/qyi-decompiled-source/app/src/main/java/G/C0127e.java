package g;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ListAdapter;

/* renamed from: g.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0127e {

    /* renamed from: a, reason: collision with root package name */
    public final Context f1802a;

    /* renamed from: b, reason: collision with root package name */
    public final LayoutInflater f1803b;

    /* renamed from: c, reason: collision with root package name */
    public Drawable f1804c;

    /* renamed from: d, reason: collision with root package name */
    public CharSequence f1805d;

    /* renamed from: e, reason: collision with root package name */
    public View f1806e;

    /* renamed from: f, reason: collision with root package name */
    public DialogInterface.OnKeyListener f1807f;

    /* renamed from: g, reason: collision with root package name */
    public ListAdapter f1808g;
    public DialogInterface.OnClickListener h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f1809i;

    /* renamed from: j, reason: collision with root package name */
    public int f1810j = -1;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0127e(ContextThemeWrapper contextThemeWrapper) {
        this.f1802a = contextThemeWrapper;
        this.f1803b = (LayoutInflater) contextThemeWrapper.getSystemService("layout_inflater");
    }
}
