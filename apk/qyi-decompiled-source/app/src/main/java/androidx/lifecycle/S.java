package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public class S implements U {

    /* renamed from: a, reason: collision with root package name */
    public static final S f1377a = new S();

    /* renamed from: b, reason: collision with root package name */
    public static final S f1378b = new S();

    /* renamed from: c, reason: collision with root package name */
    public static S f1379c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.lifecycle.U
    public Q h(Class cls) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        try {
            Object objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
            z0.i.d(objNewInstance, "{\n                modelC…wInstance()\n            }");
            return (Q) objNewInstance;
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Cannot create an instance of " + cls, e2);
        } catch (InstantiationException e3) {
            throw new RuntimeException("Cannot create an instance of " + cls, e3);
        } catch (NoSuchMethodException e4) {
            throw new RuntimeException("Cannot create an instance of " + cls, e4);
        }
    }
}
