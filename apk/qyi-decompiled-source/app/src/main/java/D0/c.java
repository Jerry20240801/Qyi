package d0;

import I0.r;
import I0.s;
import c0.C0095a;
import c0.C0096b;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f1607a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f1608b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public c(e eVar, s sVar) {
        this.f1607a = eVar;
        this.f1608b = sVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Object obj) {
        e eVar = this.f1607a;
        Object c0096b = eVar.c(obj) ? new C0096b(eVar.a()) : C0095a.f1545a;
        r rVar = (r) this.f1608b;
        rVar.getClass();
        rVar.p(c0096b);
    }
}
