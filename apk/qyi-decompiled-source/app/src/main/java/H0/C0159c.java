package h0;

import androidx.work.impl.WorkDatabase;
import java.util.Iterator;

/* renamed from: h0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0159c extends AbstractRunnableC0160d {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Y.t f1947c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f1948d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f1949e = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0159c(Y.t tVar, String str) {
        this.f1947c = tVar;
        this.f1948d = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // h0.AbstractRunnableC0160d
    public final void b() {
        Y.t tVar = this.f1947c;
        WorkDatabase workDatabase = tVar.f755e;
        workDatabase.c();
        try {
            Iterator it = workDatabase.u().h(this.f1948d).iterator();
            while (it.hasNext()) {
                AbstractRunnableC0160d.a(tVar, (String) it.next());
            }
            workDatabase.p();
            workDatabase.k();
            if (this.f1949e) {
                Y.m.b(tVar.f754d, tVar.f755e, tVar.f757g);
            }
        } catch (Throwable th) {
            workDatabase.k();
            throw th;
        }
    }
}
