package Y;

import androidx.work.C0083a;
import androidx.work.impl.WorkDatabase;
import g0.C0153p;
import g0.C0154q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public static final String f735a = androidx.work.s.f("Schedulers");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(C0154q c0154q, androidx.work.t tVar, ArrayList arrayList) {
        if (arrayList.size() > 0) {
            tVar.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                c0154q.k(((C0153p) it.next()).f1905a, jCurrentTimeMillis);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void b(C0083a c0083a, WorkDatabase workDatabase, List list) {
        if (list == null || list.size() == 0) {
            return;
        }
        C0154q c0154qU = workDatabase.u();
        workDatabase.c();
        try {
            ArrayList arrayListD = c0154qU.d();
            a(c0154qU, c0083a.f1450c, arrayListD);
            ArrayList arrayListC = c0154qU.c(c0083a.f1456j);
            a(c0154qU, c0083a.f1450c, arrayListC);
            arrayListC.addAll(arrayListD);
            ArrayList arrayListB = c0154qU.b();
            workDatabase.p();
            workDatabase.k();
            if (arrayListC.size() > 0) {
                C0153p[] c0153pArr = (C0153p[]) arrayListC.toArray(new C0153p[arrayListC.size()]);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    j jVar = (j) it.next();
                    if (jVar.d()) {
                        jVar.e(c0153pArr);
                    }
                }
            }
            if (arrayListB.size() > 0) {
                C0153p[] c0153pArr2 = (C0153p[]) arrayListB.toArray(new C0153p[arrayListB.size()]);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    j jVar2 = (j) it2.next();
                    if (!jVar2.d()) {
                        jVar2.e(c0153pArr2);
                    }
                }
            }
        } catch (Throwable th) {
            workDatabase.k();
            throw th;
        }
    }
}
