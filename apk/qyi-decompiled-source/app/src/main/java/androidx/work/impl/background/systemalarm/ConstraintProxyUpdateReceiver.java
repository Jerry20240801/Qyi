package androidx.work.impl.background.systemalarm;

import Y.t;
import a0.RunnableC0057e;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.s;

/* loaded from: classes.dex */
public class ConstraintProxyUpdateReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public static final String f1497a = s.f("ConstrntProxyUpdtRecvr");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action = intent != null ? intent.getAction() : null;
        if ("androidx.work.impl.background.systemalarm.UpdateProxies".equals(action)) {
            t.J(context).f756f.a(new RunnableC0057e(intent, context, goAsync()));
        } else {
            s.d().a(f1497a, "Ignoring unknown action " + action);
        }
    }
}
