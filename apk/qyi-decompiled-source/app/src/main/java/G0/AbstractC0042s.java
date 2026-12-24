package G0;

/* renamed from: G0.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0042s extends q0.a implements q0.f {

    /* renamed from: c, reason: collision with root package name */
    public static final r f250c = new r(q0.e.f2792b, C0041q.f247b);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AbstractC0042s() {
        super(q0.e.f2792b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // q0.a, q0.i
    public final q0.i g(q0.h hVar) {
        z0.i.e(hVar, "key");
        boolean z2 = hVar instanceof r;
        q0.j jVar = q0.j.f2793b;
        if (z2) {
            r rVar = (r) hVar;
            q0.h hVar2 = this.f2786b;
            z0.i.e(hVar2, "key");
            if ((hVar2 == rVar || rVar.f249c == hVar2) && ((q0.g) rVar.f248b.invoke(this)) != null) {
                return jVar;
            }
        } else if (q0.e.f2792b == hVar) {
            return jVar;
        }
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // q0.a, q0.i
    public final q0.g i(q0.h hVar) {
        z0.i.e(hVar, "key");
        if (!(hVar instanceof r)) {
            if (q0.e.f2792b == hVar) {
                return this;
            }
            return null;
        }
        r rVar = (r) hVar;
        q0.h hVar2 = this.f2786b;
        z0.i.e(hVar2, "key");
        if (hVar2 != rVar && rVar.f249c != hVar2) {
            return null;
        }
        q0.g gVar = (q0.g) rVar.f248b.invoke(this);
        if (gVar instanceof q0.g) {
            return gVar;
        }
        return null;
    }

    public abstract void l(q0.i iVar, Runnable runnable);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void n(q0.i iVar, Runnable runnable) {
        l(iVar, runnable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean o() {
        return !(this instanceof f0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String toString() {
        return getClass().getSimpleName() + '@' + AbstractC0046w.c(this);
    }
}
