package com.qyi.app;

import android.content.DialogInterface;
import com.qyi.app.InAppUpdater;

/* loaded from: classes.dex */
public final /* synthetic */ class f implements DialogInterface.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1581a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InAppUpdater f1582b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f1583c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f1584d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f1585e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f1586f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ f(InAppUpdater inAppUpdater, String str, String str2, String str3, String str4, int i2) {
        this.f1581a = i2;
        this.f1582b = inAppUpdater;
        this.f1583c = str;
        this.f1584d = str2;
        this.f1585e = str3;
        this.f1586f = str4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        switch (this.f1581a) {
            case 0:
                InAppUpdater.C00991.invoke$lambda$8$lambda$6(this.f1582b, this.f1583c, this.f1584d, this.f1585e, this.f1586f, dialogInterface, i2);
                break;
            default:
                InAppUpdater.showUpdatePrompt$lambda$1(this.f1582b, this.f1583c, this.f1584d, this.f1585e, this.f1586f, dialogInterface, i2);
                break;
        }
    }
}
