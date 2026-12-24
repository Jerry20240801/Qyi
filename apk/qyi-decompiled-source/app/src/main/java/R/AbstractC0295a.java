package r;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.io.File;

/* renamed from: r.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0295a {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static File a(Context context) {
        return context.getCodeCacheDir();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Drawable b(Context context, int i2) {
        return context.getDrawable(i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static File c(Context context) {
        return context.getNoBackupFilesDir();
    }
}
