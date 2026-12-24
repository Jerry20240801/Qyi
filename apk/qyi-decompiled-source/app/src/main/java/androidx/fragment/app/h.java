package androidx.fragment.app;

import A.InterfaceC0013n;
import A.InterfaceC0018t;
import android.content.Context;
import android.os.Handler;
import androidx.lifecycle.AbstractC0075o;
import androidx.lifecycle.InterfaceC0079t;
import androidx.lifecycle.V;
import androidx.lifecycle.W;
import g.AbstractActivityC0133k;
import z.InterfaceC0319a;

/* loaded from: classes.dex */
public final class h implements r.f, r.g, q.y, q.z, W, InterfaceC0079t, androidx.activity.result.h, Q.g, InterfaceC0013n {

    /* renamed from: a, reason: collision with root package name */
    public final Context f1246a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f1247b;

    /* renamed from: c, reason: collision with root package name */
    public final u f1248c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f1249d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public h(AbstractActivityC0133k abstractActivityC0133k) {
        this.f1249d = abstractActivityC0133k;
        Handler handler = new Handler();
        this.f1248c = new u();
        this.f1246a = abstractActivityC0133k;
        this.f1247b = handler;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(InterfaceC0018t interfaceC0018t) {
        this.f1249d.addMenuProvider(interfaceC0018t);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(InterfaceC0319a interfaceC0319a) {
        this.f1249d.addOnConfigurationChangedListener(interfaceC0319a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(InterfaceC0319a interfaceC0319a) {
        this.f1249d.addOnMultiWindowModeChangedListener(interfaceC0319a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(InterfaceC0319a interfaceC0319a) {
        this.f1249d.addOnPictureInPictureModeChangedListener(interfaceC0319a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(InterfaceC0319a interfaceC0319a) {
        this.f1249d.addOnTrimMemoryListener(interfaceC0319a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(InterfaceC0018t interfaceC0018t) {
        this.f1249d.removeMenuProvider(interfaceC0018t);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(InterfaceC0319a interfaceC0319a) {
        this.f1249d.removeOnConfigurationChangedListener(interfaceC0319a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.lifecycle.InterfaceC0079t
    public final AbstractC0075o getLifecycle() {
        return this.f1249d.mFragmentLifecycleRegistry;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // Q.g
    public final Q.e getSavedStateRegistry() {
        return this.f1249d.getSavedStateRegistry();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.lifecycle.W
    public final V getViewModelStore() {
        return this.f1249d.getViewModelStore();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(InterfaceC0319a interfaceC0319a) {
        this.f1249d.removeOnMultiWindowModeChangedListener(interfaceC0319a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(InterfaceC0319a interfaceC0319a) {
        this.f1249d.removeOnPictureInPictureModeChangedListener(interfaceC0319a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(InterfaceC0319a interfaceC0319a) {
        this.f1249d.removeOnTrimMemoryListener(interfaceC0319a);
    }
}
