package androidx.work;

import a.AbstractC0052a;

/* loaded from: classes.dex */
public final class w extends AbstractC0052a {

    /* renamed from: m, reason: collision with root package name */
    public final Throwable f1528m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public w(Throwable th) {
        this.f1528m = th;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "FAILURE (" + this.f1528m.getMessage() + ")";
    }
}
