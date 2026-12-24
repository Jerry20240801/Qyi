package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.List;

/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements U.b {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // U.b
    public final List a() {
        return n0.n.f2678b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // U.b
    public final Object b(Context context) {
        z0.i.e(context, "context");
        U.a aVarC = U.a.c(context);
        z0.i.d(aVarC, "getInstance(context)");
        if (!aVarC.f680b.contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml".toString());
        }
        if (!AbstractC0077q.f1402a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            z0.i.c(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new C0076p());
        }
        E e2 = E.f1335i;
        e2.getClass();
        e2.f1340e = new Handler();
        e2.f1341f.e(EnumC0073m.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        z0.i.c(applicationContext2, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new D(e2));
        return e2;
    }
}
