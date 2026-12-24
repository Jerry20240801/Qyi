package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Handler;
import g0.AbstractC0143f;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import x.AbstractC0314b;
import x.C0315c;

/* loaded from: classes.dex */
public final class q implements j {

    /* renamed from: a, reason: collision with root package name */
    public final Context f1180a;

    /* renamed from: b, reason: collision with root package name */
    public final C0315c f1181b;

    /* renamed from: c, reason: collision with root package name */
    public final H.c f1182c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f1183d;

    /* renamed from: e, reason: collision with root package name */
    public Handler f1184e;

    /* renamed from: f, reason: collision with root package name */
    public Executor f1185f;

    /* renamed from: g, reason: collision with root package name */
    public ThreadPoolExecutor f1186g;
    public AbstractC0143f h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public q(Context context, C0315c c0315c) {
        H.c cVar = r.f1187d;
        this.f1183d = new Object();
        AbstractC0143f.h(context, "Context cannot be null");
        this.f1180a = context.getApplicationContext();
        this.f1181b = c0315c;
        this.f1182c = cVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        synchronized (this.f1183d) {
            try {
                this.h = null;
                Handler handler = this.f1184e;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.f1184e = null;
                ThreadPoolExecutor threadPoolExecutor = this.f1186g;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f1185f = null;
                this.f1186g = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        synchronized (this.f1183d) {
            try {
                if (this.h == null) {
                    return;
                }
                if (this.f1185f == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new a("emojiCompat"));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.f1186g = threadPoolExecutor;
                    this.f1185f = threadPoolExecutor;
                }
                this.f1185f.execute(new androidx.activity.b(3, this));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final x.h c() throws Resources.NotFoundException {
        try {
            H.c cVar = this.f1182c;
            Context context = this.f1180a;
            C0315c c0315c = this.f1181b;
            cVar.getClass();
            K0.d dVarA = AbstractC0314b.a(context, c0315c);
            int i2 = dVarA.f378c;
            if (i2 != 0) {
                throw new RuntimeException("fetchFonts failed (" + i2 + ")");
            }
            x.h[] hVarArr = (x.h[]) dVarA.f379d;
            if (hVarArr == null || hVarArr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return hVarArr[0];
        } catch (PackageManager.NameNotFoundException e2) {
            throw new RuntimeException("provider not found", e2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.emoji2.text.j
    public final void t(AbstractC0143f abstractC0143f) {
        synchronized (this.f1183d) {
            this.h = abstractC0143f;
        }
        b();
    }
}
