package com.qyi.app;

import com.qyi.app.MainActivity;

/* loaded from: classes.dex */
public final /* synthetic */ class k implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1600b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MainActivity f1601c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ k(MainActivity mainActivity, int i2) {
        this.f1600b = i2;
        this.f1601c = mainActivity;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.qyi.app.MainActivity.QyiJsBridge.b(com.qyi.app.MainActivity):void */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1600b) {
            case 0:
                MainActivity.AnonymousClass1.invoke$lambda$1(this.f1601c);
                break;
            case 1:
                MainActivity.AnonymousClass1.invoke$lambda$2(this.f1601c);
                break;
            case 2:
                MainActivity.QyiJsBridge.retryConnect$lambda$2(this.f1601c);
                break;
            default:
                MainActivity.QyiJsBridge.checkUpdate$lambda$1(this.f1601c);
                break;
        }
    }
}
