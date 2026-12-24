package androidx.work;

import g0.C0153p;
import java.util.LinkedHashSet;
import java.util.UUID;

/* loaded from: classes.dex */
public final class u extends N.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1527d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public u(Class cls, int i2) {
        this.f1527d = i2;
        UUID uuidRandomUUID = UUID.randomUUID();
        z0.i.d(uuidRandomUUID, "randomUUID()");
        this.f560a = uuidRandomUUID;
        String string = ((UUID) this.f560a).toString();
        z0.i.d(string, "id.toString()");
        this.f561b = new C0153p(string, 0, cls.getName(), (String) null, (h) null, (h) null, 0L, 0L, 0L, (C0086d) null, 0, 0, 0L, 0L, 0L, 0L, false, 0, 0, 0L, 0, 0, 8388602);
        String[] strArr = {cls.getName()};
        LinkedHashSet linkedHashSet = new LinkedHashSet(n0.r.C(1));
        linkedHashSet.add(strArr[0]);
        this.f562c = linkedHashSet;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // N.p
    public final D c() {
        switch (this.f1527d) {
            case 0:
                return new v((UUID) this.f560a, (C0153p) this.f561b, (LinkedHashSet) this.f562c);
            default:
                C0153p c0153p = (C0153p) this.f561b;
                if (!c0153p.f1920q) {
                    return new A((UUID) this.f560a, c0153p, (LinkedHashSet) this.f562c);
                }
                throw new IllegalArgumentException("PeriodicWorkRequests cannot be expedited".toString());
        }
    }
}
