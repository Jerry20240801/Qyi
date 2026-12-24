package h0;

import androidx.work.impl.WorkDatabase;
import java.util.UUID;

/* renamed from: h0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0158b extends AbstractRunnableC0160d {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Y.t f1945c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ UUID f1946d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0158b(Y.t tVar, UUID uuid) {
        this.f1945c = tVar;
        this.f1946d = uuid;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // h0.AbstractRunnableC0160d
    public final void b() {
        Y.t tVar = this.f1945c;
        WorkDatabase workDatabase = tVar.f755e;
        workDatabase.c();
        try {
            AbstractRunnableC0160d.a(tVar, this.f1946d.toString());
            workDatabase.p();
            workDatabase.k();
            Y.m.b(tVar.f754d, tVar.f755e, tVar.f757g);
        } catch (Throwable th) {
            workDatabase.k();
            throw th;
        }
    }
}
