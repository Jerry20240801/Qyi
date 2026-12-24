package A;

import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public abstract class e0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Field f36a;

    /* renamed from: b, reason: collision with root package name */
    public static final Field f37b;

    /* renamed from: c, reason: collision with root package name */
    public static final Field f38c;

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f39d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        try {
            Field declaredField = View.class.getDeclaredField("mAttachInfo");
            f36a = declaredField;
            declaredField.setAccessible(true);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            Field declaredField2 = cls.getDeclaredField("mStableInsets");
            f37b = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = cls.getDeclaredField("mContentInsets");
            f38c = declaredField3;
            declaredField3.setAccessible(true);
            f39d = true;
        } catch (ReflectiveOperationException e2) {
            Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e2.getMessage(), e2);
        }
    }
}
