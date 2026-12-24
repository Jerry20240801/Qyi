package k;

import android.content.Context;
import android.content.ContextWrapper;

/* loaded from: classes.dex */
public abstract class T0 extends ContextWrapper {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f2365a = null;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(Context context) {
        if (context.getResources() instanceof V0) {
            return;
        }
        context.getResources();
        int i2 = j1.f2468a;
    }
}
