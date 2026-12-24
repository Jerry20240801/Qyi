package Q;

import android.os.Bundle;
import androidx.lifecycle.AbstractC0075o;
import androidx.lifecycle.C0081v;
import androidx.lifecycle.EnumC0073m;
import androidx.lifecycle.EnumC0074n;
import androidx.lifecycle.InterfaceC0079t;
import androidx.lifecycle.r;
import androidx.savedstate.Recreator;
import java.util.Map;
import m.C0254d;
import m.C0256f;
import z0.i;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final g f638a;

    /* renamed from: b, reason: collision with root package name */
    public final e f639b = new e();

    /* renamed from: c, reason: collision with root package name */
    public boolean f640c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public f(g gVar) {
        this.f638a = gVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        g gVar = this.f638a;
        AbstractC0075o lifecycle = gVar.getLifecycle();
        if (((C0081v) lifecycle).f1407c != EnumC0074n.f1397c) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage".toString());
        }
        lifecycle.a(new Recreator(gVar));
        final e eVar = this.f639b;
        eVar.getClass();
        if (!(!eVar.f633b)) {
            throw new IllegalStateException("SavedStateRegistry was already attached.".toString());
        }
        lifecycle.a(new r() { // from class: Q.b
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // androidx.lifecycle.r
            public final void b(InterfaceC0079t interfaceC0079t, EnumC0073m enumC0073m) {
                e eVar2 = eVar;
                i.e(eVar2, "this$0");
                if (enumC0073m == EnumC0073m.ON_START) {
                    eVar2.f637f = true;
                } else if (enumC0073m == EnumC0073m.ON_STOP) {
                    eVar2.f637f = false;
                }
            }
        });
        eVar.f633b = true;
        this.f640c = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(Bundle bundle) {
        if (!this.f640c) {
            a();
        }
        C0081v c0081v = (C0081v) this.f638a.getLifecycle();
        if (!(!(c0081v.f1407c.compareTo(EnumC0074n.f1399e) >= 0))) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + c0081v.f1407c).toString());
        }
        e eVar = this.f639b;
        if (!eVar.f633b) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).".toString());
        }
        if (!(!eVar.f635d)) {
            throw new IllegalStateException("SavedStateRegistry was already restored.".toString());
        }
        eVar.f634c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        eVar.f635d = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(Bundle bundle) {
        i.e(bundle, "outBundle");
        e eVar = this.f639b;
        eVar.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = eVar.f634c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        C0256f c0256f = eVar.f632a;
        c0256f.getClass();
        C0254d c0254d = new C0254d(c0256f);
        c0256f.f2615d.put(c0254d, Boolean.FALSE);
        while (c0254d.hasNext()) {
            Map.Entry entry = (Map.Entry) c0254d.next();
            bundle2.putBundle((String) entry.getKey(), ((d) entry.getValue()).a());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }
}
