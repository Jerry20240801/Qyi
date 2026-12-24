package d0;

import androidx.work.s;
import e0.AbstractC0111f;
import g0.C0153p;
import z0.i;

/* loaded from: classes.dex */
public final class g extends e {

    /* renamed from: b, reason: collision with root package name */
    public final int f1614b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        i.d(s.f("NetworkNotRoamingCtrlr"), "tagWithPrefix(\"NetworkNotRoamingCtrlr\")");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AbstractC0111f abstractC0111f) {
        super(abstractC0111f);
        i.e(abstractC0111f, "tracker");
        this.f1614b = 7;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // d0.e
    public final int a() {
        return this.f1614b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // d0.e
    public final boolean b(C0153p c0153p) {
        i.e(c0153p, "workSpec");
        return c0153p.f1913j.f1462a == 4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // d0.e
    public final boolean c(Object obj) {
        c0.d dVar = (c0.d) obj;
        i.e(dVar, "value");
        return (dVar.f1547a && dVar.f1550d) ? false : true;
    }
}
