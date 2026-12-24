package androidx.lifecycle;

import android.os.Bundle;
import java.util.Map;

/* loaded from: classes.dex */
public final class L implements Q.d {

    /* renamed from: a, reason: collision with root package name */
    public final Q.e f1355a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f1356b;

    /* renamed from: c, reason: collision with root package name */
    public Bundle f1357c;

    /* renamed from: d, reason: collision with root package name */
    public final m0.e f1358d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public L(Q.e eVar, androidx.fragment.app.i iVar) {
        z0.i.e(eVar, "savedStateRegistry");
        this.f1355a = eVar;
        this.f1358d = new m0.e(new N.o(2, iVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // Q.d
    public final Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f1357c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((M) this.f1358d.a()).f1361d.entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleA = ((I) entry.getValue()).f1350e.a();
            if (!z0.i.a(bundleA, Bundle.EMPTY)) {
                bundle.putBundle(str, bundleA);
            }
        }
        this.f1356b = false;
        return bundle;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        if (this.f1356b) {
            return;
        }
        Bundle bundleA = this.f1355a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f1357c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        if (bundleA != null) {
            bundle.putAll(bundleA);
        }
        this.f1357c = bundle;
        this.f1356b = true;
    }
}
