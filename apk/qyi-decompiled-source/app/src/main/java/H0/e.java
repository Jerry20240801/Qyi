package h0;

import android.database.Cursor;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.C;
import androidx.work.C0086d;
import androidx.work.C0089g;
import androidx.work.D;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import androidx.work.z;
import g0.C0138a;
import g0.C0139b;
import g0.C0140c;
import g0.C0142e;
import g0.C0148k;
import g0.C0149l;
import g0.C0152o;
import g0.C0153p;
import g0.C0154q;
import g0.C0156s;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.UUID;

/* loaded from: classes.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final String f1951d = androidx.work.s.f("EnqueueRunnable");

    /* renamed from: b, reason: collision with root package name */
    public final Y.o f1952b;

    /* renamed from: c, reason: collision with root package name */
    public final C0142e f1953c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public e(Y.o oVar, C0142e c0142e) {
        this.f1952b = oVar;
        this.f1953c = c0142e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01a3  */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(Y.o oVar) throws Throwable {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        Iterator it;
        boolean z7;
        boolean z8;
        String[] strArr;
        String str;
        long j2;
        D d2;
        boolean z9;
        WorkDatabase workDatabase;
        Iterator it2;
        boolean z10;
        boolean z11;
        boolean z12;
        C0154q c0154q;
        String str2;
        C0154q c0154q2;
        boolean z13;
        boolean z14;
        char c2;
        Y.o oVar2 = oVar;
        oVar.getClass();
        String[] strArr2 = (String[]) Y.o.K(oVar).toArray(new String[0]);
        Y.t tVar = oVar2.f738c;
        tVar.f754d.f1450c.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z15 = strArr2 != null && strArr2.length > 0;
        WorkDatabase workDatabase2 = tVar.f755e;
        if (z15) {
            z3 = false;
            z4 = false;
            z2 = true;
            for (String str3 : strArr2) {
                C0153p c0153pI = workDatabase2.u().i(str3);
                if (c0153pI == null) {
                    androidx.work.s.d().b(f1951d, "Prerequisite " + str3 + " doesn't exist; not enqueuing");
                    break;
                }
                int i2 = c0153pI.f1906b;
                z2 &= i2 == 3;
                if (i2 == 4) {
                    z4 = true;
                } else if (i2 == 6) {
                    z3 = true;
                }
            }
        } else {
            z2 = true;
            z3 = false;
            z4 = false;
        }
        String str4 = oVar2.f739d;
        boolean z16 = !TextUtils.isEmpty(str4);
        if (!z16 || z15) {
            z5 = z16;
            z6 = false;
            it = oVar2.f741f.iterator();
            boolean z17 = z6;
            while (it.hasNext()) {
                D d3 = (D) it.next();
                C0153p c0153p = d3.f1434b;
                if (!z15 || z2) {
                    c0153p.f1917n = jCurrentTimeMillis;
                } else if (z4) {
                    c0153p.f1906b = 4;
                } else if (z3) {
                    c0153p.f1906b = 6;
                } else {
                    c0153p.f1906b = 5;
                }
                if (c0153p.f1906b == 1) {
                    z17 = true;
                }
                C0154q c0154qU = workDatabase2.u();
                Y.t tVar2 = tVar;
                z0.i.e(tVar.f757g, "schedulers");
                if (Build.VERSION.SDK_INT < 26) {
                    C0086d c0086d = c0153p.f1913j;
                    j2 = jCurrentTimeMillis;
                    String name = ConstraintTrackingWorker.class.getName();
                    String str5 = c0153p.f1907c;
                    if (z0.i.a(str5, name) || !(c0086d.f1465d || c0086d.f1466e)) {
                        strArr = strArr2;
                        str = str4;
                        d2 = d3;
                        z9 = z15;
                        workDatabase = workDatabase2;
                        it2 = it;
                        c0154q2 = c0154qU;
                        z10 = z17;
                        z11 = z2;
                        z12 = z3;
                    } else {
                        C0089g c0089g = new C0089g();
                        c0089g.a(c0153p.f1909e.f1477a);
                        it2 = it;
                        c0089g.f1474a.put("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME", str5);
                        androidx.work.h hVar = new androidx.work.h(c0089g.f1474a);
                        androidx.work.h.b(hVar);
                        String name2 = ConstraintTrackingWorker.class.getName();
                        String str6 = (8388587 & 1) != 0 ? c0153p.f1905a : null;
                        int i3 = (8388587 & 2) != 0 ? c0153p.f1906b : 0;
                        if ((8388587 & 4) != 0) {
                            name2 = c0153p.f1907c;
                        }
                        String str7 = c0153p.f1908d;
                        if ((8388587 & 16) != 0) {
                            hVar = c0153p.f1909e;
                        }
                        z10 = z17;
                        androidx.work.h hVar2 = c0153p.f1910f;
                        z11 = z2;
                        z12 = z3;
                        long j3 = c0153p.f1911g;
                        strArr = strArr2;
                        long j4 = c0153p.h;
                        z9 = z15;
                        workDatabase = workDatabase2;
                        long j5 = c0153p.f1912i;
                        str = str4;
                        C0086d c0086d2 = c0153p.f1913j;
                        d2 = d3;
                        c0154q2 = c0154qU;
                        int i4 = (8388587 & 1024) != 0 ? c0153p.f1914k : 0;
                        int i5 = c0153p.f1915l;
                        long j6 = c0153p.f1916m;
                        long j7 = (8388587 & 8192) != 0 ? c0153p.f1917n : 0L;
                        long j8 = c0153p.f1918o;
                        long j9 = c0153p.f1919p;
                        boolean z18 = c0153p.f1920q;
                        int i6 = c0153p.f1921r;
                        int i7 = (8388587 & 262144) != 0 ? c0153p.f1922s : 0;
                        int i8 = (8388587 & 524288) != 0 ? c0153p.f1923t : 0;
                        long j10 = (8388587 & 1048576) != 0 ? c0153p.f1924u : 0L;
                        int i9 = (8388587 & 2097152) != 0 ? c0153p.f1925v : 0;
                        int i10 = c0153p.f1926w;
                        c0153p.getClass();
                        z0.i.e(str6, "id");
                        I0.a.c("state", i3);
                        z0.i.e(name2, "workerClassName");
                        z0.i.e(str7, "inputMergerClassName");
                        z0.i.e(hVar, "input");
                        z0.i.e(hVar2, "output");
                        z0.i.e(c0086d2, "constraints");
                        I0.a.c("backoffPolicy", i5);
                        I0.a.c("outOfQuotaPolicy", i6);
                        c0153p = new C0153p(str6, i3, name2, str7, hVar, hVar2, j3, j4, j5, c0086d2, i4, i5, j6, j7, j8, j9, z18, i6, i7, i8, j10, i9, i10);
                    }
                    c0154q = c0154q2;
                } else {
                    strArr = strArr2;
                    str = str4;
                    j2 = jCurrentTimeMillis;
                    d2 = d3;
                    z9 = z15;
                    workDatabase = workDatabase2;
                    it2 = it;
                    z10 = z17;
                    z11 = z2;
                    z12 = z3;
                    c0154q = c0154qU;
                }
                WorkDatabase workDatabase3 = c0154q.f1927a;
                workDatabase3.b();
                workDatabase3.c();
                try {
                    c0154q.f1928b.s(c0153p);
                    workDatabase3.p();
                    workDatabase3.k();
                    D d4 = d2;
                    UUID uuid = d4.f1433a;
                    String[] strArr3 = strArr;
                    if (z9) {
                        for (String str8 : strArr3) {
                            String string = uuid.toString();
                            z0.i.d(string, "id.toString()");
                            C0138a c0138a = new C0138a(string, str8);
                            C0140c c0140cF = workDatabase.f();
                            WorkDatabase workDatabase4 = (WorkDatabase) c0140cF.f1876b;
                            workDatabase4.b();
                            workDatabase4.c();
                            try {
                                ((C0139b) c0140cF.f1877c).s(c0138a);
                                workDatabase4.p();
                                workDatabase4.k();
                            } finally {
                            }
                        }
                    }
                    C0156s c0156sV = workDatabase.v();
                    String string2 = uuid.toString();
                    z0.i.d(string2, "id.toString()");
                    c0156sV.b(string2, d4.f1435c);
                    if (z5) {
                        C0149l c0149lS = workDatabase.s();
                        String string3 = uuid.toString();
                        z0.i.d(string3, "id.toString()");
                        str2 = str;
                        C0148k c0148k = new C0148k(str2, string3);
                        WorkDatabase workDatabase5 = (WorkDatabase) c0149lS.f1894a;
                        workDatabase5.b();
                        workDatabase5.c();
                        try {
                            ((C0139b) c0149lS.f1895b).s(c0148k);
                            workDatabase5.p();
                        } finally {
                        }
                    } else {
                        str2 = str;
                    }
                    strArr2 = strArr3;
                    tVar = tVar2;
                    it = it2;
                    jCurrentTimeMillis = j2;
                    z17 = z10;
                    z2 = z11;
                    z3 = z12;
                    workDatabase2 = workDatabase;
                    z15 = z9;
                    str4 = str2;
                } catch (Throwable th) {
                    workDatabase3.k();
                    throw th;
                }
            }
            z7 = true;
            oVar2 = oVar;
            z8 = z17;
        } else {
            ArrayList arrayListJ = workDatabase2.u().j(str4);
            if (!arrayListJ.isEmpty()) {
                int i11 = oVar2.f740e;
                if (i11 == 3 || i11 == 4) {
                    C0140c c0140cF2 = workDatabase2.f();
                    ArrayList arrayList = new ArrayList();
                    Iterator it3 = arrayListJ.iterator();
                    while (it3.hasNext()) {
                        C0152o c0152o = (C0152o) it3.next();
                        String str9 = c0152o.f1902a;
                        c0140cF2.getClass();
                        Iterator it4 = it3;
                        boolean z19 = z16;
                        N.m mVarA = N.m.a("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?", 1);
                        if (str9 == null) {
                            mVarA.d(1);
                        } else {
                            mVarA.e(str9, 1);
                        }
                        WorkDatabase workDatabase6 = (WorkDatabase) c0140cF2.f1876b;
                        workDatabase6.b();
                        Cursor cursorN = workDatabase6.n(mVarA, null);
                        try {
                            if (cursorN.moveToFirst()) {
                                z13 = false;
                                if (cursorN.getInt(0) != 0) {
                                    z14 = true;
                                }
                                if (z14) {
                                    int i12 = c0152o.f1903b;
                                    c2 = 3;
                                    z2 &= i12 == 3 ? true : z13;
                                    if (i12 == 4) {
                                        z4 = true;
                                    } else if (i12 == 6) {
                                        z3 = true;
                                    }
                                    arrayList.add(c0152o.f1902a);
                                } else {
                                    c2 = 3;
                                }
                                it3 = it4;
                                z16 = z19;
                            } else {
                                z13 = false;
                            }
                            z14 = z13;
                            if (z14) {
                            }
                            it3 = it4;
                            z16 = z19;
                        } finally {
                            cursorN.close();
                            mVarA.b();
                        }
                    }
                    z5 = z16;
                    ArrayList arrayListEmptyList = arrayList;
                    arrayListEmptyList = arrayList;
                    if (i11 == 4 && (z3 || z4)) {
                        C0154q c0154qU2 = workDatabase2.u();
                        Iterator it5 = c0154qU2.j(str4).iterator();
                        while (it5.hasNext()) {
                            c0154qU2.a(((C0152o) it5.next()).f1902a);
                        }
                        z3 = false;
                        z4 = false;
                        arrayListEmptyList = Collections.emptyList();
                    }
                    strArr2 = (String[]) arrayListEmptyList.toArray(strArr2);
                    z15 = strArr2.length > 0;
                } else {
                    if (i11 == 2) {
                        Iterator it6 = arrayListJ.iterator();
                        while (it6.hasNext()) {
                            int i13 = ((C0152o) it6.next()).f1903b;
                            if (i13 == 1 || i13 == 2) {
                                z7 = true;
                                z8 = false;
                            }
                        }
                    }
                    new C0159c(tVar, str4).run();
                    C0154q c0154qU3 = workDatabase2.u();
                    Iterator it7 = arrayListJ.iterator();
                    while (it7.hasNext()) {
                        c0154qU3.a(((C0152o) it7.next()).f1902a);
                    }
                    z5 = z16;
                    z6 = true;
                    it = oVar2.f741f.iterator();
                    boolean z172 = z6;
                    while (it.hasNext()) {
                    }
                    z7 = true;
                    oVar2 = oVar;
                    z8 = z172;
                }
            }
            z6 = false;
            it = oVar2.f741f.iterator();
            boolean z1722 = z6;
            while (it.hasNext()) {
            }
            z7 = true;
            oVar2 = oVar;
            z8 = z1722;
        }
        oVar2.f743i = z7;
        return z8;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z2;
        C0142e c0142e = this.f1953c;
        Y.o oVar = this.f1952b;
        try {
            oVar.getClass();
            Y.t tVar = oVar.f738c;
            HashSet hashSet = new HashSet();
            hashSet.addAll(oVar.f742g);
            HashSet hashSetK = Y.o.K(oVar);
            Iterator it = hashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    hashSet.removeAll(oVar.f742g);
                    z2 = false;
                    break;
                } else if (hashSetK.contains((String) it.next())) {
                    z2 = true;
                    break;
                }
            }
            if (z2) {
                throw new IllegalStateException("WorkContinuation has cycles (" + oVar + ")");
            }
            WorkDatabase workDatabase = tVar.f755e;
            workDatabase.c();
            try {
                C.i(workDatabase, tVar.f754d, oVar);
                boolean zA = a(oVar);
                workDatabase.p();
                if (zA) {
                    m.a(tVar.f753c, RescheduleReceiver.class, true);
                    Y.m.b(tVar.f754d, tVar.f755e, tVar.f757g);
                }
                c0142e.d(z.f1529a);
            } finally {
                workDatabase.k();
            }
        } catch (Throwable th) {
            c0142e.d(new androidx.work.w(th));
        }
    }
}
