package com.qyi.app;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements DialogInterface.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1559a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InAppUpdater f1560b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ a(InAppUpdater inAppUpdater, int i2) {
        this.f1559a = i2;
        this.f1560b = inAppUpdater;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.qyi.app.InAppUpdater.b(com.qyi.app.InAppUpdater, android.content.DialogInterface, int):void */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        switch (this.f1559a) {
            case 0:
                InAppUpdater.startDownloadAndInstall$lambda$6(this.f1560b, dialogInterface, i2);
                break;
            case 1:
                InAppUpdater.installApkOrRequestPermission$lambda$13(this.f1560b, dialogInterface, i2);
                break;
            default:
                InAppUpdater.installApkOrRequestPermission$lambda$14(this.f1560b, dialogInterface, i2);
                break;
        }
    }
}
