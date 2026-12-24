package h0;

import androidx.work.impl.WorkDatabase;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final WorkDatabase f1964a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public i(WorkDatabase workDatabase, int i2) {
        switch (i2) {
            case 1:
                this.f1964a = workDatabase;
                break;
            default:
                z0.i.e(workDatabase, "workDatabase");
                this.f1964a = workDatabase;
                break;
        }
    }
}
