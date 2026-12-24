package x;

import g0.C0140c;
import java.util.ArrayList;
import n.C0267k;
import z.InterfaceC0319a;

/* loaded from: classes.dex */
public final class e implements InterfaceC0319a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2893a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2894b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ e(int i2, Object obj) {
        this.f2893a = i2;
        this.f2894b = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // z.InterfaceC0319a
    public final void a(Object obj) {
        switch (this.f2893a) {
            case 0:
                f fVar = (f) obj;
                if (fVar == null) {
                    fVar = new f(-3);
                }
                ((C0140c) this.f2894b).e(fVar);
                return;
            default:
                f fVar2 = (f) obj;
                synchronized (g.f2899c) {
                    try {
                        C0267k c0267k = g.f2900d;
                        ArrayList arrayList = (ArrayList) c0267k.getOrDefault((String) this.f2894b, null);
                        if (arrayList == null) {
                            return;
                        }
                        c0267k.remove((String) this.f2894b);
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            ((InterfaceC0319a) arrayList.get(i2)).a(fVar2);
                        }
                        return;
                    } finally {
                    }
                }
        }
    }
}
