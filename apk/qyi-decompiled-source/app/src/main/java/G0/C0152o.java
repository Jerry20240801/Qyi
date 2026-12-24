package g0;

import androidx.fragment.app.B;

/* renamed from: g0.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0152o {

    /* renamed from: a, reason: collision with root package name */
    public String f1902a;

    /* renamed from: b, reason: collision with root package name */
    public int f1903b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0152o)) {
            return false;
        }
        C0152o c0152o = (C0152o) obj;
        return z0.i.a(this.f1902a, c0152o.f1902a) && this.f1903b == c0152o.f1903b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return B.a(this.f1903b) + (this.f1902a.hashCode() * 31);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "IdAndState(id=" + this.f1902a + ", state=" + I0.a.f(this.f1903b) + ')';
    }
}
