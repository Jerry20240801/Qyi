package z0;

import y0.r;

/* loaded from: classes.dex */
public abstract class q {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(int i2, Object obj) {
        if (obj != null) {
            if (obj instanceof m0.a) {
                if ((obj instanceof g ? ((g) obj).getArity() : obj instanceof y0.a ? 0 : obj instanceof y0.l ? 1 : obj instanceof y0.p ? 2 : obj instanceof c0.g ? 3 : obj instanceof S.b ? 4 : obj instanceof r ? 6 : -1) == i2) {
                    return;
                }
            }
            String name = obj.getClass().getName();
            ClassCastException classCastException = new ClassCastException(name + " cannot be cast to " + ("kotlin.jvm.functions.Function" + i2));
            i.f(classCastException, q.class.getName());
            throw classCastException;
        }
    }
}
