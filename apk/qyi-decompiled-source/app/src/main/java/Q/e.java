package Q;

import android.os.Bundle;
import androidx.lifecycle.C0070j;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import m.C0252b;
import m.C0253c;
import m.C0256f;
import z0.i;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: b, reason: collision with root package name */
    public boolean f633b;

    /* renamed from: c, reason: collision with root package name */
    public Bundle f634c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f635d;

    /* renamed from: e, reason: collision with root package name */
    public a f636e;

    /* renamed from: a, reason: collision with root package name */
    public final C0256f f632a = new C0256f();

    /* renamed from: f, reason: collision with root package name */
    public boolean f637f = true;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Bundle a(String str) {
        if (!this.f635d) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component".toString());
        }
        Bundle bundle = this.f634c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(str);
        Bundle bundle3 = this.f634c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.f634c;
        if (bundle4 == null || bundle4.isEmpty()) {
            this.f634c = null;
        }
        return bundle2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final d b() {
        String str;
        d dVar;
        Iterator it = this.f632a.iterator();
        do {
            C0252b c0252b = (C0252b) it;
            if (!c0252b.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) c0252b.next();
            i.d(entry, "components");
            str = (String) entry.getKey();
            dVar = (d) entry.getValue();
        } while (!i.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return dVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(String str, d dVar) {
        Object obj;
        i.e(str, "key");
        i.e(dVar, "provider");
        C0256f c0256f = this.f632a;
        C0253c c0253cA = c0256f.a(str);
        if (c0253cA != null) {
            obj = c0253cA.f2607b;
        } else {
            C0253c c0253c = new C0253c(str, dVar);
            c0256f.f2616e++;
            C0253c c0253c2 = c0256f.f2614c;
            if (c0253c2 == null) {
                c0256f.f2613b = c0253c;
                c0256f.f2614c = c0253c;
            } else {
                c0253c2.f2608c = c0253c;
                c0253c.f2609d = c0253c2;
                c0256f.f2614c = c0253c;
            }
            obj = null;
        }
        if (((d) obj) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered".toString());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() throws NoSuchMethodException, SecurityException {
        if (!this.f637f) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState".toString());
        }
        a aVar = this.f636e;
        if (aVar == null) {
            aVar = new a(this);
        }
        this.f636e = aVar;
        try {
            C0070j.class.getDeclaredConstructor(null);
            a aVar2 = this.f636e;
            if (aVar2 != null) {
                ((LinkedHashSet) aVar2.f630b).add(C0070j.class.getName());
            }
        } catch (NoSuchMethodException e2) {
            throw new IllegalArgumentException("Class " + C0070j.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
        }
    }
}
