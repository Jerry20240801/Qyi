package e0;

import android.content.Context;
import android.net.ConnectivityManager;
import androidx.work.s;
import h0.l;
import j0.InterfaceC0188a;

/* loaded from: classes.dex */
public final class i extends AbstractC0111f {

    /* renamed from: f, reason: collision with root package name */
    public final ConnectivityManager f1629f;

    /* renamed from: g, reason: collision with root package name */
    public final h f1630g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Context context, InterfaceC0188a interfaceC0188a) {
        super(context, interfaceC0188a);
        z0.i.e(interfaceC0188a, "taskExecutor");
        Object systemService = this.f1623b.getSystemService("connectivity");
        z0.i.c(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f1629f = (ConnectivityManager) systemService;
        this.f1630g = new h(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // e0.AbstractC0111f
    public final Object a() {
        return j.a(this.f1629f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // e0.AbstractC0111f
    public final void c() {
        try {
            s.d().a(j.f1631a, "Registering network callback");
            l.a(this.f1629f, this.f1630g);
        } catch (IllegalArgumentException e2) {
            s.d().c(j.f1631a, "Received exception while registering network callback", e2);
        } catch (SecurityException e3) {
            s.d().c(j.f1631a, "Received exception while registering network callback", e3);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // e0.AbstractC0111f
    public final void d() {
        try {
            s.d().a(j.f1631a, "Unregistering network callback");
            h0.j.c(this.f1629f, this.f1630g);
        } catch (IllegalArgumentException e2) {
            s.d().c(j.f1631a, "Received exception while unregistering network callback", e2);
        } catch (SecurityException e3) {
            s.d().c(j.f1631a, "Received exception while unregistering network callback", e3);
        }
    }
}
