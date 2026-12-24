package androidx.emoji2.text;

import a.AbstractC0052a;
import android.os.Build;
import g0.AbstractC0143f;
import g0.C0146i;
import java.util.Set;

/* loaded from: classes.dex */
public final class e extends AbstractC0143f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f1154a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public e(f fVar) {
        this.f1154a = fVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g0.AbstractC0143f
    public final void u(Throwable th) {
        this.f1154a.f1155a.d(th);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g0.AbstractC0143f
    public final void v(C0146i c0146i) {
        f fVar = this.f1154a;
        fVar.f1157c = c0146i;
        C0146i c0146i2 = fVar.f1157c;
        k kVar = fVar.f1155a;
        H.c cVar = kVar.f1169g;
        d dVar = kVar.f1170i;
        Set<int[]> setA = Build.VERSION.SDK_INT >= 34 ? n.a() : AbstractC0052a.o();
        E.h hVar = new E.h();
        hVar.f127c = cVar;
        hVar.f128d = c0146i2;
        hVar.f129e = dVar;
        if (!setA.isEmpty()) {
            for (int[] iArr : setA) {
                String str = new String(iArr, 0, iArr.length);
                hVar.p(str, 0, str.length(), 1, true, new L0.x(str, 2));
            }
        }
        fVar.f1156b = hVar;
        fVar.f1155a.e();
    }
}
