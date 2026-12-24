package L;

import androidx.lifecycle.Q;
import n.C0268l;

/* loaded from: classes.dex */
public final class b extends Q {

    /* renamed from: e, reason: collision with root package name */
    public static final H.c f395e = new H.c(3);

    /* renamed from: d, reason: collision with root package name */
    public final C0268l f396d = new C0268l();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.lifecycle.Q
    public final void b() {
        C0268l c0268l = this.f396d;
        int i2 = c0268l.f2670c;
        if (i2 > 0) {
            I0.a.d(c0268l.f2669b[0]);
            throw null;
        }
        Object[] objArr = c0268l.f2669b;
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = null;
        }
        c0268l.f2670c = 0;
    }
}
