package h0;

import androidx.work.impl.WorkDatabase;
import androidx.work.z;
import g0.C0140c;
import g0.C0142e;
import g0.C0145h;
import g0.C0154q;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: h0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractRunnableC0160d implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final C0142e f1950b = new C0142e();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(Y.t tVar, String str) {
        Y.v vVarB;
        WorkDatabase workDatabase = tVar.f755e;
        C0154q c0154qU = workDatabase.u();
        C0140c c0140cF = workDatabase.f();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            int iG = c0154qU.g(str2);
            if (iG != 3 && iG != 4) {
                WorkDatabase workDatabase2 = c0154qU.f1927a;
                workDatabase2.b();
                C0145h c0145h = c0154qU.f1931e;
                S.i iVarA = c0145h.a();
                if (str2 == null) {
                    iVarA.d(1);
                } else {
                    iVarA.e(str2, 1);
                }
                workDatabase2.c();
                try {
                    iVarA.b();
                    workDatabase2.p();
                } finally {
                    workDatabase2.k();
                    c0145h.p(iVarA);
                }
            }
            linkedList.addAll(c0140cF.c(str2));
        }
        Y.h hVar = tVar.h;
        synchronized (hVar.f724k) {
            androidx.work.s.d().a(Y.h.f714l, "Processor cancelling " + str);
            hVar.f722i.add(str);
            vVarB = hVar.b(str);
        }
        Y.h.d(str, vVarB, 1);
        Iterator it = tVar.f757g.iterator();
        while (it.hasNext()) {
            ((Y.j) it.next()).b(str);
        }
    }

    public abstract void b();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        C0142e c0142e = this.f1950b;
        try {
            b();
            c0142e.d(z.f1529a);
        } catch (Throwable th) {
            c0142e.d(new androidx.work.w(th));
        }
    }
}
