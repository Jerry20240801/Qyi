package M;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.File;
import java.io.IOException;

/* loaded from: classes.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    public static final o.h f491a = new o.h();

    /* renamed from: b, reason: collision with root package name */
    public static final Object f492b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static H.c f493c = null;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static long a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? l.a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static H.c b() {
        H.c cVar = new H.c(7);
        f493c = cVar;
        o.h hVar = f491a;
        hVar.getClass();
        if (o.g.f2700f.g(hVar, null, cVar)) {
            o.g.c(hVar);
        }
        return f493c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void c(Context context, boolean z2) {
        m mVarA;
        int i2;
        if (z2 || f493c == null) {
            synchronized (f492b) {
                if (!z2) {
                    try {
                        if (f493c != null) {
                            return;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 28 && i3 != 30) {
                    File file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                    long length = file.length();
                    int i4 = 0;
                    boolean z3 = file.exists() && length > 0;
                    File file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                    long length2 = file2.length();
                    boolean z4 = file2.exists() && length2 > 0;
                    try {
                        long jA = a(context);
                        File file3 = new File(context.getFilesDir(), "profileInstalled");
                        if (file3.exists()) {
                            try {
                                mVarA = m.a(file3);
                            } catch (IOException unused) {
                                b();
                                return;
                            }
                        } else {
                            mVarA = null;
                        }
                        if (mVarA != null && mVarA.f489c == jA && (i2 = mVarA.f488b) != 2) {
                            i4 = i2;
                        } else if (z3) {
                            i4 = 1;
                        } else if (z4) {
                            i4 = 2;
                        }
                        if (z2 && z4 && i4 != 1) {
                            i4 = 2;
                        }
                        m mVar = new m(1, (mVarA == null || mVarA.f488b != 2 || i4 != 1 || length >= mVarA.f490d) ? i4 : 3, jA, length2);
                        if (mVarA == null || !mVarA.equals(mVar)) {
                            try {
                                mVar.b(file3);
                            } catch (IOException unused2) {
                            }
                        }
                        b();
                        return;
                    } catch (PackageManager.NameNotFoundException unused3) {
                        b();
                        return;
                    }
                }
                b();
            }
        }
    }
}
