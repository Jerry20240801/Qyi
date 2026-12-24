package E0;

import androidx.work.C;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import n0.n;

/* loaded from: classes.dex */
public abstract class c extends d {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static List C(b bVar) {
        Iterator it = bVar.iterator();
        if (!it.hasNext()) {
            return n.f2678b;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return C.v(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
