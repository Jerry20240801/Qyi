package M;

import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import g.AbstractC0135m;
import g.AbstractC0136n;
import g.LayoutInflaterFactory2C0122C;
import g.q;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import n.C0263g;
import q.AbstractC0293f;

/* loaded from: classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f484b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f485c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ h(Context context, int i2) {
        this.f484b = i2;
        this.f485c = context;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006e  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws Throwable {
        w.f fVar;
        Object systemService;
        Context context;
        switch (this.f484b) {
            case 0:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new h(this.f485c, 1));
                break;
            case 1:
                f.s(this.f485c, new d(0), f.f472a, false);
                break;
            default:
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 33) {
                    Context context2 = this.f485c;
                    ComponentName componentName = new ComponentName(context2, "androidx.appcompat.app.AppLocalesMetadataHolderService");
                    if (context2.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                        if (i2 >= 33) {
                            Iterator it = q.f1854g.iterator();
                            while (true) {
                                C0263g c0263g = (C0263g) it;
                                if (c0263g.hasNext()) {
                                    q qVar = (q) ((WeakReference) c0263g.next()).get();
                                    if (qVar != null && (context = ((LayoutInflaterFactory2C0122C) qVar).f1723k) != null) {
                                        systemService = context.getSystemService("locale");
                                    }
                                } else {
                                    systemService = null;
                                }
                            }
                            fVar = systemService != null ? new w.f(new w.g(AbstractC0136n.a(systemService))) : w.f.f2878b;
                            if (fVar.f2879a.f2880a.isEmpty()) {
                                String strE = AbstractC0293f.e(context2);
                                Object systemService2 = context2.getSystemService("locale");
                                if (systemService2 != null) {
                                    AbstractC0136n.b(systemService2, AbstractC0135m.a(strE));
                                }
                            }
                            context2.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                        } else {
                            fVar = q.f1850c;
                            if (fVar == null) {
                            }
                            if (fVar.f2879a.f2880a.isEmpty()) {
                            }
                            context2.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                        }
                    }
                }
                q.f1853f = true;
                break;
        }
    }
}
