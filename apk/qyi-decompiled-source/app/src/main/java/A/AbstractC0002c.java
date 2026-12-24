package A;

import android.content.ClipData;
import android.view.ContentInfo;

/* renamed from: A.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0002c {
    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0002: CONSTRUCTOR (r1v0 android.content.ClipData), (r2v0 int) A[MD:(android.content.ClipData, int):void (c)] (LINE:1) call: android.view.ContentInfo.Builder.<init>(android.content.ClipData, int):void type: CONSTRUCTOR */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ ContentInfo.Builder c(ClipData clipData, int i2) {
        return new ContentInfo.Builder(clipData, i2);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CHECK_CAST (android.view.ContentInfo) (r0v0 java.lang.Object) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* bridge */ /* synthetic */ ContentInfo e(Object obj) {
        return (ContentInfo) obj;
    }
}
