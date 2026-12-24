package androidx.fragment.app;

import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class o extends androidx.activity.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f1260a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(t tVar) {
        super(false);
        this.f1260a = tVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.activity.m
    public final void handleOnBackPressed() {
        t tVar = this.f1260a;
        tVar.f(true);
        if (!tVar.f1279g.isEnabled()) {
            tVar.f1278f.b();
            return;
        }
        tVar.f(false);
        tVar.e(true);
        ArrayList arrayList = tVar.f1268B;
        ArrayList arrayList2 = tVar.f1269C;
        ArrayList arrayList3 = tVar.f1276d;
        int size = (arrayList3 == null || arrayList3.isEmpty()) ? -1 : tVar.f1276d.size() - 1;
        if (size >= 0) {
            for (int size2 = tVar.f1276d.size() - 1; size2 >= size; size2--) {
                arrayList.add((C0058a) tVar.f1276d.remove(size2));
                arrayList2.add(Boolean.TRUE);
            }
            tVar.f1274b = true;
            try {
                tVar.j(tVar.f1268B, tVar.f1269C);
            } finally {
                tVar.a();
            }
        }
        tVar.k();
        tVar.f1275c.f1322b.values().removeAll(Collections.singleton(null));
    }
}
