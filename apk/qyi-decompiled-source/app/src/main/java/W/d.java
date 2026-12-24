package w;

import java.util.Locale;
import y.AbstractC0316a;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final Locale[] f2877a = {new Locale("en", "XA"), new Locale("ar", "XB")};

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Locale a(String str) {
        return Locale.forLanguageTag(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean b(Locale locale, Locale locale2) {
        if (locale.equals(locale2)) {
            return true;
        }
        if (!locale.getLanguage().equals(locale2.getLanguage())) {
            return false;
        }
        Locale[] localeArr = f2877a;
        int length = localeArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                for (Locale locale3 : localeArr) {
                    if (!locale3.equals(locale2)) {
                    }
                }
                String strC = AbstractC0316a.c(AbstractC0316a.a(AbstractC0316a.b(locale)));
                if (!strC.isEmpty()) {
                    return strC.equals(AbstractC0316a.c(AbstractC0316a.a(AbstractC0316a.b(locale2))));
                }
                String country = locale.getCountry();
                return country.isEmpty() || country.equals(locale2.getCountry());
            }
            if (localeArr[i2].equals(locale)) {
                break;
            }
            i2++;
        }
        return false;
    }
}
