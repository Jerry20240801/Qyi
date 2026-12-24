package q0;

import a.AbstractC0052a;
import java.io.Serializable;
import y0.p;

/* loaded from: classes.dex */
public final class c implements i, Serializable {

    /* renamed from: b, reason: collision with root package name */
    public final i f2790b;

    /* renamed from: c, reason: collision with root package name */
    public final g f2791c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public c(g gVar, i iVar) {
        z0.i.e(iVar, "left");
        z0.i.e(gVar, "element");
        this.f2790b = iVar;
        this.f2791c = gVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        boolean zA;
        if (this != obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            cVar.getClass();
            int i2 = 2;
            c cVar2 = cVar;
            int i3 = 2;
            while (true) {
                i iVar = cVar2.f2790b;
                cVar2 = iVar instanceof c ? (c) iVar : null;
                if (cVar2 == null) {
                    break;
                }
                i3++;
            }
            c cVar3 = this;
            while (true) {
                i iVar2 = cVar3.f2790b;
                cVar3 = iVar2 instanceof c ? (c) iVar2 : null;
                if (cVar3 == null) {
                    break;
                }
                i2++;
            }
            if (i3 != i2) {
                return false;
            }
            c cVar4 = this;
            while (true) {
                g gVar = cVar4.f2791c;
                if (!z0.i.a(cVar.i(gVar.getKey()), gVar)) {
                    zA = false;
                    break;
                }
                i iVar3 = cVar4.f2790b;
                if (!(iVar3 instanceof c)) {
                    z0.i.c(iVar3, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                    g gVar2 = (g) iVar3;
                    zA = z0.i.a(cVar.i(gVar2.getKey()), gVar2);
                    break;
                }
                cVar4 = (c) iVar3;
            }
            if (!zA) {
                return false;
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // q0.i
    public final i g(h hVar) {
        z0.i.e(hVar, "key");
        g gVar = this.f2791c;
        g gVarI = gVar.i(hVar);
        i iVar = this.f2790b;
        if (gVarI != null) {
            return iVar;
        }
        i iVarG = iVar.g(hVar);
        return iVarG == iVar ? this : iVarG == j.f2793b ? gVar : new c(gVar, iVarG);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.f2791c.hashCode() + this.f2790b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // q0.i
    public final g i(h hVar) {
        z0.i.e(hVar, "key");
        c cVar = this;
        while (true) {
            g gVarI = cVar.f2791c.i(hVar);
            if (gVarI != null) {
                return gVarI;
            }
            i iVar = cVar.f2790b;
            if (!(iVar instanceof c)) {
                return iVar.i(hVar);
            }
            cVar = (c) iVar;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // q0.i
    public final Object k(Object obj, p pVar) {
        return pVar.a(this.f2790b.k(obj, pVar), this.f2791c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // q0.i
    public final i m(i iVar) {
        return AbstractC0052a.v(this, iVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "[" + ((String) k("", b.f2787c)) + ']';
    }
}
