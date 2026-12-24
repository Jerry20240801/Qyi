package e0;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import androidx.work.s;

/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static final String f1631a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        String strF = s.f("NetworkStateTracker");
        z0.i.d(strF, "tagWithPrefix(\"NetworkStateTracker\")");
        f1631a = strF;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final c0.d a(ConnectivityManager connectivityManager) {
        NetworkCapabilities networkCapabilitiesA;
        z0.i.e(connectivityManager, "<this>");
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        boolean z2 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        try {
            networkCapabilitiesA = h0.j.a(connectivityManager, h0.k.a(connectivityManager));
        } catch (SecurityException e2) {
            s.d().c(f1631a, "Unable to validate active network", e2);
        }
        boolean zB = networkCapabilitiesA != null ? h0.j.b(networkCapabilitiesA, 16) : false;
        return new c0.d(z2, zB, connectivityManager.isActiveNetworkMetered(), (activeNetworkInfo == null || activeNetworkInfo.isRoaming()) ? false : true);
    }
}
