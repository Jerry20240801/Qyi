package androidx.emoji2.text;

import g0.AbstractC0143f;
import g0.C0146i;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes.dex */
public final class l extends AbstractC0143f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC0143f f1171a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ThreadPoolExecutor f1172b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public l(AbstractC0143f abstractC0143f, ThreadPoolExecutor threadPoolExecutor) {
        this.f1171a = abstractC0143f;
        this.f1172b = threadPoolExecutor;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g0.AbstractC0143f
    public final void u(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.f1172b;
        try {
            this.f1171a.u(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g0.AbstractC0143f
    public final void v(C0146i c0146i) {
        ThreadPoolExecutor threadPoolExecutor = this.f1172b;
        try {
            this.f1171a.v(c0146i);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
