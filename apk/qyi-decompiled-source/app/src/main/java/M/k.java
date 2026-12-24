package M;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes.dex */
public abstract class k {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Handler a(Looper looper) {
        return Handler.createAsync(looper);
    }
}
