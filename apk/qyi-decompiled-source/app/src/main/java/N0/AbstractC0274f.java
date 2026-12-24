package n0;

import androidx.work.C;
import g0.AbstractC0143f;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* renamed from: n0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0274f extends AbstractC0280l {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void L(Iterable iterable, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i2, CharSequence charSequence4, y0.l lVar) {
        z0.i.e(iterable, "<this>");
        z0.i.e(charSequence, "separator");
        z0.i.e(charSequence2, "prefix");
        z0.i.e(charSequence3, "postfix");
        z0.i.e(charSequence4, "truncated");
        sb.append(charSequence2);
        int i3 = 0;
        for (Object obj : iterable) {
            i3++;
            if (i3 > 1) {
                sb.append(charSequence);
            }
            if (i2 >= 0 && i3 > i2) {
                break;
            } else {
                AbstractC0143f.b(sb, obj, lVar);
            }
        }
        if (i2 >= 0 && i3 > i2) {
            sb.append(charSequence4);
        }
        sb.append(charSequence3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String M(Iterable iterable, String str, String str2, String str3, y0.l lVar, int i2) {
        if ((i2 & 1) != 0) {
            str = ", ";
        }
        String str4 = str;
        String str5 = (i2 & 2) != 0 ? "" : str2;
        String str6 = (i2 & 4) != 0 ? "" : str3;
        if ((i2 & 32) != 0) {
            lVar = null;
        }
        z0.i.e(iterable, "<this>");
        z0.i.e(str4, "separator");
        z0.i.e(str5, "prefix");
        z0.i.e(str6, "postfix");
        StringBuilder sb = new StringBuilder();
        L(iterable, sb, str4, str5, str6, -1, "...", lVar);
        String string = sb.toString();
        z0.i.d(string, "toString(...)");
        return string;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void N(Iterable iterable, AbstractCollection abstractCollection) {
        z0.i.e(iterable, "<this>");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static List O(Iterable iterable) {
        ArrayList arrayList;
        z0.i.e(iterable, "<this>");
        boolean z2 = iterable instanceof Collection;
        n nVar = n.f2678b;
        if (!z2) {
            if (z2) {
                arrayList = new ArrayList((Collection) iterable);
            } else {
                arrayList = new ArrayList();
                N(iterable, arrayList);
            }
            int size = arrayList.size();
            return size != 0 ? size != 1 ? arrayList : C.v(arrayList.get(0)) : nVar;
        }
        Collection collection = (Collection) iterable;
        int size2 = collection.size();
        if (size2 == 0) {
            return nVar;
        }
        if (size2 != 1) {
            return new ArrayList(collection);
        }
        return C.v(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.AbstractCollection */
    /* JADX WARN: Multi-variable type inference failed */
    public static Set P(AbstractCollection abstractCollection) {
        p pVar = p.f2680b;
        int size = abstractCollection.size();
        if (size == 0) {
            return pVar;
        }
        if (size != 1) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(r.C(abstractCollection.size()));
            N(abstractCollection, linkedHashSet);
            return linkedHashSet;
        }
        Set setSingleton = Collections.singleton(abstractCollection instanceof List ? ((List) abstractCollection).get(0) : abstractCollection.iterator().next());
        z0.i.d(setSingleton, "singleton(...)");
        return setSingleton;
    }
}
