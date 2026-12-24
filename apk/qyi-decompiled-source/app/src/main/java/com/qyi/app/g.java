package com.qyi.app;

import android.content.DialogInterface;
import com.qyi.app.InAppUpdater;

/* loaded from: classes.dex */
public final /* synthetic */ class g implements DialogInterface.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1587a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InAppUpdater f1588b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f1589c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ g(InAppUpdater inAppUpdater, String str, int i2) {
        this.f1587a = i2;
        this.f1588b = inAppUpdater;
        this.f1589c = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        switch (this.f1587a) {
            case 0:
                InAppUpdater.C00991.invoke$lambda$8$lambda$7(this.f1588b, this.f1589c, dialogInterface, i2);
                break;
            default:
                InAppUpdater.showSignatureMigrationDialog$lambda$11(this.f1588b, this.f1589c, dialogInterface, i2);
                break;
        }
    }
}
