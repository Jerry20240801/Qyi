package androidx.lifecycle;

import A.C0003d;
import android.os.Handler;

/* loaded from: classes.dex */
public final class E implements InterfaceC0079t {

    /* renamed from: i, reason: collision with root package name */
    public static final E f1335i = new E();

    /* renamed from: a, reason: collision with root package name */
    public int f1336a;

    /* renamed from: b, reason: collision with root package name */
    public int f1337b;

    /* renamed from: e, reason: collision with root package name */
    public Handler f1340e;

    /* renamed from: c, reason: collision with root package name */
    public boolean f1338c = true;

    /* renamed from: d, reason: collision with root package name */
    public boolean f1339d = true;

    /* renamed from: f, reason: collision with root package name */
    public final C0081v f1341f = new C0081v(this);

    /* renamed from: g, reason: collision with root package name */
    public final androidx.activity.b f1342g = new androidx.activity.b(4, this);
    public final C0003d h = new C0003d(13, this);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        int i2 = this.f1337b + 1;
        this.f1337b = i2;
        if (i2 == 1) {
            if (this.f1338c) {
                this.f1341f.e(EnumC0073m.ON_RESUME);
                this.f1338c = false;
            } else {
                Handler handler = this.f1340e;
                z0.i.b(handler);
                handler.removeCallbacks(this.f1342g);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.lifecycle.InterfaceC0079t
    public final AbstractC0075o getLifecycle() {
        return this.f1341f;
    }
}
