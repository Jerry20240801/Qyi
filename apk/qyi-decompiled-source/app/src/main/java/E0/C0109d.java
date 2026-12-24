package e0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import g.z;

/* renamed from: e0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0109d extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1619a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1620b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C0109d(int i2, Object obj) {
        this.f1619a = i2;
        this.f1620b = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        switch (this.f1619a) {
            case 0:
                z0.i.e(context, "context");
                z0.i.e(intent, "intent");
                ((C0106a) this.f1620b).f(intent);
                break;
            default:
                ((z) this.f1620b).g();
                break;
        }
    }
}
