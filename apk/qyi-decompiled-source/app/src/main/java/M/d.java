package M;

import java.util.concurrent.Executor;
import l.C0247a;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements Executor {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f471b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f471b) {
            case 0:
                runnable.run();
                break;
            default:
                C0247a.C().f2597a.f2600b.execute(runnable);
                break;
        }
    }
}
