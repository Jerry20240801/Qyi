package g;

import a.AbstractC0052a;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import java.util.Calendar;

/* loaded from: classes.dex */
public final class y extends z {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f1868c = 1;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LayoutInflaterFactory2C0122C f1869d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f1870e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(LayoutInflaterFactory2C0122C layoutInflaterFactory2C0122C, E.h hVar) {
        super(layoutInflaterFactory2C0122C);
        this.f1869d = layoutInflaterFactory2C0122C;
        this.f1870e = hVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g.z
    public final IntentFilter d() {
        switch (this.f1868c) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.TIME_SET");
                intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter2.addAction("android.intent.action.TIME_TICK");
                return intentFilter2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g.z
    public final int e() {
        Location location;
        boolean z2;
        long j2;
        switch (this.f1868c) {
            case 0:
                return u.a((PowerManager) this.f1870e) ? 2 : 1;
            default:
                E.h hVar = (E.h) this.f1870e;
                L l2 = (L) hVar.f129e;
                if (l2.f1765b > System.currentTimeMillis()) {
                    z2 = l2.f1764a;
                } else {
                    Context context = (Context) hVar.f127c;
                    int iC = AbstractC0052a.c(context, "android.permission.ACCESS_COARSE_LOCATION");
                    Location lastKnownLocation = null;
                    LocationManager locationManager = (LocationManager) hVar.f128d;
                    if (iC == 0) {
                        try {
                        } catch (Exception e2) {
                            Log.d("TwilightManager", "Failed to get last known location", e2);
                        }
                        Location lastKnownLocation2 = locationManager.isProviderEnabled("network") ? locationManager.getLastKnownLocation("network") : null;
                        location = lastKnownLocation2;
                    } else {
                        location = null;
                    }
                    if (AbstractC0052a.c(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                        try {
                            if (locationManager.isProviderEnabled("gps")) {
                                lastKnownLocation = locationManager.getLastKnownLocation("gps");
                            }
                        } catch (Exception e3) {
                            Log.d("TwilightManager", "Failed to get last known location", e3);
                        }
                    }
                    if (lastKnownLocation == null || location == null ? lastKnownLocation != null : lastKnownLocation.getTime() > location.getTime()) {
                        location = lastKnownLocation;
                    }
                    if (location != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (K.f1760d == null) {
                            K.f1760d = new K();
                        }
                        K k2 = K.f1760d;
                        k2.a(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
                        k2.a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
                        z2 = k2.f1763c == 1;
                        long j3 = k2.f1762b;
                        long j4 = k2.f1761a;
                        k2.a(jCurrentTimeMillis + 86400000, location.getLatitude(), location.getLongitude());
                        long j5 = k2.f1762b;
                        if (j3 == -1 || j4 == -1) {
                            j2 = jCurrentTimeMillis + 43200000;
                        } else {
                            if (jCurrentTimeMillis <= j4) {
                                j5 = jCurrentTimeMillis > j3 ? j4 : j3;
                            }
                            j2 = j5 + 60000;
                        }
                        l2.f1764a = z2;
                        l2.f1765b = j2;
                    } else {
                        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                        int i2 = Calendar.getInstance().get(11);
                        if (i2 < 6 || i2 >= 22) {
                            z2 = true;
                        }
                    }
                }
                return z2 ? 2 : 1;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g.z
    public final void g() throws IllegalAccessException, NoSuchFieldException, PackageManager.NameNotFoundException, SecurityException, IllegalArgumentException {
        switch (this.f1868c) {
            case 0:
                this.f1869d.o(true, true);
                break;
            default:
                this.f1869d.o(true, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(LayoutInflaterFactory2C0122C layoutInflaterFactory2C0122C, Context context) {
        super(layoutInflaterFactory2C0122C);
        this.f1869d = layoutInflaterFactory2C0122C;
        this.f1870e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }
}
