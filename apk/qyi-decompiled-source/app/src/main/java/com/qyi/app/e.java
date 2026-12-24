package com.qyi.app;

import android.app.AlertDialog;
import com.qyi.app.InAppUpdater;
import com.qyi.app.MainActivity;
import java.io.Serializable;
import z0.n;

/* loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1574b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1575c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1576d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Serializable f1577e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Serializable f1578f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Serializable f1579g;
    public final /* synthetic */ Serializable h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Serializable f1580i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ e(Object obj, Object obj2, Serializable serializable, Serializable serializable2, Serializable serializable3, Serializable serializable4, Serializable serializable5, int i2) {
        this.f1574b = i2;
        this.f1575c = obj;
        this.f1576d = obj2;
        this.f1577e = serializable;
        this.f1578f = serializable2;
        this.f1579g = serializable3;
        this.h = serializable4;
        this.f1580i = serializable5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1574b) {
            case 0:
                InAppUpdater.C00991.invoke$lambda$8((AlertDialog) this.f1575c, (InAppUpdater) this.f1576d, (String) this.f1577e, (String) this.f1578f, (String) this.f1579g, (String) this.h, (String) this.f1580i);
                break;
            default:
                MainActivity.C01001.invoke$lambda$0((z0.l) this.f1575c, (MainActivity) this.f1576d, (n) this.f1577e, (n) this.f1578f, (n) this.f1579g, (n) this.h, (n) this.f1580i);
                break;
        }
    }
}
