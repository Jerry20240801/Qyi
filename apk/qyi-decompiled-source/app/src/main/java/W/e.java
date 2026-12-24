package w;

import android.os.LocaleList;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class e {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static LocaleList a(Locale... localeArr) {
        return new LocaleList(localeArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static LocaleList b() {
        return LocaleList.getAdjustedDefault();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static LocaleList c() {
        return LocaleList.getDefault();
    }
}
