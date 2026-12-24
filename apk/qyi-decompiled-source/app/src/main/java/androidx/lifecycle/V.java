package androidx.lifecycle;

import java.io.Closeable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public final class V {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f1386a = new LinkedHashMap();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        for (Q q2 : this.f1386a.values()) {
            q2.f1374c = true;
            HashMap map = q2.f1372a;
            if (map != null) {
                synchronized (map) {
                    try {
                        Iterator it = q2.f1372a.values().iterator();
                        while (it.hasNext()) {
                            Q.a(it.next());
                        }
                    } finally {
                    }
                }
            }
            LinkedHashSet linkedHashSet = q2.f1373b;
            if (linkedHashSet != null) {
                synchronized (linkedHashSet) {
                    try {
                        Iterator it2 = q2.f1373b.iterator();
                        while (it2.hasNext()) {
                            Q.a((Closeable) it2.next());
                        }
                    } finally {
                    }
                }
            }
            q2.b();
        }
        this.f1386a.clear();
    }
}
