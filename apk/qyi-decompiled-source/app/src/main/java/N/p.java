package N;

import androidx.work.C0086d;
import androidx.work.D;
import androidx.work.impl.WorkDatabase;
import g0.C0153p;
import java.lang.reflect.Array;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public abstract class p {

    /* renamed from: a, reason: collision with root package name */
    public Object f560a;

    /* renamed from: b, reason: collision with root package name */
    public Object f561b;

    /* renamed from: c, reason: collision with root package name */
    public Object f562c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public p(WorkDatabase workDatabase) {
        z0.i.e(workDatabase, "database");
        this.f560a = workDatabase;
        this.f561b = new AtomicBoolean(false);
        this.f562c = new m0.e(new o(0, this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean o(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
                return false;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public S.i a() {
        ((WorkDatabase) this.f560a).a();
        return ((AtomicBoolean) this.f561b).compareAndSet(false, true) ? (S.i) ((m0.e) this.f562c).a() : m();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public D b() {
        D dC = c();
        C0086d c0086d = ((C0153p) this.f561b).f1913j;
        boolean z2 = (c0086d.h.isEmpty() ^ true) || c0086d.f1465d || c0086d.f1463b || c0086d.f1464c;
        C0153p c0153p = (C0153p) this.f561b;
        if (c0153p.f1920q) {
            if (!(!z2)) {
                throw new IllegalArgumentException("Expedited jobs only support network and storage constraints".toString());
            }
            if (c0153p.f1911g > 0) {
                throw new IllegalArgumentException("Expedited jobs cannot be delayed".toString());
            }
        }
        UUID uuidRandomUUID = UUID.randomUUID();
        z0.i.d(uuidRandomUUID, "randomUUID()");
        this.f560a = uuidRandomUUID;
        String string = uuidRandomUUID.toString();
        z0.i.d(string, "id.toString()");
        C0153p c0153p2 = (C0153p) this.f561b;
        z0.i.e(c0153p2, "other");
        this.f561b = new C0153p(string, c0153p2.f1906b, c0153p2.f1907c, c0153p2.f1908d, new androidx.work.h(c0153p2.f1909e), new androidx.work.h(c0153p2.f1910f), c0153p2.f1911g, c0153p2.h, c0153p2.f1912i, new C0086d(c0153p2.f1913j), c0153p2.f1914k, c0153p2.f1915l, c0153p2.f1916m, c0153p2.f1917n, c0153p2.f1918o, c0153p2.f1919p, c0153p2.f1920q, c0153p2.f1921r, c0153p2.f1922s, c0153p2.f1924u, c0153p2.f1925v, c0153p2.f1926w, 524288);
        return dC;
    }

    public abstract D c();

    public abstract void d();

    public abstract Object e(int i2, int i3);

    public abstract Map f();

    public abstract int g();

    public abstract int h(Object obj);

    public abstract int i(Object obj);

    public abstract void j(Object obj, Object obj2);

    public abstract void k(int i2);

    public abstract Object l(int i2, Object obj);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public S.i m() {
        String strN = n();
        WorkDatabase workDatabase = (WorkDatabase) this.f560a;
        workDatabase.getClass();
        workDatabase.a();
        workDatabase.b();
        return workDatabase.h().h().g(strN);
    }

    public abstract String n();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void p(S.i iVar) {
        z0.i.e(iVar, "statement");
        if (iVar == ((S.i) ((m0.e) this.f562c).a())) {
            ((AtomicBoolean) this.f561b).set(false);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Object[] q(Object[] objArr, int i2) {
        int iG = g();
        if (objArr.length < iG) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), iG);
        }
        for (int i3 = 0; i3 < iG; i3++) {
            objArr[i3] = e(i3, i2);
        }
        if (objArr.length > iG) {
            objArr[iG] = null;
        }
        return objArr;
    }
}
