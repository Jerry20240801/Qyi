package t;

import A.C0003d;
import a0.RunnableC0057e;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import g0.AbstractC0143f;
import g0.C0140c;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import k.V;
import n.C0262f;
import n.C0267k;
import s.C0305f;
import s.C0307h;
import s.InterfaceC0304e;
import x.C0315c;

/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC0143f f2855a;

    /* renamed from: b, reason: collision with root package name */
    public static final C0262f f2856b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            f2855a = new k();
        } else if (i2 >= 28) {
            f2855a = new j();
        } else if (i2 >= 26) {
            f2855a = new i();
        } else {
            Method method = h.f2864c;
            if (method == null) {
                Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
            }
            if (method != null) {
                f2855a = new h();
            } else {
                f2855a = new g();
            }
        }
        f2856b = new C0262f(16);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v2, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r4v3, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r4v9, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r5v2, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface a(Context context, InterfaceC0304e interfaceC0304e, Resources resources, int i2, String str, int i3, int i4, V v2) throws InterruptedException {
        Typeface typefaceJ;
        Typeface typefaceCreate;
        Typeface typeface;
        int i5 = 11;
        int i6 = 1;
        int i7 = 7;
        boolean z2 = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (interfaceC0304e instanceof C0307h) {
            C0307h c0307h = (C0307h) interfaceC0304e;
            String str2 = c0307h.f2822d;
            typefaceJ = null;
            if (str2 == null || str2.isEmpty()) {
                typefaceCreate = null;
                if (typefaceCreate == null) {
                    new Handler(Looper.getMainLooper()).post(new M.g(v2, i7, typefaceCreate));
                    return typefaceCreate;
                }
                Object[] objArr3 = c0307h.f2821c == 0;
                int i8 = c0307h.f2820b;
                Handler handler = new Handler(Looper.getMainLooper());
                C0003d c0003d = new C0003d(21);
                c0003d.f35b = v2;
                C0315c c0315c = c0307h.f2819a;
                C0140c c0140c = new C0140c(c0003d, handler);
                if (objArr3 == true) {
                    C0262f c0262f = x.g.f2897a;
                    String str3 = c0315c.f2887e + "-" + i4;
                    typeface = (Typeface) x.g.f2897a.a(str3);
                    if (typeface != null) {
                        handler.post(new L0.i(c0003d, typeface, i5, z2));
                        typefaceJ = typeface;
                    } else if (i8 == -1) {
                        x.f fVarA = x.g.a(str3, context, c0315c, i4);
                        c0140c.e(fVarA);
                        typefaceJ = fVarA.f2895a;
                    } else {
                        try {
                            try {
                                x.f fVar = (x.f) x.g.f2898b.submit(new x.d(str3, context, c0315c, i4, 0)).get(i8, TimeUnit.MILLISECONDS);
                                c0140c.e(fVar);
                                typefaceJ = fVar.f2895a;
                            } catch (InterruptedException e2) {
                                throw e2;
                            } catch (ExecutionException e3) {
                                throw new RuntimeException(e3);
                            } catch (TimeoutException unused) {
                                throw new InterruptedException("timeout");
                            }
                        } catch (InterruptedException unused2) {
                            ((Handler) c0140c.f1877c).post(new F.b((C0003d) c0140c.f1876b, -3));
                        }
                    }
                } else {
                    C0262f c0262f2 = x.g.f2897a;
                    String str4 = c0315c.f2887e + "-" + i4;
                    typeface = (Typeface) x.g.f2897a.a(str4);
                    if (typeface != null) {
                        handler.post(new L0.i(c0003d, typeface, i5, objArr2 == true ? 1 : 0));
                        typefaceJ = typeface;
                    } else {
                        x.e eVar = new x.e(objArr == true ? 1 : 0, c0140c);
                        synchronized (x.g.f2899c) {
                            try {
                                C0267k c0267k = x.g.f2900d;
                                ArrayList arrayList = (ArrayList) c0267k.getOrDefault(str4, null);
                                if (arrayList != null) {
                                    arrayList.add(eVar);
                                } else {
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(eVar);
                                    c0267k.put(str4, arrayList2);
                                    x.d dVar = new x.d(str4, context, c0315c, i4, 1);
                                    ThreadPoolExecutor threadPoolExecutor = x.g.f2898b;
                                    x.e eVar2 = new x.e(i6, str4);
                                    Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                                    RunnableC0057e runnableC0057e = new RunnableC0057e();
                                    runnableC0057e.f833c = dVar;
                                    runnableC0057e.f834d = eVar2;
                                    runnableC0057e.f835e = handler2;
                                    threadPoolExecutor.execute(runnableC0057e);
                                }
                            } finally {
                            }
                        }
                    }
                }
            } else {
                typefaceCreate = Typeface.create(str2, 0);
                Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
                if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
                }
                if (typefaceCreate == null) {
                }
            }
        } else {
            typefaceJ = f2855a.j(context, (C0305f) interfaceC0304e, resources, i4);
            if (typefaceJ != null) {
                new Handler(Looper.getMainLooper()).post(new M.g(v2, i7, typefaceJ));
            } else {
                v2.a();
            }
        }
        if (typefaceJ != null) {
            f2856b.b(b(resources, i2, str, i3, i4), typefaceJ);
        }
        return typefaceJ;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String b(Resources resources, int i2, String str, int i3, int i4) {
        return resources.getResourcePackageName(i2) + '-' + str + '-' + i3 + '-' + i2 + '-' + i4;
    }
}
