package androidx.work;

import g0.C0153p;
import java.util.Set;
import java.util.UUID;

/* loaded from: classes.dex */
public abstract class D {

    /* renamed from: a, reason: collision with root package name */
    public final UUID f1433a;

    /* renamed from: b, reason: collision with root package name */
    public final C0153p f1434b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f1435c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public D(UUID uuid, C0153p c0153p, Set set) {
        z0.i.e(uuid, "id");
        z0.i.e(c0153p, "workSpec");
        z0.i.e(set, "tags");
        this.f1433a = uuid;
        this.f1434b = c0153p;
        this.f1435c = set;
    }
}
