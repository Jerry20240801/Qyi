package x;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import n.C0262f;
import n.C0267k;

/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final C0262f f2897a = new C0262f(16);

    /* renamed from: b, reason: collision with root package name */
    public static final ThreadPoolExecutor f2898b;

    /* renamed from: c, reason: collision with root package name */
    public static final Object f2899c;

    /* renamed from: d, reason: collision with root package name */
    public static final C0267k f2900d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        j jVar = new j();
        jVar.f2907a = "fonts-androidx";
        jVar.f2908b = 10;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), jVar);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f2898b = threadPoolExecutor;
        f2899c = new Object();
        f2900d = new C0267k();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static f a(String str, Context context, C0315c c0315c, int i2) {
        C0262f c0262f = f2897a;
        Typeface typeface = (Typeface) c0262f.a(str);
        if (typeface != null) {
            return new f(typeface);
        }
        try {
            K0.d dVarA = AbstractC0314b.a(context, c0315c);
            int i3 = 1;
            h[] hVarArr = (h[]) dVarA.f379d;
            int i4 = dVarA.f378c;
            if (i4 != 0) {
                i3 = i4 != 1 ? -3 : -2;
            } else if (hVarArr != null && hVarArr.length != 0) {
                int length = hVarArr.length;
                i3 = 0;
                int i5 = 0;
                while (true) {
                    if (i5 >= length) {
                        break;
                    }
                    int i6 = hVarArr[i5].f2905e;
                    if (i6 == 0) {
                        i5++;
                    } else if (i6 >= 0) {
                        i3 = i6;
                    }
                }
            }
            if (i3 != 0) {
                return new f(i3);
            }
            Typeface typefaceK = t.f.f2855a.k(context, hVarArr, i2);
            if (typefaceK == null) {
                return new f(-3);
            }
            c0262f.b(str, typefaceK);
            return new f(typefaceK);
        } catch (PackageManager.NameNotFoundException unused) {
            return new f(-1);
        }
    }
}
