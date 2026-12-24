package g;

import android.content.Context;

/* renamed from: g.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0132j implements c.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC0133k f1841a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0132j(AbstractActivityC0133k abstractActivityC0133k) {
        this.f1841a = abstractActivityC0133k;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // c.b
    public final void a(Context context) {
        AbstractActivityC0133k abstractActivityC0133k = this.f1841a;
        q delegate = abstractActivityC0133k.getDelegate();
        delegate.a();
        abstractActivityC0133k.getSavedStateRegistry().a("androidx:appcompat");
        delegate.d();
    }
}
