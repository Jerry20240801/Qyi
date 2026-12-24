package androidx.lifecycle;

import android.app.Activity;

/* loaded from: classes.dex */
public final class C extends AbstractC0067g {
    final /* synthetic */ E this$0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C(E e2) {
        this.this$0 = e2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity) {
        z0.i.e(activity, "activity");
        this.this$0.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostStarted(Activity activity) {
        z0.i.e(activity, "activity");
        E e2 = this.this$0;
        int i2 = e2.f1336a + 1;
        e2.f1336a = i2;
        if (i2 == 1 && e2.f1339d) {
            e2.f1341f.e(EnumC0073m.ON_START);
            e2.f1339d = false;
        }
    }
}
