package F0;

import g0.AbstractC0143f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import n0.AbstractC0274f;
import n0.AbstractC0275g;

/* loaded from: classes.dex */
public abstract class d extends AbstractC0143f {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String C(String str) {
        Comparable comparable;
        String strSubstring;
        z0.i.e(str, "<this>");
        List listAsList = Arrays.asList("\r\n", "\n", "\r");
        z0.i.d(listAsList, "asList(...)");
        int i2 = 0;
        List listC = E0.c.C(new E0.g(new c(str, 0, 0, new j(listAsList, false)), new k(0, str)));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC) {
            if (true ^ l.I((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            int length = str2.length();
            int length2 = 0;
            while (true) {
                if (length2 >= length) {
                    length2 = -1;
                    break;
                }
                char cCharAt = str2.charAt(length2);
                if (!(Character.isWhitespace(cCharAt) || Character.isSpaceChar(cCharAt))) {
                    break;
                }
                length2++;
            }
            if (length2 == -1) {
                length2 = str2.length();
            }
            arrayList2.add(Integer.valueOf(length2));
        }
        Iterator it2 = arrayList2.iterator();
        if (it2.hasNext()) {
            comparable = (Comparable) it2.next();
            while (it2.hasNext()) {
                Comparable comparable2 = (Comparable) it2.next();
                if (comparable.compareTo(comparable2) > 0) {
                    comparable = comparable2;
                }
            }
        } else {
            comparable = null;
        }
        Integer num = (Integer) comparable;
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listC.size();
        int iJ = AbstractC0275g.J(listC);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listC) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            String str3 = (String) obj2;
            if ((i2 == 0 || i2 == iJ) && l.I(str3)) {
                strSubstring = null;
            } else {
                z0.i.e(str3, "<this>");
                if (iIntValue < 0) {
                    throw new IllegalArgumentException(("Requested character count " + iIntValue + " is less than zero.").toString());
                }
                int length4 = str3.length();
                if (iIntValue <= length4) {
                    length4 = iIntValue;
                }
                strSubstring = str3.substring(length4);
                z0.i.d(strSubstring, "substring(...)");
            }
            if (strSubstring != null) {
                arrayList3.add(strSubstring);
            }
            i2 = i3;
        }
        StringBuilder sb = new StringBuilder(length3);
        AbstractC0274f.L(arrayList3, sb, "\n", "", "", -1, "...", null);
        String string = sb.toString();
        z0.i.d(string, "toString(...)");
        return string;
    }
}
