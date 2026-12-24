package h0;

import android.net.ConnectivityManager;
import android.net.Network;

/* loaded from: classes.dex */
public abstract class k {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Network a(ConnectivityManager connectivityManager) {
        z0.i.e(connectivityManager, "<this>");
        return connectivityManager.getActiveNetwork();
    }
}
