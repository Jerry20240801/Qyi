package androidx.fragment.app;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f1321a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f1322b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f1323c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public w f1324d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        Iterator it = this.f1322b.values().iterator();
        while (it.hasNext()) {
            I0.a.d(it.next());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ArrayList b() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f1322b.values().iterator();
        while (it.hasNext()) {
            I0.a.d(it.next());
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final List c() {
        ArrayList arrayList;
        if (this.f1321a.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.f1321a) {
            arrayList = new ArrayList(this.f1321a);
        }
        return arrayList;
    }
}
