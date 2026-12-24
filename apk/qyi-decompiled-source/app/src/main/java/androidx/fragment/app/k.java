package androidx.fragment.app;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final h f1254a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public k(h hVar) {
        this.f1254a = hVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        u uVar = this.f1254a.f1248c;
        if (uVar.f1289r == null) {
            return;
        }
        uVar.f1296y = false;
        uVar.f1297z = false;
        uVar.f1271E.getClass();
        Iterator it = uVar.f1275c.c().iterator();
        while (it.hasNext()) {
            I0.a.d(it.next());
        }
    }
}
