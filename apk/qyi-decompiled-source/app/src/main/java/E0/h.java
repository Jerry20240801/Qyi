package e0;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import androidx.work.s;

/* loaded from: classes.dex */
public final class h extends ConnectivityManager.NetworkCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f1628a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public h(i iVar) {
        this.f1628a = iVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        z0.i.e(network, "network");
        z0.i.e(networkCapabilities, "capabilities");
        s.d().a(j.f1631a, "Network capabilities changed: " + networkCapabilities);
        i iVar = this.f1628a;
        iVar.b(j.a(iVar.f1629f));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        z0.i.e(network, "network");
        s.d().a(j.f1631a, "Network connection lost");
        i iVar = this.f1628a;
        iVar.b(j.a(iVar.f1629f));
    }
}
