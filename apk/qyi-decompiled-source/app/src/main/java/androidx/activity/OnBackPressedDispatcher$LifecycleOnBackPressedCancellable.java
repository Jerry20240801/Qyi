package androidx.activity;

import android.os.Build;
import androidx.lifecycle.AbstractC0075o;
import androidx.lifecycle.EnumC0073m;
import androidx.lifecycle.InterfaceC0079t;

/* loaded from: classes.dex */
final class OnBackPressedDispatcher$LifecycleOnBackPressedCancellable implements androidx.lifecycle.r, a {

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC0075o f877b;

    /* renamed from: c, reason: collision with root package name */
    public final m f878c;

    /* renamed from: d, reason: collision with root package name */
    public q f879d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f880e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public OnBackPressedDispatcher$LifecycleOnBackPressedCancellable(r rVar, AbstractC0075o abstractC0075o, m mVar) {
        z0.i.e(mVar, "onBackPressedCallback");
        this.f880e = rVar;
        this.f877b = abstractC0075o;
        this.f878c = mVar;
        abstractC0075o.a(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.lifecycle.r
    public final void b(InterfaceC0079t interfaceC0079t, EnumC0073m enumC0073m) {
        if (enumC0073m != EnumC0073m.ON_START) {
            if (enumC0073m != EnumC0073m.ON_STOP) {
                if (enumC0073m == EnumC0073m.ON_DESTROY) {
                    cancel();
                    return;
                }
                return;
            } else {
                q qVar = this.f879d;
                if (qVar != null) {
                    qVar.cancel();
                    return;
                }
                return;
            }
        }
        r rVar = this.f880e;
        rVar.getClass();
        m mVar = this.f878c;
        z0.i.e(mVar, "onBackPressedCallback");
        rVar.f905b.c(mVar);
        q qVar2 = new q(rVar, mVar);
        mVar.addCancellable(qVar2);
        if (Build.VERSION.SDK_INT >= 33) {
            rVar.c();
            mVar.setEnabledChangedCallback$activity_release(rVar.f906c);
        }
        this.f879d = qVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.activity.a
    public final void cancel() {
        this.f877b.b(this);
        this.f878c.removeCancellable(this);
        q qVar = this.f879d;
        if (qVar != null) {
            qVar.cancel();
        }
        this.f879d = null;
    }
}
