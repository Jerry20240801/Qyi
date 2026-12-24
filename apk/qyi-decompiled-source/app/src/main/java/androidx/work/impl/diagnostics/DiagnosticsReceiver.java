package androidx.work.impl.diagnostics;

import Y.o;
import Y.t;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;
import androidx.work.s;
import androidx.work.u;
import androidx.work.v;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public static final String f1507a = s.f("DiagnosticsRcvr");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        s sVarD = s.d();
        String str = f1507a;
        sVarD.a(str, "Requesting diagnostics");
        try {
            t tVarJ = t.J(context);
            List listSingletonList = Collections.singletonList((v) new u(DiagnosticsWorker.class, 0).b());
            if (listSingletonList.isEmpty()) {
                throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
            }
            new o(tVarJ, null, 2, listSingletonList).J();
        } catch (IllegalStateException e2) {
            s.d().c(str, "WorkManager is not initialized", e2);
        }
    }
}
