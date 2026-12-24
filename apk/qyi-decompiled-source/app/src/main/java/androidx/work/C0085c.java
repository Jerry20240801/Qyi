package androidx.work;

import android.net.Uri;

/* renamed from: androidx.work.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0085c {

    /* renamed from: a, reason: collision with root package name */
    public final Uri f1459a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f1460b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0085c(Uri uri, boolean z2) {
        this.f1459a = uri;
        this.f1460b = z2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C0085c.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        z0.i.c(obj, "null cannot be cast to non-null type androidx.work.Constraints.ContentUriTrigger");
        C0085c c0085c = (C0085c) obj;
        return z0.i.a(this.f1459a, c0085c.f1459a) && this.f1460b == c0085c.f1460b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return Boolean.hashCode(this.f1460b) + (this.f1459a.hashCode() * 31);
    }
}
