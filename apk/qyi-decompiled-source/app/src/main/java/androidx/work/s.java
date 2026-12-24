package androidx.work;

import android.util.Log;

/* loaded from: classes.dex */
public final class s {

    /* renamed from: b, reason: collision with root package name */
    public static final Object f1523b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static volatile s f1524c;

    /* renamed from: a, reason: collision with root package name */
    public final int f1525a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public s(int i2) {
        this.f1525a = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static s d() {
        s sVar;
        synchronized (f1523b) {
            try {
                if (f1524c == null) {
                    f1524c = new s(3);
                }
                sVar = f1524c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return sVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String f(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append("WM-");
        if (length >= 20) {
            sb.append(str.substring(0, 20));
        } else {
            sb.append(str);
        }
        return sb.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(String str, String str2) {
        if (this.f1525a <= 3) {
            Log.d(str, str2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(String str, String str2) {
        if (this.f1525a <= 6) {
            Log.e(str, str2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(String str, String str2, Throwable th) {
        if (this.f1525a <= 6) {
            Log.e(str, str2, th);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(String str, String str2) {
        if (this.f1525a <= 4) {
            Log.i(str, str2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(String str, String str2) {
        if (this.f1525a <= 5) {
            Log.w(str, str2);
        }
    }
}
