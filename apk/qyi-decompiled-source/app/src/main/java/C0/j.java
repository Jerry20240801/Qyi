package c0;

import A.C0003d;
import G0.AbstractC0042s;
import G0.AbstractC0046w;
import G0.InterfaceC0035k;
import G0.S;
import androidx.work.C;
import androidx.work.s;
import g0.C0153p;

/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static final String f1558a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        String strF = s.f("WorkConstraintsTracker");
        z0.i.d(strF, "tagWithPrefix(\"WorkConstraintsTracker\")");
        f1558a = strF;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final InterfaceC0035k a(C0003d c0003d, C0153p c0153p, AbstractC0042s abstractC0042s, e eVar) {
        z0.i.e(c0003d, "<this>");
        z0.i.e(abstractC0042s, "dispatcher");
        z0.i.e(eVar, "listener");
        S sB = AbstractC0046w.b();
        AbstractC0046w.h(AbstractC0046w.a(C.x(abstractC0042s, sB)), new i(c0003d, c0153p, eVar, null));
        return sB;
    }
}
