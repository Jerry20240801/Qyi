package androidx.work;

import android.content.Context;

/* loaded from: classes.dex */
public abstract class G {

    /* renamed from: a, reason: collision with root package name */
    public static final String f1437a = s.f("WorkerFactory");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final r a(Context context, String str, WorkerParameters workerParameters) {
        Class clsAsSubclass;
        String str2 = f1437a;
        r rVar = null;
        try {
            clsAsSubclass = Class.forName(str).asSubclass(r.class);
        } catch (Throwable th) {
            s.d().c(str2, "Invalid class: " + str, th);
            clsAsSubclass = null;
        }
        if (clsAsSubclass != null) {
            try {
                rVar = (r) clsAsSubclass.getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
            } catch (Throwable th2) {
                s.d().c(str2, "Could not instantiate " + str, th2);
            }
        }
        if (rVar == null || !rVar.isUsed()) {
            return rVar;
        }
        throw new IllegalStateException("WorkerFactory (" + getClass().getName() + ") returned an instance of a ListenableWorker (" + str + ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker.");
    }
}
