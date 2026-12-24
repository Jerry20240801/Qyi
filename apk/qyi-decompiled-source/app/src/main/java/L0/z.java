package L0;

import G0.d0;

/* loaded from: classes.dex */
public final class z extends z0.j implements y0.p {

    /* renamed from: c, reason: collision with root package name */
    public static final z f449c = new z(2, 0);

    /* renamed from: d, reason: collision with root package name */
    public static final z f450d = new z(2, 1);

    /* renamed from: e, reason: collision with root package name */
    public static final z f451e = new z(2, 2);

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f452b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z(int i2, int i3) {
        super(i2);
        this.f452b = i3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // y0.p
    public final Object a(Object obj, Object obj2) {
        switch (this.f452b) {
            case 0:
                q0.g gVar = (q0.g) obj2;
                if (!(gVar instanceof d0)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int iIntValue = num != null ? num.intValue() : 1;
                return iIntValue == 0 ? gVar : Integer.valueOf(iIntValue + 1);
            case 1:
                d0 d0Var = (d0) obj;
                q0.g gVar2 = (q0.g) obj2;
                if (d0Var != null) {
                    return d0Var;
                }
                if (gVar2 instanceof d0) {
                    return (d0) gVar2;
                }
                return null;
            default:
                return (B) obj;
        }
    }
}
