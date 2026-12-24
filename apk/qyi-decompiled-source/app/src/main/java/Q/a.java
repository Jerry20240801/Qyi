package Q;

import android.os.Bundle;
import g.AbstractActivityC0133k;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import z0.i;

/* loaded from: classes.dex */
public final class a implements d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f629a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Object f630b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public a(e eVar) {
        i.e(eVar, "registry");
        this.f630b = new LinkedHashSet();
        eVar.c("androidx.savedstate.Restarter", this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // Q.d
    public final Bundle a() {
        switch (this.f629a) {
            case 0:
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("classes_to_restore", new ArrayList<>((LinkedHashSet) this.f630b));
                return bundle;
            default:
                Bundle bundle2 = new Bundle();
                ((AbstractActivityC0133k) this.f630b).getDelegate().getClass();
                return bundle2;
        }
    }

    public a(AbstractActivityC0133k abstractActivityC0133k) {
        this.f630b = abstractActivityC0133k;
    }
}
