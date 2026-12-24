package androidx.lifecycle;

import A.C0003d;
import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;

/* loaded from: classes.dex */
public final class H extends Fragment {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f1343b = 0;

    /* renamed from: a, reason: collision with root package name */
    public C0003d f1344a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(EnumC0073m enumC0073m) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            z0.i.d(activity, "activity");
            K.d(activity, enumC0073m);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(EnumC0073m.ON_CREATE);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        a(EnumC0073m.ON_DESTROY);
        this.f1344a = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Fragment
    public final void onPause() {
        super.onPause();
        a(EnumC0073m.ON_PAUSE);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        C0003d c0003d = this.f1344a;
        if (c0003d != null) {
            ((E) c0003d.f35b).a();
        }
        a(EnumC0073m.ON_RESUME);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        C0003d c0003d = this.f1344a;
        if (c0003d != null) {
            E e2 = (E) c0003d.f35b;
            int i2 = e2.f1336a + 1;
            e2.f1336a = i2;
            if (i2 == 1 && e2.f1339d) {
                e2.f1341f.e(EnumC0073m.ON_START);
                e2.f1339d = false;
            }
        }
        a(EnumC0073m.ON_START);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        a(EnumC0073m.ON_STOP);
    }
}
