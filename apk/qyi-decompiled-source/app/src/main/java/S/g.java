package S;

import N.l;
import N.o;
import android.content.Context;

/* loaded from: classes.dex */
public final class g implements R.c {

    /* renamed from: b, reason: collision with root package name */
    public final Context f664b;

    /* renamed from: c, reason: collision with root package name */
    public final String f665c;

    /* renamed from: d, reason: collision with root package name */
    public final l f666d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f667e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f668f;

    /* renamed from: g, reason: collision with root package name */
    public final m0.e f669g;
    public boolean h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public g(Context context, String str, l lVar, boolean z2, boolean z3) {
        z0.i.e(context, "context");
        z0.i.e(lVar, "callback");
        this.f664b = context;
        this.f665c = str;
        this.f666d = lVar;
        this.f667e = z2;
        this.f668f = z3;
        this.f669g = new m0.e(new o(1, this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final f a() {
        return (f) this.f669g.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f669g.f2621c != m0.f.f2623a) {
            a().close();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // R.c
    public final c h() {
        return a().a(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // R.c
    public final void setWriteAheadLoggingEnabled(boolean z2) {
        if (this.f669g.f2621c != m0.f.f2623a) {
            f fVarA = a();
            z0.i.e(fVarA, "sQLiteOpenHelper");
            fVarA.setWriteAheadLoggingEnabled(z2);
        }
        this.h = z2;
    }
}
