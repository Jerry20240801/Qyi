package n0;

import g0.AbstractC0143f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class r extends AbstractC0143f {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int C(int i2) {
        if (i2 < 0) {
            return i2;
        }
        if (i2 < 3) {
            return i2 + 1;
        }
        if (i2 < 1073741824) {
            return (int) ((i2 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Map D(ArrayList arrayList) {
        o oVar = o.f2679b;
        int size = arrayList.size();
        if (size == 0) {
            return oVar;
        }
        if (size == 1) {
            m0.b bVar = (m0.b) arrayList.get(0);
            z0.i.e(bVar, "pair");
            Map mapSingletonMap = Collections.singletonMap(bVar.f2617b, bVar.f2618c);
            z0.i.d(mapSingletonMap, "singletonMap(...)");
            return mapSingletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(C(arrayList.size()));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m0.b bVar2 = (m0.b) it.next();
            linkedHashMap.put(bVar2.f2617b, bVar2.f2618c);
        }
        return linkedHashMap;
    }
}
