package androidx.room;

import N.h;
import N.i;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class MultiInstanceInvalidationService extends Service {

    /* renamed from: a, reason: collision with root package name */
    public int f1422a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f1423b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final i f1424c = new i(this);

    /* renamed from: d, reason: collision with root package name */
    public final h f1425d = new h(this);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        z0.i.e(intent, "intent");
        return this.f1425d;
    }
}
