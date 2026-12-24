package A;

import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final Runnable f82a;

    /* renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f83b = new CopyOnWriteArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f84c = new HashMap();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public r(Runnable runnable) {
        this.f82a = runnable;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        Iterator it = this.f83b.iterator();
        while (it.hasNext()) {
            androidx.fragment.app.t tVar = ((androidx.fragment.app.p) ((InterfaceC0018t) it.next())).f1261a;
            if (tVar.f1288q >= 1) {
                Iterator it2 = tVar.f1275c.c().iterator();
                while (it2.hasNext()) {
                    I0.a.d(it2.next());
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        Iterator it = this.f83b.iterator();
        while (it.hasNext()) {
            androidx.fragment.app.t tVar = ((androidx.fragment.app.p) ((InterfaceC0018t) it.next())).f1261a;
            if (tVar.f1288q >= 1) {
                Iterator it2 = tVar.f1275c.c().iterator();
                while (it2.hasNext()) {
                    I0.a.d(it2.next());
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        Iterator it = this.f83b.iterator();
        while (it.hasNext()) {
            androidx.fragment.app.t tVar = ((androidx.fragment.app.p) ((InterfaceC0018t) it.next())).f1261a;
            if (tVar.f1288q >= 1) {
                Iterator it2 = tVar.f1275c.c().iterator();
                while (it2.hasNext()) {
                    I0.a.d(it2.next());
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(InterfaceC0018t interfaceC0018t) {
        this.f83b.remove(interfaceC0018t);
        C0016q c0016q = (C0016q) this.f84c.remove(interfaceC0018t);
        if (c0016q != null) {
            c0016q.f78a.b(c0016q.f79b);
            c0016q.f79b = null;
        }
        this.f82a.run();
    }
}
