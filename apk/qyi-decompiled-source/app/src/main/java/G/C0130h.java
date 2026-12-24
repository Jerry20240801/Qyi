package g;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import com.qyi.app.R;
import f.AbstractC0113a;
import java.lang.ref.WeakReference;

/* renamed from: g.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0130h {

    /* renamed from: a, reason: collision with root package name */
    public final Context f1812a;

    /* renamed from: b, reason: collision with root package name */
    public final DialogC0131i f1813b;

    /* renamed from: c, reason: collision with root package name */
    public final Window f1814c;

    /* renamed from: d, reason: collision with root package name */
    public CharSequence f1815d;

    /* renamed from: e, reason: collision with root package name */
    public AlertController$RecycleListView f1816e;

    /* renamed from: f, reason: collision with root package name */
    public Button f1817f;

    /* renamed from: g, reason: collision with root package name */
    public Button f1818g;
    public Button h;

    /* renamed from: i, reason: collision with root package name */
    public NestedScrollView f1819i;

    /* renamed from: k, reason: collision with root package name */
    public Drawable f1821k;

    /* renamed from: l, reason: collision with root package name */
    public ImageView f1822l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f1823m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f1824n;

    /* renamed from: o, reason: collision with root package name */
    public View f1825o;

    /* renamed from: p, reason: collision with root package name */
    public ListAdapter f1826p;

    /* renamed from: r, reason: collision with root package name */
    public final int f1828r;

    /* renamed from: s, reason: collision with root package name */
    public final int f1829s;

    /* renamed from: t, reason: collision with root package name */
    public final int f1830t;

    /* renamed from: u, reason: collision with root package name */
    public final int f1831u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f1832v;

    /* renamed from: w, reason: collision with root package name */
    public final HandlerC0128f f1833w;

    /* renamed from: j, reason: collision with root package name */
    public int f1820j = 0;

    /* renamed from: q, reason: collision with root package name */
    public int f1827q = -1;

    /* renamed from: x, reason: collision with root package name */
    public final ViewOnClickListenerC0125c f1834x = new ViewOnClickListenerC0125c(0, this);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0130h(Context context, DialogC0131i dialogC0131i, Window window) {
        this.f1812a = context;
        this.f1813b = dialogC0131i;
        this.f1814c = window;
        HandlerC0128f handlerC0128f = new HandlerC0128f();
        handlerC0128f.f1811a = new WeakReference(dialogC0131i);
        this.f1833w = handlerC0128f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC0113a.f1637e, R.attr.alertDialogStyle, 0);
        this.f1828r = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.getResourceId(2, 0);
        this.f1829s = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.f1830t = typedArrayObtainStyledAttributes.getResourceId(7, 0);
        this.f1831u = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        this.f1832v = typedArrayObtainStyledAttributes.getBoolean(6, true);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        dialogC0131i.b().g(1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ViewGroup a(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }
}
