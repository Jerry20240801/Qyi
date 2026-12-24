package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: androidx.lifecycle.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0062b {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f1387a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final Map f1388b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0062b(HashMap map) {
        this.f1388b = map;
        for (Map.Entry entry : map.entrySet()) {
            EnumC0073m enumC0073m = (EnumC0073m) entry.getValue();
            List arrayList = (List) this.f1387a.get(enumC0073m);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f1387a.put(enumC0073m, arrayList);
            }
            arrayList.add((C0063c) entry.getKey());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(List list, InterfaceC0079t interfaceC0079t, EnumC0073m enumC0073m, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                C0063c c0063c = (C0063c) list.get(size);
                c0063c.getClass();
                try {
                    int i2 = c0063c.f1389a;
                    Method method = c0063c.f1390b;
                    if (i2 == 0) {
                        method.invoke(obj, null);
                    } else if (i2 == 1) {
                        method.invoke(obj, interfaceC0079t);
                    } else if (i2 == 2) {
                        method.invoke(obj, interfaceC0079t, enumC0073m);
                    }
                } catch (IllegalAccessException e2) {
                    throw new RuntimeException(e2);
                } catch (InvocationTargetException e3) {
                    throw new RuntimeException("Failed to call observer method", e3.getCause());
                }
            }
        }
    }
}
