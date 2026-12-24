package I0;

import G0.h0;
import L0.AbstractC0050a;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: classes.dex */
public final class m extends L0.v {

    /* renamed from: e, reason: collision with root package name */
    public final e f335e;

    /* renamed from: f, reason: collision with root package name */
    public final AtomicReferenceArray f336f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public m(long j2, m mVar, e eVar, int i2) {
        super(j2, mVar, i2);
        this.f335e = eVar;
        this.f336f = new AtomicReferenceArray(g.f312b * 2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // L0.v
    public final int f() {
        return g.f312b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x005b, code lost:
    
        m(r7, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x005e, code lost:
    
        if (r1 == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0060, code lost:
    
        z0.i.b(r4);
        r7 = r4.f309c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0065, code lost:
    
        if (r7 == null) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0067, code lost:
    
        L0.AbstractC0050a.a(r7, r0, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x006a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:?, code lost:
    
        return;
     */
    @Override // L0.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(int i2, q0.i iVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int i3 = g.f312b;
        boolean z2 = i2 >= i3;
        if (z2) {
            i2 -= i3;
        }
        Object obj = this.f336f.get(i2 * 2);
        while (true) {
            Object objK = k(i2);
            boolean z3 = objK instanceof h0;
            e eVar = this.f335e;
            if (z3 || (objK instanceof w)) {
                if (j(objK, i2, z2 ? g.f319j : g.f320k)) {
                    m(i2, null);
                    l(i2, !z2);
                    if (z2) {
                        z0.i.b(eVar);
                        y0.l lVar = eVar.f309c;
                        if (lVar != null) {
                            AbstractC0050a.a(lVar, obj, iVar);
                            return;
                        }
                        return;
                    }
                    return;
                }
            } else {
                if (objK == g.f319j || objK == g.f320k) {
                    break;
                }
                if (objK != g.f317g && objK != g.f316f) {
                    if (objK == g.f318i || objK == g.f314d || objK == g.f321l) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + objK).toString());
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean j(Object obj, int i2, Object obj2) {
        AtomicReferenceArray atomicReferenceArray = this.f336f;
        int i3 = (i2 * 2) + 1;
        while (!atomicReferenceArray.compareAndSet(i3, obj, obj2)) {
            if (atomicReferenceArray.get(i3) != obj) {
                return false;
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object k(int i2) {
        return this.f336f.get((i2 * 2) + 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l(int i2, boolean z2) {
        if (z2) {
            e eVar = this.f335e;
            z0.i.b(eVar);
            eVar.H((this.f444c * g.f312b) + i2);
        }
        h();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m(int i2, Object obj) {
        this.f336f.lazySet(i2 * 2, obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void n(int i2, Object obj) {
        this.f336f.set((i2 * 2) + 1, obj);
    }
}
