package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.List;

@Deprecated
/* loaded from: classes.dex */
class ReflectiveGenericLifecycleObserver implements r {

    /* renamed from: b, reason: collision with root package name */
    public final Object f1375b;

    /* renamed from: c, reason: collision with root package name */
    public final C0062b f1376c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ReflectiveGenericLifecycleObserver(Object obj) {
        this.f1375b = obj;
        C0064d c0064d = C0064d.f1391c;
        Class<?> cls = obj.getClass();
        C0062b c0062b = (C0062b) c0064d.f1392a.get(cls);
        this.f1376c = c0062b == null ? c0064d.a(cls, null) : c0062b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.lifecycle.r
    public final void b(InterfaceC0079t interfaceC0079t, EnumC0073m enumC0073m) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        HashMap map = this.f1376c.f1387a;
        List list = (List) map.get(enumC0073m);
        Object obj = this.f1375b;
        C0062b.a(list, interfaceC0079t, enumC0073m, obj);
        C0062b.a((List) map.get(EnumC0073m.ON_ANY), interfaceC0079t, enumC0073m, obj);
    }
}
