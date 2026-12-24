package q0;

import y0.p;

/* loaded from: classes.dex */
public final class b extends z0.j implements p {

    /* renamed from: c, reason: collision with root package name */
    public static final b f2787c = new b(2, 0);

    /* renamed from: d, reason: collision with root package name */
    public static final b f2788d = new b(2, 1);

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2789b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i2, int i3) {
        super(i2);
        this.f2789b = i3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // y0.p
    public final Object a(Object obj, Object obj2) {
        c cVar;
        switch (this.f2789b) {
            case 0:
                String str = (String) obj;
                g gVar = (g) obj2;
                z0.i.e(str, "acc");
                z0.i.e(gVar, "element");
                if (str.length() == 0) {
                    return gVar.toString();
                }
                return str + ", " + gVar;
            default:
                i iVar = (i) obj;
                g gVar2 = (g) obj2;
                z0.i.e(iVar, "acc");
                z0.i.e(gVar2, "element");
                i iVarG = iVar.g(gVar2.getKey());
                j jVar = j.f2793b;
                if (iVarG == jVar) {
                    return gVar2;
                }
                e eVar = e.f2792b;
                f fVar = (f) iVarG.i(eVar);
                if (fVar == null) {
                    cVar = new c(gVar2, iVarG);
                } else {
                    i iVarG2 = iVarG.g(eVar);
                    if (iVarG2 == jVar) {
                        return new c(fVar, gVar2);
                    }
                    cVar = new c(fVar, new c(gVar2, iVarG2));
                }
                return cVar;
        }
    }
}
