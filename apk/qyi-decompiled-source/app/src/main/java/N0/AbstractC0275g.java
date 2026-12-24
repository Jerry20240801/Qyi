package n0;

import androidx.work.C;
import java.util.Arrays;
import java.util.List;

/* renamed from: n0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0275g extends C {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int J(List list) {
        z0.i.e(list, "<this>");
        return list.size() - 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static List K(Object... objArr) {
        if (objArr.length <= 0) {
            return n.f2678b;
        }
        List listAsList = Arrays.asList(objArr);
        z0.i.d(listAsList, "asList(...)");
        return listAsList;
    }
}
