package r;

import android.content.Context;
import java.io.File;

/* renamed from: r.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0298d {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static File[] a(Context context) {
        return context.getExternalMediaDirs();
    }
}
