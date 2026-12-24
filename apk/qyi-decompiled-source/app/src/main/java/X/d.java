package x;

import android.content.Context;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class d implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2888a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f2889b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f2890c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0315c f2891d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2892e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ d(String str, Context context, C0315c c0315c, int i2, int i3) {
        this.f2888a = i3;
        this.f2889b = str;
        this.f2890c = context;
        this.f2891d = c0315c;
        this.f2892e = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f2888a) {
            case 0:
                return g.a(this.f2889b, this.f2890c, this.f2891d, this.f2892e);
            default:
                try {
                    return g.a(this.f2889b, this.f2890c, this.f2891d, this.f2892e);
                } catch (Throwable unused) {
                    return new f(-3);
                }
        }
    }
}
