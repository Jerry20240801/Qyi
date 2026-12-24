package s0;

import E.h;
import G0.C0029e;
import L0.AbstractC0050a;
import androidx.work.C;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import q0.g;
import q0.i;

/* loaded from: classes.dex */
public abstract class b implements q0.d, c, Serializable {

    /* renamed from: b, reason: collision with root package name */
    public final q0.d f2842b;

    /* renamed from: c, reason: collision with root package name */
    public final i f2843c;

    /* renamed from: d, reason: collision with root package name */
    public transient q0.d f2844d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public b(q0.d dVar) {
        i iVarN = dVar != null ? dVar.n() : null;
        this.f2842b = dVar;
        this.f2843c = iVarN;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public q0.d b(Object obj, q0.d dVar) {
        z0.i.e(dVar, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // q0.d
    public final void c(Object obj) {
        q0.d dVar = this;
        while (true) {
            b bVar = (b) dVar;
            q0.d dVar2 = bVar.f2842b;
            z0.i.b(dVar2);
            try {
                obj = bVar.e(obj);
                if (obj == r0.a.f2796b) {
                    return;
                }
            } catch (Throwable th) {
                obj = C.n(th);
            }
            bVar.f();
            if (!(dVar2 instanceof b)) {
                dVar2.c(obj);
                return;
            }
            dVar = dVar2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final StackTraceElement d() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        int iIntValue;
        String strC;
        d dVar = (d) getClass().getAnnotation(d.class);
        String str = null;
        if (dVar == null) {
            return null;
        }
        int iV = dVar.v();
        if (iV > 1) {
            throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + iV + ". Please update the Kotlin standard library.").toString());
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            iIntValue = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            iIntValue = -1;
        }
        int i2 = iIntValue >= 0 ? dVar.l()[iIntValue] : -1;
        h hVar = e.f2846b;
        h hVar2 = e.f2845a;
        if (hVar == null) {
            try {
                h hVar3 = new h(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                e.f2846b = hVar3;
                hVar = hVar3;
            } catch (Exception unused2) {
                e.f2846b = hVar2;
                hVar = hVar2;
            }
        }
        if (hVar != hVar2) {
            Method method = (Method) hVar.f127c;
            Object objInvoke = method != null ? method.invoke(getClass(), null) : null;
            if (objInvoke != null) {
                Method method2 = (Method) hVar.f128d;
                Object objInvoke2 = method2 != null ? method2.invoke(objInvoke, null) : null;
                if (objInvoke2 != null) {
                    Method method3 = (Method) hVar.f129e;
                    Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
                    if (objInvoke3 instanceof String) {
                        str = (String) objInvoke3;
                    }
                }
            }
        }
        if (str == null) {
            strC = dVar.c();
        } else {
            strC = str + '/' + dVar.c();
        }
        return new StackTraceElement(strC, dVar.m(), dVar.f(), i2);
    }

    public abstract Object e(Object obj);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        q0.d dVar = this.f2844d;
        if (dVar != null && dVar != this) {
            i iVar = this.f2843c;
            z0.i.b(iVar);
            g gVarI = iVar.i(q0.e.f2792b);
            z0.i.b(gVarI);
            L0.h hVar = (L0.h) dVar;
            do {
                atomicReferenceFieldUpdater = L0.h.f414i;
            } while (atomicReferenceFieldUpdater.get(hVar) == AbstractC0050a.f404d);
            Object obj = atomicReferenceFieldUpdater.get(hVar);
            C0029e c0029e = obj instanceof C0029e ? (C0029e) obj : null;
            if (c0029e != null) {
                c0029e.m();
            }
        }
        this.f2844d = a.f2841b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // s0.c
    public final c h() {
        q0.d dVar = this.f2842b;
        if (dVar instanceof c) {
            return (c) dVar;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // q0.d
    public final i n() {
        i iVar = this.f2843c;
        z0.i.b(iVar);
        return iVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String toString() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object objD = d();
        if (objD == null) {
            objD = getClass().getName();
        }
        sb.append(objD);
        return sb.toString();
    }
}
