package com.qyi.app;

import android.util.TypedValue;

/* loaded from: classes.dex */
public final class InAppUpdater$startDownloadAndInstall$dp$1 extends z0.j implements y0.l {
    final /* synthetic */ InAppUpdater this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InAppUpdater$startDownloadAndInstall$dp$1(InAppUpdater inAppUpdater) {
        super(1);
        this.this$0 = inAppUpdater;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // y0.l
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).intValue());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final Integer invoke(int i2) {
        return Integer.valueOf((int) TypedValue.applyDimension(1, i2, this.this$0.activity.getResources().getDisplayMetrics()));
    }
}
