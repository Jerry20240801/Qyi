package g;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import i.AbstractC0162b;
import i.InterfaceC0161a;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import n.C0259c;

/* loaded from: classes.dex */
public abstract class q {

    /* renamed from: a, reason: collision with root package name */
    public static final ExecutorC0137o f1848a = new ExecutorC0137o(new p(0));

    /* renamed from: b, reason: collision with root package name */
    public static final int f1849b = -100;

    /* renamed from: c, reason: collision with root package name */
    public static w.f f1850c = null;

    /* renamed from: d, reason: collision with root package name */
    public static w.f f1851d = null;

    /* renamed from: e, reason: collision with root package name */
    public static Boolean f1852e = null;

    /* renamed from: f, reason: collision with root package name */
    public static boolean f1853f = false;

    /* renamed from: g, reason: collision with root package name */
    public static final C0259c f1854g = new C0259c(0);
    public static final Object h = new Object();

    /* renamed from: i, reason: collision with root package name */
    public static final Object f1855i = new Object();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean c(Context context) {
        if (f1852e == null) {
            try {
                int i2 = H.f1751a;
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) H.class), G.a() | 128).metaData;
                if (bundle != null) {
                    f1852e = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                f1852e = Boolean.FALSE;
            }
        }
        return f1852e.booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void f(q qVar) {
        synchronized (h) {
            try {
                Iterator it = f1854g.iterator();
                while (it.hasNext()) {
                    q qVar2 = (q) ((WeakReference) it.next()).get();
                    if (qVar2 == qVar || qVar2 == null) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void a();

    public abstract void b();

    public abstract void d();

    public abstract void e();

    public abstract boolean g(int i2);

    public abstract void h(int i2);

    public abstract void i(View view);

    public abstract void k(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void m(CharSequence charSequence);

    public abstract AbstractC0162b n(InterfaceC0161a interfaceC0161a);
}
