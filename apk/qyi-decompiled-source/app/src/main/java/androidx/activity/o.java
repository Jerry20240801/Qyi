package androidx.activity;

import android.window.OnBackInvokedCallback;
import g.LayoutInflaterFactory2C0122C;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public final /* synthetic */ class o implements OnBackInvokedCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f899a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f900b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ o(int i2, Object obj) {
        this.f899a = i2;
        this.f900b = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        switch (this.f899a) {
            case 0:
                y0.a aVar = (y0.a) this.f900b;
                z0.i.e(aVar, "$onBackInvoked");
                aVar.invoke();
                break;
            case 1:
                ((LayoutInflaterFactory2C0122C) this.f900b).E();
                break;
            default:
                ((Runnable) this.f900b).run();
                break;
        }
    }
}
