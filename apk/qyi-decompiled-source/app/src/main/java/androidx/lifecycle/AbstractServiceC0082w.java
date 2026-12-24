package androidx.lifecycle;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;

/* renamed from: androidx.lifecycle.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractServiceC0082w extends Service implements InterfaceC0079t {

    /* renamed from: a, reason: collision with root package name */
    public final E.h f1412a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AbstractServiceC0082w() {
        z0.i.e(this, "provider");
        E.h hVar = new E.h();
        hVar.f127c = new C0081v(this);
        hVar.f128d = new Handler();
        this.f1412a = hVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.lifecycle.InterfaceC0079t
    public final AbstractC0075o getLifecycle() {
        return (C0081v) this.f1412a.f127c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        z0.i.e(intent, "intent");
        this.f1412a.o(EnumC0073m.ON_START);
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Service
    public void onCreate() {
        this.f1412a.o(EnumC0073m.ON_CREATE);
        super.onCreate();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Service
    public void onDestroy() {
        EnumC0073m enumC0073m = EnumC0073m.ON_STOP;
        E.h hVar = this.f1412a;
        hVar.o(enumC0073m);
        hVar.o(EnumC0073m.ON_DESTROY);
        super.onDestroy();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Service
    public final void onStart(Intent intent, int i2) {
        this.f1412a.o(EnumC0073m.ON_START);
        super.onStart(intent, i2);
    }
}
