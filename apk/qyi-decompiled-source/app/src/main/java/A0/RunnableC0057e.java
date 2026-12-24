package a0;

import Y.n;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import androidx.work.s;
import h0.m;
import java.util.concurrent.Callable;
import z.InterfaceC0319a;

/* renamed from: a0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0057e implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f832b = 2;

    /* renamed from: c, reason: collision with root package name */
    public Object f833c;

    /* renamed from: d, reason: collision with root package name */
    public Object f834d;

    /* renamed from: e, reason: collision with root package name */
    public Object f835e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ RunnableC0057e() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() throws Exception {
        Object objCall;
        switch (this.f832b) {
            case 0:
                BroadcastReceiver.PendingResult pendingResult = (BroadcastReceiver.PendingResult) this.f835e;
                Context context = (Context) this.f834d;
                Intent intent = (Intent) this.f833c;
                try {
                    boolean booleanExtra = intent.getBooleanExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", false);
                    boolean booleanExtra2 = intent.getBooleanExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", false);
                    boolean booleanExtra3 = intent.getBooleanExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", false);
                    boolean booleanExtra4 = intent.getBooleanExtra("KEY_NETWORK_STATE_PROXY_ENABLED", false);
                    s.d().a(ConstraintProxyUpdateReceiver.f1497a, "Updating proxies: (BatteryNotLowProxy (" + booleanExtra + "), BatteryChargingProxy (" + booleanExtra2 + "), StorageNotLowProxy (" + booleanExtra3 + "), NetworkStateProxy (" + booleanExtra4 + "), ");
                    m.a(context, ConstraintProxy$BatteryNotLowProxy.class, booleanExtra);
                    m.a(context, ConstraintProxy$BatteryChargingProxy.class, booleanExtra2);
                    m.a(context, ConstraintProxy$StorageNotLowProxy.class, booleanExtra3);
                    m.a(context, ConstraintProxy$NetworkStateProxy.class, booleanExtra4);
                    return;
                } finally {
                    pendingResult.finish();
                }
            case 1:
                ((Y.h) this.f833c).i((n) this.f834d, (E.h) this.f835e);
                return;
            default:
                try {
                    objCall = ((Callable) this.f833c).call();
                } catch (Exception unused) {
                    objCall = null;
                }
                ((Handler) this.f835e).post(new L0.i((x.e) ((InterfaceC0319a) this.f834d), objCall, 12, false));
                return;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public RunnableC0057e(Y.h hVar, n nVar, E.h hVar2) {
        z0.i.e(hVar, "processor");
        this.f833c = hVar;
        this.f834d = nVar;
        this.f835e = hVar2;
    }

    public RunnableC0057e(Intent intent, Context context, BroadcastReceiver.PendingResult pendingResult) {
        this.f833c = intent;
        this.f834d = context;
        this.f835e = pendingResult;
    }
}
