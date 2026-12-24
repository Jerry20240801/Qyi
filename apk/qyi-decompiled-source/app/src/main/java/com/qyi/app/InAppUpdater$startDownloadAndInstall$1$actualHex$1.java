package com.qyi.app;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class InAppUpdater$startDownloadAndInstall$1$actualHex$1 extends z0.j implements y0.l {
    public static final InAppUpdater$startDownloadAndInstall$1$actualHex$1 INSTANCE = new InAppUpdater$startDownloadAndInstall$1$actualHex$1();

    public InAppUpdater$startDownloadAndInstall$1$actualHex$1() {
        super(1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final CharSequence invoke(byte b2) {
        return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b2)}, 1));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // y0.l
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).byteValue());
    }
}
