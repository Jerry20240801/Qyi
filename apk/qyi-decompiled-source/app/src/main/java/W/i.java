package w;

import android.content.Context;
import android.os.UserManager;

/* loaded from: classes.dex */
public abstract class i {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean a(Context context) {
        return ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked();
    }
}
