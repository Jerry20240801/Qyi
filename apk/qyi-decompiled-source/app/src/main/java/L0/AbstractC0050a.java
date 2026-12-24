package L0;

import G0.AbstractC0042s;
import G0.AbstractC0046w;
import G0.C0037m;
import G0.C0038n;
import G0.C0039o;
import G0.C0043t;
import G0.G;
import G0.O;
import G0.X;
import G0.d0;
import G0.e0;
import a.AbstractC0052a;
import androidx.work.C;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: L0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0050a {

    /* renamed from: a, reason: collision with root package name */
    public static final x f401a = new x("NO_DECISION", 0);

    /* renamed from: b, reason: collision with root package name */
    public static final x f402b = new x("CLOSED", 0);

    /* renamed from: c, reason: collision with root package name */
    public static final x f403c = new x("UNDEFINED", 0);

    /* renamed from: d, reason: collision with root package name */
    public static final x f404d = new x("REUSABLE_CLAIMED", 0);

    /* renamed from: e, reason: collision with root package name */
    public static final x f405e = new x("CONDITION_FALSE", 0);

    /* renamed from: f, reason: collision with root package name */
    public static final x f406f = new x("NO_THREAD_ELEMENTS", 0);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void a(y0.l lVar, Object obj, q0.i iVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C0039o c0039oB = b(lVar, obj, null);
        if (c0039oB != null) {
            AbstractC0046w.e(iVar, c0039oB);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final C0039o b(y0.l lVar, Object obj, C0039o c0039o) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            lVar.invoke(obj);
        } catch (Throwable th) {
            if (c0039o == null || c0039o.getCause() == th) {
                return new C0039o("Exception in undelivered element handler for " + obj, th);
            }
            AbstractC0052a.a(c0039o, th);
        }
        return c0039o;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Object c(v vVar, long j2) {
        I0.f fVar = I0.f.f310j;
        while (true) {
            long j3 = vVar.f444c;
            if (j3 >= j2 && !vVar.c()) {
                return vVar;
            }
            Object obj = d.f409a.get(vVar);
            x xVar = f402b;
            if (obj == xVar) {
                return xVar;
            }
            v vVar2 = (v) ((d) obj);
            if (vVar2 != null) {
                vVar = vVar2;
            } else {
                v vVar3 = (v) fVar.a(Long.valueOf(j3 + 1), vVar);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d.f409a;
                    if (atomicReferenceFieldUpdater.compareAndSet(vVar, null, vVar3)) {
                        if (vVar.c()) {
                            vVar.d();
                        }
                        vVar = vVar3;
                    } else if (atomicReferenceFieldUpdater.get(vVar) != null) {
                        break;
                    }
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final v d(Object obj) {
        if (obj == f402b) {
            throw new IllegalStateException("Does not contain segment".toString());
        }
        z0.i.c(obj, "null cannot be cast to non-null type S of kotlinx.coroutines.internal.SegmentOrClosed");
        return (v) obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void e(q0.i iVar, Throwable th) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Throwable runtimeException;
        Iterator it = f.f412a.iterator();
        while (it.hasNext()) {
            try {
                ((H0.b) it.next()).l(iVar, th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    AbstractC0052a.a(runtimeException, th);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            AbstractC0052a.a(th, new g(iVar));
        } catch (Throwable unused) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean f(Object obj) {
        return obj == f402b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Object g(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void h(q0.i iVar, Object obj) {
        if (obj == f406f) {
            return;
        }
        if (!(obj instanceof B)) {
            Object objK = iVar.k(null, z.f450d);
            z0.i.c(objK, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            I0.a.d(objK);
            throw null;
        }
        B b2 = (B) obj;
        d0[] d0VarArr = b2.f400b;
        int length = d0VarArr.length - 1;
        if (length < 0) {
            return;
        }
        d0 d0Var = d0VarArr[length];
        z0.i.b(null);
        Object obj2 = b2.f399a[length];
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void i(q0.d dVar, Object obj, y0.l lVar) {
        if (!(dVar instanceof h)) {
            dVar.c(obj);
            return;
        }
        h hVar = (h) dVar;
        Throwable thA = m0.d.a(obj);
        Object c0038n = thA == null ? lVar != null ? new C0038n(obj, lVar) : obj : new C0037m(thA, false);
        AbstractC0042s abstractC0042s = hVar.f415e;
        q0.d dVar2 = hVar.f416f;
        dVar2.n();
        if (abstractC0042s.o()) {
            hVar.f417g = c0038n;
            hVar.f189d = 1;
            hVar.f415e.l(dVar2.n(), hVar);
            return;
        }
        G gA = e0.a();
        if (gA.t()) {
            hVar.f417g = c0038n;
            hVar.f189d = 1;
            gA.q(hVar);
            return;
        }
        gA.s(true);
        try {
            O o2 = (O) dVar2.n().i(C0043t.f252c);
            if (o2 == null || o2.b()) {
                Object obj2 = hVar.h;
                q0.i iVarN = dVar2.n();
                Object objM = m(iVarN, obj2);
                if (objM != f406f) {
                    AbstractC0046w.l(dVar2, iVarN);
                }
                try {
                    dVar2.c(obj);
                } finally {
                    h(iVarN, objM);
                }
            } else {
                CancellationException cancellationExceptionC = ((X) o2).C();
                hVar.b(c0038n, cancellationExceptionC);
                hVar.c(C.n(cancellationExceptionC));
            }
            while (gA.u()) {
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long j(String str, long j2, long j3, long j4) {
        String property;
        int i2;
        String str2;
        Long lValueOf;
        int i3;
        int i4 = y.f448a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j2;
        }
        if (10 > new C0.c(2, 36, 1).f114c) {
            throw new IllegalArgumentException("radix 10 was not in valid range " + new C0.c(2, 36, 1));
        }
        int length = property.length();
        if (length != 0) {
            int i5 = 0;
            char cCharAt = property.charAt(0);
            long j5 = -9223372036854775807L;
            if ((cCharAt < '0' ? (char) 65535 : cCharAt == '0' ? (char) 0 : (char) 1) < 0) {
                if (length != 1) {
                    if (cCharAt == '-') {
                        j5 = Long.MIN_VALUE;
                        i5 = 1;
                        i2 = i5;
                        long j6 = 0;
                        long j7 = -256204778801521550L;
                        while (i5 < length) {
                        }
                        str2 = property;
                        if (i2 == 0) {
                        }
                        lValueOf = Long.valueOf(j6);
                    } else if (cCharAt == '+') {
                        i2 = 0;
                        i5 = 1;
                        long j62 = 0;
                        long j72 = -256204778801521550L;
                        while (i5 < length) {
                        }
                        str2 = property;
                        if (i2 == 0) {
                        }
                        lValueOf = Long.valueOf(j62);
                    }
                }
                str2 = property;
                lValueOf = null;
                break;
            } else {
                i2 = i5;
                long j622 = 0;
                long j722 = -256204778801521550L;
                while (i5 < length) {
                    int iDigit = Character.digit((int) property.charAt(i5), 10);
                    if (iDigit >= 0) {
                        if (j622 >= j722) {
                            str2 = property;
                            i3 = length;
                        } else if (j722 == -256204778801521550L) {
                            str2 = property;
                            i3 = length;
                            j722 = j5 / 10;
                            if (j622 < j722) {
                            }
                            lValueOf = null;
                            break;
                        }
                        long j8 = j622 * 10;
                        long j9 = iDigit;
                        if (j8 < j5 + j9) {
                            lValueOf = null;
                            break;
                        }
                        j622 = j8 - j9;
                        i5++;
                        length = i3;
                        property = str2;
                    }
                    str2 = property;
                    lValueOf = null;
                    break;
                }
                str2 = property;
                if (i2 == 0) {
                    j622 = -j622;
                }
                lValueOf = Long.valueOf(j622);
            }
        } else {
            str2 = property;
            lValueOf = null;
            break;
        }
        if (lValueOf == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + str2 + '\'').toString());
        }
        long jLongValue = lValueOf.longValue();
        if (j3 <= jLongValue && jLongValue <= j4) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j3 + ".." + j4 + ", but is '" + jLongValue + '\'').toString());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int k(String str, int i2, int i3, int i4, int i5) {
        if ((i5 & 4) != 0) {
            i3 = 1;
        }
        if ((i5 & 8) != 0) {
            i4 = Integer.MAX_VALUE;
        }
        return (int) j(str, i2, i3, i4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Object l(q0.i iVar) {
        Object objK = iVar.k(0, z.f449c);
        z0.i.b(objK);
        return objK;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Object m(q0.i iVar, Object obj) {
        if (obj == null) {
            obj = l(iVar);
        }
        if (obj == 0) {
            return f406f;
        }
        if (obj instanceof Integer) {
            return iVar.k(new B(((Number) obj).intValue(), iVar), z.f451e);
        }
        z0.i.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        I0.a.b(obj);
        throw null;
    }
}
