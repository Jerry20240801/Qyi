package androidx.fragment.app;

import G0.C0039o;
import java.lang.reflect.InvocationTargetException;
import n.C0267k;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: b, reason: collision with root package name */
    public static final C0267k f1262b = new C0267k();

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f1263a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public q(t tVar) {
        this.f1263a = tVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Class b(ClassLoader classLoader, String str) throws ClassNotFoundException {
        C0267k c0267k = f1262b;
        C0267k c0267k2 = (C0267k) c0267k.getOrDefault(classLoader, null);
        if (c0267k2 == null) {
            c0267k2 = new C0267k();
            c0267k.put(classLoader, c0267k2);
        }
        Class cls = (Class) c0267k2.getOrDefault(str, null);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        c0267k2.put(str, cls2);
        return cls2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e2) {
            throw new C0039o("Unable to instantiate fragment " + str + ": make sure class is a valid subclass of Fragment", e2);
        } catch (ClassNotFoundException e3) {
            throw new C0039o("Unable to instantiate fragment " + str + ": make sure class name exists", e3);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(String str) {
        try {
            I0.a.d(c(this.f1263a.f1289r.f1246a.getClassLoader(), str).getConstructor(null).newInstance(null));
        } catch (IllegalAccessException e2) {
            throw new C0039o("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e2);
        } catch (InstantiationException e3) {
            throw new C0039o("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e3);
        } catch (NoSuchMethodException e4) {
            throw new C0039o("Unable to instantiate fragment " + str + ": could not find Fragment constructor", e4);
        } catch (InvocationTargetException e5) {
            throw new C0039o("Unable to instantiate fragment " + str + ": calling Fragment constructor caused an exception", e5);
        }
    }
}
