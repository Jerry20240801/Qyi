package k;

import android.widget.AbsListView;
import java.lang.reflect.Field;

/* renamed from: k.s0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0230s0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Field f2529a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        Field declaredField = null;
        try {
            declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e2) {
            e2.printStackTrace();
        }
        f2529a = declaredField;
    }
}
