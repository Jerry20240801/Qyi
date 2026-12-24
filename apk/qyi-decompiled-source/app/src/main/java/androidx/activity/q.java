package androidx.activity;

import android.os.Build;
import n0.C0272d;

/* loaded from: classes.dex */
public final class q implements a {

    /* renamed from: b, reason: collision with root package name */
    public final m f902b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f903c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public q(r rVar, m mVar) {
        z0.i.e(mVar, "onBackPressedCallback");
        this.f903c = rVar;
        this.f902b = mVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.activity.a
    public final void cancel() {
        r rVar = this.f903c;
        C0272d c0272d = rVar.f905b;
        m mVar = this.f902b;
        c0272d.remove(mVar);
        mVar.removeCancellable(this);
        if (Build.VERSION.SDK_INT >= 33) {
            mVar.setEnabledChangedCallback$activity_release(null);
            rVar.c();
        }
    }
}
