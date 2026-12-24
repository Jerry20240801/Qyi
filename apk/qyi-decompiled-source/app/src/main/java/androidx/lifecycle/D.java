package androidx.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* loaded from: classes.dex */
public final class D extends AbstractC0067g {
    final /* synthetic */ E this$0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public D(E e2) {
        this.this$0 = e2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.lifecycle.AbstractC0067g, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        z0.i.e(activity, "activity");
        if (Build.VERSION.SDK_INT < 29) {
            int i2 = H.f1343b;
            Fragment fragmentFindFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            z0.i.c(fragmentFindFragmentByTag, "null cannot be cast to non-null type androidx.lifecycle.ReportFragment");
            ((H) fragmentFindFragmentByTag).f1344a = this.this$0.h;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.lifecycle.AbstractC0067g, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        z0.i.e(activity, "activity");
        E e2 = this.this$0;
        int i2 = e2.f1337b - 1;
        e2.f1337b = i2;
        if (i2 == 0) {
            Handler handler = e2.f1340e;
            z0.i.b(handler);
            handler.postDelayed(e2.f1342g, 700L);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        z0.i.e(activity, "activity");
        B.a(activity, new C(this.this$0));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.lifecycle.AbstractC0067g, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        z0.i.e(activity, "activity");
        E e2 = this.this$0;
        int i2 = e2.f1336a - 1;
        e2.f1336a = i2;
        if (i2 == 0 && e2.f1338c) {
            e2.f1341f.e(EnumC0073m.ON_STOP);
            e2.f1339d = true;
        }
    }
}
