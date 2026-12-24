package I0;

import G0.C0039o;
import G0.h0;
import L0.AbstractC0050a;
import a.AbstractC0052a;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class p extends e {

    /* renamed from: m, reason: collision with root package name */
    public final int f337m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public p(int i2, int i3, y0.l lVar) {
        String str;
        super(i2, lVar);
        this.f337m = i3;
        if (i3 != 1) {
            if (i2 >= 1) {
                return;
            }
            throw new IllegalArgumentException(("Buffered channel capacity must be at least 1, but " + i2 + " was specified").toString());
        }
        StringBuilder sb = new StringBuilder("This implementation does not support suspension for senders, use ");
        z0.o.f2931a.getClass();
        new z0.e(e.class);
        String simpleName = null;
        if (!e.class.isAnonymousClass()) {
            if (e.class.isLocalClass()) {
                String simpleName2 = e.class.getSimpleName();
                Method enclosingMethod = e.class.getEnclosingMethod();
                if (enclosingMethod == null) {
                    Constructor<?> enclosingConstructor = e.class.getEnclosingConstructor();
                    if (enclosingConstructor == null) {
                        int iIndexOf = simpleName2.indexOf(36, 0);
                        if (iIndexOf != -1) {
                            simpleName2 = simpleName2.substring(iIndexOf + 1, simpleName2.length());
                            z0.i.d(simpleName2, "substring(...)");
                        }
                        simpleName = simpleName2;
                    } else {
                        simpleName = F0.l.N(simpleName2, enclosingConstructor.getName() + '$');
                    }
                } else {
                    simpleName = F0.l.N(simpleName2, enclosingMethod.getName() + '$');
                }
            } else {
                boolean zIsArray = e.class.isArray();
                LinkedHashMap linkedHashMap = z0.e.f2923c;
                if (zIsArray) {
                    Class<?> componentType = e.class.getComponentType();
                    if (componentType.isPrimitive() && (str = (String) linkedHashMap.get(componentType.getName())) != null) {
                        simpleName = str.concat("Array");
                    }
                    if (simpleName == null) {
                        simpleName = "Array";
                    }
                } else {
                    simpleName = (String) linkedHashMap.get(e.class.getName());
                    if (simpleName == null) {
                        simpleName = e.class.getSimpleName();
                    }
                }
            }
        }
        sb.append(simpleName);
        sb.append(" instead");
        throw new IllegalArgumentException(sb.toString().toString());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object I(Object obj, boolean z2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        m mVar;
        y0.l lVar;
        C0039o c0039oB;
        m0.g gVar = m0.g.f2624a;
        if (this.f337m == 3) {
            Object objP = super.p(obj);
            if ((!(objP instanceof k)) || (objP instanceof j)) {
                return objP;
            }
            if (!z2 || (lVar = this.f309c) == null || (c0039oB = AbstractC0050a.b(lVar, obj, null)) == null) {
                return gVar;
            }
            throw c0039oB;
        }
        R.e eVar = g.f314d;
        m mVar2 = (m) e.h.get(this);
        while (true) {
            long andIncrement = e.f300d.getAndIncrement(this);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zV = v(andIncrement, false);
            int i2 = g.f312b;
            long j3 = i2;
            long j4 = j2 / j3;
            int i3 = (int) (j2 % j3);
            if (mVar2.f444c != j4) {
                m mVarB = e.b(this, j4, mVar2);
                if (mVarB != null) {
                    mVar = mVarB;
                } else if (zV) {
                    return new j(s());
                }
            } else {
                mVar = mVar2;
            }
            int iG = e.g(this, mVar, i3, obj, j2, eVar, zV);
            if (iG == 0) {
                mVar.a();
                return gVar;
            }
            if (iG == 1) {
                return gVar;
            }
            if (iG == 2) {
                if (zV) {
                    mVar.h();
                    return new j(s());
                }
                h0 h0Var = eVar instanceof h0 ? (h0) eVar : null;
                if (h0Var != null) {
                    h0Var.a(mVar, i3 + i2);
                }
                m((mVar.f444c * j3) + i3);
                return gVar;
            }
            if (iG == 3) {
                throw new IllegalStateException("unexpected".toString());
            }
            if (iG == 4) {
                if (j2 < e.f301e.get(this)) {
                    mVar.a();
                }
                return new j(s());
            }
            if (iG == 5) {
                mVar.a();
            }
            mVar2 = mVar;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // I0.e, I0.v
    public final Object e(n0.q qVar, K0.c cVar) throws Throwable {
        C0039o c0039oB;
        if (!(I(qVar, true) instanceof j)) {
            return m0.g.f2624a;
        }
        y0.l lVar = this.f309c;
        if (lVar == null || (c0039oB = AbstractC0050a.b(lVar, qVar, null)) == null) {
            throw s();
        }
        AbstractC0052a.a(c0039oB, s());
        throw c0039oB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // I0.e, I0.v
    public final Object p(Object obj) {
        return I(obj, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // I0.e
    public final boolean w() {
        return this.f337m == 2;
    }
}
