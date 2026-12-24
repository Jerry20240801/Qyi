package androidx.work;

import a.AbstractC0052a;
import android.content.Context;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class WorkManagerInitializer implements U.b {

    /* renamed from: a, reason: collision with root package name */
    public static final String f1438a = s.f("WrkMgrInitializer");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // U.b
    public final List a() {
        return Collections.emptyList();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // U.b
    public final Object b(Context context) {
        s.d().a(f1438a, "Initializing WorkManager with default configuration.");
        C0083a c0083a = new C0083a(new t());
        synchronized (Y.t.f752o) {
            try {
                Y.t tVar = Y.t.f750m;
                if (tVar != null && Y.t.f751n != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
                if (tVar == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (Y.t.f751n == null) {
                        Y.t.f751n = AbstractC0052a.g(applicationContext, c0083a);
                    }
                    Y.t.f750m = Y.t.f751n;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return Y.t.J(context);
    }
}
