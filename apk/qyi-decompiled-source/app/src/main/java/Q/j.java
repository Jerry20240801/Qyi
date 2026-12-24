package q;

import A.InterfaceC0012m;
import a.AbstractC0052a;
import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.lifecycle.C0081v;
import androidx.lifecycle.EnumC0074n;
import androidx.lifecycle.H;
import androidx.lifecycle.InterfaceC0079t;
import androidx.lifecycle.K;
import n.C0267k;

/* loaded from: classes.dex */
public abstract class j extends Activity implements InterfaceC0079t, InterfaceC0012m {
    private final C0267k extraDataMap = new C0267k();
    private final C0081v lifecycleRegistry = new C0081v(this);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        z0.i.e(keyEvent, "event");
        View decorView = getWindow().getDecorView();
        z0.i.d(decorView, "window.decorView");
        if (AbstractC0052a.h(decorView, keyEvent)) {
            return true;
        }
        return AbstractC0052a.i(this, decorView, this, keyEvent);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        z0.i.e(keyEvent, "event");
        View decorView = getWindow().getDecorView();
        z0.i.d(decorView, "window.decorView");
        if (AbstractC0052a.h(decorView, keyEvent)) {
            return true;
        }
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public <T extends i> T getExtraData(Class<T> cls) {
        z0.i.e(cls, "extraDataClass");
        I0.a.d(this.extraDataMap.getOrDefault(cls, null));
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i2 = H.f1343b;
        K.f(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        z0.i.e(bundle, "outState");
        C0081v c0081v = this.lifecycleRegistry;
        EnumC0074n enumC0074n = EnumC0074n.f1398d;
        c0081v.d("setCurrentState");
        c0081v.f(enumC0074n);
        super.onSaveInstanceState(bundle);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void putExtraData(i iVar) {
        z0.i.e(iVar, "extraData");
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean shouldDumpInternalState(String[] strArr) {
        boolean z2 = false;
        if (strArr != null && strArr.length != 0) {
            String str = strArr[0];
            switch (str.hashCode()) {
                case -645125871:
                    if (str.equals("--translation") && Build.VERSION.SDK_INT >= 31) {
                        z2 = true;
                        break;
                    }
                    break;
                case 100470631:
                    if (str.equals("--dump-dumpable")) {
                        if (Build.VERSION.SDK_INT >= 33) {
                        }
                    }
                    break;
                case 472614934:
                    if (str.equals("--list-dumpables")) {
                    }
                    break;
                case 1159329357:
                    if (str.equals("--contentcapture") && Build.VERSION.SDK_INT >= 29) {
                    }
                    break;
                case 1455016274:
                    if (str.equals("--autofill") && Build.VERSION.SDK_INT >= 26) {
                    }
                    break;
            }
        }
        return !z2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // A.InterfaceC0012m
    public boolean superDispatchKeyEvent(KeyEvent keyEvent) {
        z0.i.e(keyEvent, "event");
        return super.dispatchKeyEvent(keyEvent);
    }
}
