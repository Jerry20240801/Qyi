package androidx.lifecycle;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* renamed from: androidx.lifecycle.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0064d {

    /* renamed from: c, reason: collision with root package name */
    public static final C0064d f1391c = new C0064d();

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f1392a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f1393b = new HashMap();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void b(HashMap map, C0063c c0063c, EnumC0073m enumC0073m, Class cls) {
        EnumC0073m enumC0073m2 = (EnumC0073m) map.get(c0063c);
        if (enumC0073m2 == null || enumC0073m == enumC0073m2) {
            if (enumC0073m2 == null) {
                map.put(c0063c, enumC0073m);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + c0063c.f1390b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + enumC0073m2 + ", new value " + enumC0073m);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final C0062b a(Class cls, Method[] methodArr) throws SecurityException {
        int i2;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        HashMap map2 = this.f1392a;
        if (superclass != null) {
            C0062b c0062bA = (C0062b) map2.get(superclass);
            if (c0062bA == null) {
                c0062bA = a(superclass, null);
            }
            map.putAll(c0062bA.f1388b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            C0062b c0062bA2 = (C0062b) map2.get(cls2);
            if (c0062bA2 == null) {
                c0062bA2 = a(cls2, null);
            }
            for (Map.Entry entry : c0062bA2.f1388b.entrySet()) {
                b(map, (C0063c) entry.getKey(), (EnumC0073m) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e2) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e2);
            }
        }
        boolean z2 = false;
        for (Method method : methodArr) {
            A a2 = (A) method.getAnnotation(A.class);
            if (a2 != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i2 = 0;
                } else {
                    if (!InterfaceC0079t.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i2 = 1;
                }
                EnumC0073m enumC0073mValue = a2.value();
                if (parameterTypes.length > 1) {
                    if (!EnumC0073m.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (enumC0073mValue != EnumC0073m.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i2 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                b(map, new C0063c(i2, method), enumC0073mValue, cls);
                z2 = true;
            }
        }
        C0062b c0062b = new C0062b(map);
        map2.put(cls, c0062b);
        this.f1393b.put(cls, Boolean.valueOf(z2));
        return c0062b;
    }
}
